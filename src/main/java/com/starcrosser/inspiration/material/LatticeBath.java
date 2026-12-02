package com.starcrosser.inspiration.material;

import com.starcrosser.inspiration.fluid.ModFluids;
import com.starcrosser.inspiration.item.ModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;

import java.util.function.Supplier;

/** Fluids in which a dropped resonant lattice changes form. */
public enum LatticeBath {
    LAVA(() -> Fluids.LAVA, ModItems.FIRE_BATHED_MIND_LATTICE),
    SUPERCOOLED_WATER(ModFluids.Fluids.SUPERCOOLED_WATER, ModItems.ICE_BATHED_MIND_LATTICE);

    private final Supplier<? extends Fluid> fluid;
    private final Supplier<? extends Item> result;

    LatticeBath(Supplier<? extends Fluid> fluid, Supplier<? extends Item> result) {
        this.fluid = fluid;
        this.result = result;
    }

    public Fluid fluid() {
        return fluid.get();
    }

    public Item result() {
        return result.get();
    }

    public boolean matches(FluidState state) {
        return fluid().isSame(state.getType());
    }
}
