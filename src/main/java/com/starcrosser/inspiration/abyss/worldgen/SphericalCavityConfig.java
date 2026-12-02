package com.starcrosser.inspiration.abyss.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.valueproviders.ConstantFloat;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.carver.CarverConfiguration;
import net.minecraft.world.level.levelgen.carver.CarverDebugSettings;
import net.minecraft.world.level.levelgen.heightproviders.ConstantHeight;

final class SphericalCavityConfig extends CarverConfiguration {
    static final Codec<SphericalCavityConfig> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.floatRange(0.0F, 1.0F).fieldOf("probability").forGetter(config -> config.probability),
            IntProvider.codec(1, 95).fieldOf("radius").forGetter(config -> config.radius),
            RegistryCodecs.homogeneousList(Registries.BLOCK).fieldOf("replaceable").forGetter(config -> config.replaceable)
    ).apply(instance, SphericalCavityConfig::new));

    final IntProvider radius;

    private SphericalCavityConfig(float probability, IntProvider radius, HolderSet<Block> replaceable) {
        super(probability, ConstantHeight.of(VerticalAnchor.bottom()), ConstantFloat.of(1.0F),
                VerticalAnchor.bottom(), CarverDebugSettings.DEFAULT, replaceable);
        this.radius = radius;
    }
}
