package com.starcrosser.inspiration.machine.recipe;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

public final class CoolingRecipeSerializer implements RecipeSerializer<CoolingRecipe> {
    private static final StreamCodec<RegistryFriendlyByteBuf, CoolingRecipe> STREAM = StreamCodec.composite(
            SizedIngredient.STREAM_CODEC.apply(ByteBufCodecs::optional), CoolingRecipe::itemInput,
            SizedFluidIngredient.STREAM_CODEC.apply(ByteBufCodecs::optional), CoolingRecipe::fluidInput,
            ItemStack.OPTIONAL_STREAM_CODEC, CoolingRecipe::result,
            FluidStack.OPTIONAL_STREAM_CODEC, CoolingRecipe::fluidOutput,
            ByteBufCodecs.VAR_INT, CoolingRecipe::duration,
            ByteBufCodecs.VAR_INT, CoolingRecipe::energyPerTick,
            CoolingRecipe::new);

    @Override
    public MapCodec<CoolingRecipe> codec() {
        return CoolingRecipe.CODEC;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, CoolingRecipe> streamCodec() {
        return STREAM;
    }
}
