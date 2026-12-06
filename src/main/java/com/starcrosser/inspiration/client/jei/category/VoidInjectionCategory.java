package com.starcrosser.inspiration.client.jei.category;

import com.starcrosser.inspiration.client.jei.JeiLayout;
import com.starcrosser.inspiration.client.jei.ModJeiRecipeTypes;
import com.starcrosser.inspiration.injection.ModInjection;
import com.starcrosser.inspiration.voidenergy.entity.VoidClusterEntity;
import com.starcrosser.inspiration.voidenergy.recipe.VoidInjectionRecipe;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * 虚空注入的 JEI 分类：只吃团簇能量，界面写的是「能量的 10%」这个成本的上下限。
 * <p>
 * 注入物可空 —— 弱化核心、虚空等离子锭这类配方只有底材，槽位就留空。
 */
public class VoidInjectionCategory implements IRecipeCategory<VoidInjectionRecipe> {

    private static final int WIDTH = 184;
    private static final int HEIGHT = 156;
    private static final int INPUT_X = 8;
    private static final int TOP_ROW_Y = 5;
    private static final int MIDDLE_Y = 15;
    private static final int BOTTOM_ROW_Y = 25;
    private static final int LABEL_X = 32;
    private static final int DETAILS_Y = 52;

    private final IDrawable background;
    private final IDrawable icon;

    public VoidInjectionCategory(IGuiHelper guiHelper) {
        this.background = JeiLayout.backgroundDrawable(guiHelper, "void_injection", WIDTH, HEIGHT);
        this.icon = guiHelper.createDrawableItemStack(new ItemStack(ModInjection.VOID_INJECTION_GUN.getBlock()));
    }

    @Override
    public RecipeType<VoidInjectionRecipe> getRecipeType() {
        return ModJeiRecipeTypes.VOID_INJECTION;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("jei.inspiration.void_injection");
    }

    @Override
    public int getWidth() {
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return HEIGHT;
    }

    @Override
    public @Nullable IDrawable getIcon() {
        return icon;
    }

    @SuppressWarnings("removal")
    @Override
    public IDrawable getBackground() {
        return background;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, VoidInjectionRecipe recipe, IFocusGroup focuses) {
        builder.addInputSlot(INPUT_X, baseY(recipe))
                .setStandardSlotBackground()
                .addIngredients(recipe.base());
        if (recipe.inject() != null) {
            builder.addInputSlot(INPUT_X, BOTTOM_ROW_Y)
                    .setStandardSlotBackground()
                    .addIngredients(recipe.inject());
        }
        builder.addOutputSlot(156, MIDDLE_Y)
                .setOutputSlotBackground()
                .addItemStack(recipe.result());
    }

    @Override
    public void createRecipeExtras(IRecipeExtrasBuilder builder, VoidInjectionRecipe recipe, IFocusGroup focuses) {
        builder.addText(ModInjection.MATTER_BINDER.getBlock().getName(), 92, 16)
                .setPosition(LABEL_X, baseY(recipe) + 3);
        if (recipe.inject() != null) {
            builder.addText(ModInjection.VOID_INJECTION_GUN.getBlock().getName(), 92, 16)
                    .setPosition(LABEL_X, BOTTOM_ROW_Y + 3);
        }

        List<FormattedText> details = List.of(
                Component.translatable("jei.inspiration.injection.tier", recipe.tier()),
                Component.translatable("jei.inspiration.machine.duration", recipe.duration()),
                Component.translatable("jei.inspiration.void_injection.cost"),
                Component.translatable("jei.inspiration.void_injection.window", recipe.minVe(), recipe.maxVe()),
                clusterRange(recipe),
                Component.translatable("jei.inspiration.void_injection.outcome").withStyle(ChatFormatting.DARK_RED));
        builder.addText(details, WIDTH - 2 * INPUT_X, HEIGHT - DETAILS_Y - 4)
                .setPosition(INPUT_X, DETAILS_Y)
                .setLineSpacing(1);
    }

    private static int baseY(VoidInjectionRecipe recipe) {
        return recipe.inject() == null ? MIDDLE_Y : TOP_ROW_Y;
    }

    private static Component clusterRange(VoidInjectionRecipe recipe) {
        // 注入枪用 max(1, 团簇能量 / 10) 判定，反推区间时保留整数除法的余数。
        long min = recipe.minVe() <= 1 ? 0 : 10L * recipe.minVe();
        long max = Math.min(VoidClusterEntity.MAX_ENERGY, 10L * recipe.maxVe() + 9);
        return recipe.maxVe() < 1 || min > max
                ? Component.translatable("jei.inspiration.void_injection.unreachable")
                : Component.translatable("jei.inspiration.void_injection.cluster", min, max);
    }
}
