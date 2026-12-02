package com.starcrosser.inspiration.abyss.worldgen;

import com.starcrosser.inspiration.Inspiration;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class AbyssCarvers {
    private static final DeferredRegister<WorldCarver<?>> CARVERS =
            DeferredRegister.create(Registries.CARVER, Inspiration.MODID);

    private AbyssCarvers() {}

    public static void register(IEventBus bus) {
        CARVERS.register("spherical_cavity", SphericalCavityCarver::new);
        CARVERS.register(bus);
    }
}
