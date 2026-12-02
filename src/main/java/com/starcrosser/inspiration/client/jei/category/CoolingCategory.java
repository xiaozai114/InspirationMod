package com.starcrosser.inspiration.client.jei.category;

import com.starcrosser.inspiration.client.jei.JeiSlots;
import com.starcrosser.inspiration.client.jei.MachineRecipeText;
import com.starcrosser.inspiration.client.jei.ModJeiRecipeTypes;
import com.starcrosser.inspiration.machine.ModMachines;
import com.starcrosser.inspiration.machine.recipe.CoolingRecipe;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;

public final class CoolingCategory implements IRecipeCategory<CoolingRecipe> {
    private final IDrawable icon;

    public CoolingCategory(IGuiHelper gui) {
        icon = gui.createDrawableItemStack(new ItemStack(ModMachines.COOLER.getBlock()));
    }

    @Override
    public RecipeType<CoolingRecipe> getRecipeType() {
        return ModJeiRecipeTypes.COOLING;
    }

    @Override
    public Component getTitle() {
        return ModMachines.COOLER.getBlock().getName();
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public int getWidth() {
        return 142;
    }

    @Override
    public int getHeight() {
        return 58;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder layout, CoolingRecipe recipe, IFocusGroup focuses) {
        recipe.itemInput().ifPresent(input -> JeiSlots.input(layout, 10, 6, input.ingredient(), input.count()));
        recipe.fluidInput().ifPresent(input -> {
            var slot = layout.addInputSlot(32, 6).setStandardSlotBackground()
                    .setFluidRenderer(input.amount(), false, 16, 16);
            for (FluidStack stack : input.getFluids()) {
                addFluid(slot, stack);
            }
        });
        if (!recipe.result().isEmpty()) {
            layout.addOutputSlot(95, 6).setOutputSlotBackground().addItemStack(recipe.result());
        }
        FluidStack fluid = recipe.fluidOutput();
        if (!fluid.isEmpty()) {
            addFluid(layout.addOutputSlot(117, 6).setOutputSlotBackground()
                    .setFluidRenderer(fluid.getAmount(), false, 16, 16), fluid);
        }
    }

    private static void addFluid(IRecipeSlotBuilder slot, FluidStack stack) {
        slot.addFluidStack(stack.getFluid(), stack.getAmount(), stack.getComponentsPatch());
    }

    @Override
    public void createRecipeExtras(IRecipeExtrasBuilder extras, CoolingRecipe recipe, IFocusGroup focuses) {
        extras.addAnimatedRecipeArrowWidget(recipe.duration()).setPosition(60, 6);
        extras.addText(MachineRecipeText.baseLines(recipe.duration(), recipe.energyPerTick()), 138, 24)
                .setPosition(4, 32);
    }
}
