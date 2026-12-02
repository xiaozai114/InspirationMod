package com.starcrosser.inspiration.abyss.worldgen;

import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.chunk.CarvingMask;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.carver.CarvingContext;
import net.minecraft.world.level.levelgen.carver.WorldCarver;

final class SphericalCavityCarver extends WorldCarver<SphericalCavityConfig> {
    SphericalCavityCarver() {
        super(SphericalCavityConfig.CODEC);
    }

    @Override
    public boolean isStartChunk(SphericalCavityConfig config, RandomSource random) {
        return random.nextFloat() < config.probability;
    }

    @Override
    public boolean carve(CarvingContext context, SphericalCavityConfig config, ChunkAccess chunk,
                         Function<BlockPos, Holder<Biome>> biomes, RandomSource random, Aquifer aquifer,
                         ChunkPos origin, CarvingMask mask) {
        // Vanilla replays this origin's seed for every target chunk within eight chunks of it.
        // Sample the whole sphere before clipping to the target; never load or modify its neighbors.
        int radius = config.radius.sample(random);
        int firstCenterY = context.getMinGenY() + 1 + radius;
        int lastCenterY = context.getMinGenY() + context.getGenDepth() - 2 - radius;
        if (firstCenterY > lastCenterY) {
            return false;
        }
        int centerX = origin.getBlockX(random.nextInt(16));
        int centerZ = origin.getBlockZ(random.nextInt(16));
        int centerY = random.nextIntBetweenInclusive(firstCenterY, lastCenterY);
        ChunkPos target = chunk.getPos();
        int xMin = Math.max(target.getMinBlockX(), centerX - radius);
        int xMax = Math.min(target.getMaxBlockX(), centerX + radius);
        int zMin = Math.max(target.getMinBlockZ(), centerZ - radius);
        int zMax = Math.min(target.getMaxBlockZ(), centerZ + radius);
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        boolean carved = false;
        for (int x = xMin; x <= xMax; x++) {
            int dx = x - centerX;
            for (int z = zMin; z <= zMax; z++) {
                int dz = z - centerZ;
                int remaining = radius * radius - dx * dx - dz * dz;
                if (remaining < 0) {
                    continue;
                }
                int dy = (int) Math.sqrt(remaining);
                for (int y = centerY - dy; y <= centerY + dy; y++) {
                    pos.set(x, y, z);
                    if (canReplaceBlock(config, chunk.getBlockState(pos))) {
                        chunk.setBlockState(pos, CAVE_AIR, false);
                        mask.set(x & 15, y, z & 15);
                        carved = true;
                    }
                }
            }
        }
        return carved;
    }
}
