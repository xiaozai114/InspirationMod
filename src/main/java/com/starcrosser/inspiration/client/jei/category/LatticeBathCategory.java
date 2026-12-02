package com.starcrosser.inspiration.client.jei.category;

import com.starcrosser.inspiration.client.jei.ModJeiRecipeTypes;
import com.starcrosser.inspiration.item.ModItems;
import com.starcrosser.inspiration.material.LatticeBath;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.fluids.FluidType;

public final class LatticeBathCategory implements IRecipeCategory<LatticeBath> {
    private final IDrawable icon;

    public LatticeBathCategory(IGuiHelper gui) {
        icon = gui.createDrawableItemStack(ModItems.RESONANT_MIND_LATTICE.get().getDefaultInstance());
    }

    @Override
    public RecipeType<LatticeBath> getRecipeType() {
        return ModJeiRecipeTypes.LATTICE_BATH;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("jei.inspiration.lattice_bath");
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public int getWidth() {
        return 148;
    }

    @Override
    public int getHeight() {
        return 62;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder layout, LatticeBath bath, IFocusGroup focuses) {
        layout.addInputSlot(12, 5).setStandardSlotBackground().addItemStack(ModItems.RESONANT_MIND_LATTICE.get().getDefaultInstance());
        layout.addSlot(RecipeIngredientRole.CATALYST, 40, 5).setStandardSlotBackground()
                .setFluidRenderer(FluidType.BUCKET_VOLUME, false, 16, 16).addFluidStack(bath.fluid(), FluidType.BUCKET_VOLUME);
        layout.addOutputSlot(114, 5).setOutputSlotBackground().addItemStack(bath.result().getDefaultInstance());
    }

    @Override
    public void createRecipeExtras(IRecipeExtrasBuilder extras, LatticeBath bath, IFocusGroup focuses) {
        extras.addRecipeArrowWidget().setPosition(75, 5);
        extras.addText(Component.translatable("jei.inspiration.lattice_bath.hint"), getWidth() - 8, 30)
                .setPosition(4, 30);
    }
}
