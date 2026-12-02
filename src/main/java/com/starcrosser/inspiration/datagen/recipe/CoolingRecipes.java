package com.starcrosser.inspiration.datagen.recipe;

import com.starcrosser.inspiration.Inspiration;
import com.starcrosser.inspiration.block.ModBlocks;
import com.starcrosser.inspiration.fluid.ModFluids;
import com.starcrosser.inspiration.item.ModItems;
import com.starcrosser.inspiration.machine.recipe.CoolingRecipe;
import com.starcrosser.inspiration.machine.recipe.FluidExtractingRecipe;
import com.starcrosser.inspiration.material.ModMaterials;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

import java.util.Optional;

public final class CoolingRecipes {
    private CoolingRecipes() {}

    public static void build(RecipeOutput output) {
        add(output, "ice", Optional.empty(), Optional.of(SizedFluidIngredient.of(Fluids.WATER, 1000)), Items.ICE, 100, 20);
        add(output, "packed_ice", Optional.of(SizedIngredient.of(Items.ICE, 1)), Optional.empty(), Items.PACKED_ICE, 200, 40);
        add(output, "blue_ice", Optional.of(SizedIngredient.of(Items.PACKED_ICE, 1)), Optional.empty(), Items.BLUE_ICE, 400, 80);
        add(output, "obsidian", Optional.empty(), Optional.of(SizedFluidIngredient.of(Fluids.LAVA, 1000)), Items.OBSIDIAN, 200, 40);
        add(output, "frigid_ice", Optional.of(SizedIngredient.of(Items.BLUE_ICE, 1)), Optional.empty(),
                ModBlocks.FRIGID_ICE.get(), 12_000, 800);
        add(output, "planetary_alloy", Optional.of(SizedIngredient.of(ModItems.ICE_BATHED_MIND_LATTICE.get(), 1)),
                Optional.of(SizedFluidIngredient.of(ModFluids.Fluids.MOLTEN_PLANETARY_ALLOY.get(), FluidExtractingRecipe.INGOT_AMOUNT)),
                ModMaterials.PLANETARY_ALLOY.item().get(), 192_000, 1_000);
    }

    private static void add(RecipeOutput output, String id, Optional<SizedIngredient> item, Optional<SizedFluidIngredient> fluid,
                            ItemLike result, int duration, int energyPerTick) {
        output.accept(ResourceLocation.fromNamespaceAndPath(Inspiration.MODID, "cooling/" + id),
                new CoolingRecipe(item, fluid, new ItemStack(result), FluidStack.EMPTY, duration, energyPerTick), null);
    }
}
