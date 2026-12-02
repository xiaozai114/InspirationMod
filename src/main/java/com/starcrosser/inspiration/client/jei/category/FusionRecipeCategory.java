package com.starcrosser.inspiration.client.jei.category;

import com.starcrosser.inspiration.client.jei.JeiLayout;
import com.starcrosser.inspiration.client.jei.JeiSlots;
import com.starcrosser.inspiration.client.jei.MachineRecipeText;
import com.starcrosser.inspiration.client.jei.ModJeiRecipeTypes;
import com.starcrosser.inspiration.machine.ModMachines;
import com.starcrosser.inspiration.machine.recipe.FusionRecipe;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.placement.HorizontalAlignment;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * 物质融合器的 JEI 分类。
 * <p>
 * 展示配方的二至四种原料、各自用量、产物及基准耗时和耗电。
 */
public class FusionRecipeCategory implements IRecipeCategory<FusionRecipe> {

    private static final int INPUT_COLUMNS = 3;
    private static final int INPUT_ROWS = 2;
    private static final int SLOT_PITCH = 18;

    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawable emptySlot;

    public FusionRecipeCategory(IGuiHelper guiHelper) {
        // 背景尺寸必须与 getWidth()/getHeight() 一致，否则会被拉伸或截掉一块
        this.background = JeiLayout.backgroundDrawable(guiHelper, "fusion",
                JeiLayout.GRID_WIDTH, JeiLayout.TALL_HEIGHT);
        this.icon = guiHelper.createDrawableItemStack(new ItemStack(ModMachines.MATTER_FUSION_MACHINE.getBlock()));
        this.emptySlot = guiHelper.getSlotDrawable();
    }

    @Override
    public RecipeType<FusionRecipe> getRecipeType() {
        return ModJeiRecipeTypes.FUSION;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("jei.inspiration.fusion");
    }

    @Override
    public int getWidth() {
        return JeiLayout.GRID_WIDTH;
    }

    @Override
    public int getHeight() {
        return JeiLayout.TALL_HEIGHT;
    }

    @Override
    public @Nullable IDrawable getIcon() {
        return icon;
    }

    /** 背景走 getBackground()：extras 里的 drawable 会在槽位与文字之后绘制，会盖住内容。 */
    @SuppressWarnings("removal")
    @Override
    public @Nullable IDrawable getBackground() {
        return background;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, FusionRecipe recipe, IFocusGroup focuses) {
        List<Ingredient> ingredients = recipe.ingredients();
        int[] counts = recipe.counts();
        for (int i = 0; i < ingredients.size(); i++) {
            JeiSlots.input(builder, inputX(i), inputY(i), ingredients.get(i), counts[i]);
        }
        builder.addOutputSlot(JeiLayout.GRID_OUTPUT_X, JeiLayout.GRID_ROW_Y + SLOT_PITCH / 2)
                .setOutputSlotBackground()
                .addItemStack(recipe.result());
    }

    @Override
    public void createRecipeExtras(IRecipeExtrasBuilder builder, FusionRecipe recipe, IFocusGroup focuses) {
        // 空框沿用 JEI 标准槽的 1 像素边距，只有配方中的材料会成为可交互的输入槽。
        for (int i = recipe.ingredients().size(); i < INPUT_COLUMNS * INPUT_ROWS; i++) {
            builder.addDrawableWidget(emptySlot).setPosition(inputX(i) - 1, inputY(i) - 1);
        }
        builder.addText(MachineRecipeText.baseLines(recipe.duration(), recipe.energyPerTick()), getWidth() - 2, 20)
                .setPosition(1, JeiLayout.TALL_TEXT_Y)
                .setTextAlignment(HorizontalAlignment.CENTER);
    }

    private static int inputX(int index) {
        return JeiLayout.GRID_COLUMN_X + index % INPUT_COLUMNS * SLOT_PITCH;
    }

    private static int inputY(int index) {
        return JeiLayout.GRID_ROW_Y + index / INPUT_COLUMNS * SLOT_PITCH;
    }
}
