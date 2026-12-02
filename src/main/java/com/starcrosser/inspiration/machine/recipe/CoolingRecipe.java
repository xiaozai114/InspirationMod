package com.starcrosser.inspiration.machine.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.starcrosser.inspiration.recipe.ModRecipes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

import java.util.Optional;

public final class CoolingRecipe extends InspiredRecipe<CoolingInput> {
    public static final MapCodec<CoolingRecipe> CODEC = RecordCodecBuilder.<CoolingRecipe>mapCodec(builder -> builder.group(
            SizedIngredient.FLAT_CODEC.optionalFieldOf("item_input").forGetter(CoolingRecipe::itemInput),
            SizedFluidIngredient.FLAT_CODEC.optionalFieldOf("fluid_input").forGetter(CoolingRecipe::fluidInput),
            ItemStack.STRICT_CODEC.optionalFieldOf("item_output", ItemStack.EMPTY).forGetter(CoolingRecipe::result),
            FluidStack.CODEC.optionalFieldOf("fluid_output", FluidStack.EMPTY).forGetter(CoolingRecipe::fluidOutput),
            Codec.intRange(1, Integer.MAX_VALUE).fieldOf("duration").forGetter(CoolingRecipe::duration),
            Codec.intRange(1, Integer.MAX_VALUE).fieldOf("energy_per_tick").forGetter(CoolingRecipe::energyPerTick)
    ).apply(builder, CoolingRecipe::new)).validate(recipe -> {
        if (recipe.itemInput.isEmpty() && recipe.fluidInput.isEmpty()) {
            return DataResult.error(() -> "Cooling needs at least one input");
        }
        if (recipe.result().isEmpty() && recipe.fluidOutput.isEmpty()) {
            return DataResult.error(() -> "Cooling needs at least one output");
        }
        return DataResult.success(recipe);
    });

    private final Optional<SizedIngredient> itemInput;
    private final Optional<SizedFluidIngredient> fluidInput;
    private final FluidStack fluidOutput;

    public CoolingRecipe(Optional<SizedIngredient> itemInput, Optional<SizedFluidIngredient> fluidInput,
                         ItemStack itemOutput, FluidStack fluidOutput, int duration, int energyPerTick) {
        super(itemOutput, duration, energyPerTick);
        this.itemInput = itemInput;
        this.fluidInput = fluidInput;
        this.fluidOutput = fluidOutput;
    }

    @Override
    public boolean matches(CoolingInput input, Level level) {
        return itemInput.map(ingredient -> ingredient.test(input.item())).orElse(true)
                && fluidInput.map(ingredient -> ingredient.test(input.fluid())).orElse(true);
    }

    public Optional<SizedIngredient> itemInput() {
        return itemInput;
    }

    public Optional<SizedFluidIngredient> fluidInput() {
        return fluidInput;
    }

    public FluidStack fluidOutput() {
        return fluidOutput;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.COOLING_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return ModRecipes.COOLING_TYPE.get();
    }
}
