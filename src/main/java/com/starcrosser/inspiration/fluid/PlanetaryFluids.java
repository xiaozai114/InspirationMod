package com.starcrosser.inspiration.fluid;

import com.starcrosser.inspiration.block.ModBlocks;
import com.starcrosser.inspiration.item.ModItems;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;

final class PlanetaryFluids {
    private PlanetaryFluids() {}

    static BaseFlowingFluid.Properties supercooledWater() {
        return new BaseFlowingFluid.Properties(ModFluids.FluidsTypes.SUPERCOOLED_WATER_TYPE,
                ModFluids.Fluids.SUPERCOOLED_WATER, ModFluids.Fluids.FLOWING_SUPERCOOLED_WATER)
                .bucket(ModItems.SUPERCOOLED_WATER_BUCKET).block(ModBlocks.SUPERCOOLED_WATER);
    }

    static BaseFlowingFluid.Properties moltenAlloy() {
        return new BaseFlowingFluid.Properties(ModFluids.FluidsTypes.MOLTEN_PLANETARY_ALLOY_TYPE,
                ModFluids.Fluids.MOLTEN_PLANETARY_ALLOY, ModFluids.Fluids.FLOWING_MOLTEN_PLANETARY_ALLOY)
                .bucket(ModItems.MOLTEN_PLANETARY_ALLOY_BUCKET).block(ModBlocks.MOLTEN_PLANETARY_ALLOY)
                .slopeFindDistance(2).levelDecreasePerBlock(2).tickRate(30);
    }
}
