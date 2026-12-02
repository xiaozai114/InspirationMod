package com.starcrosser.inspiration.abyss.travel;

import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** Searches outward from the requested coordinates without modifying the destination. */
final class AbyssLanding {
    private static final int RADIUS = 16;

    private AbyssLanding() {}

    @Nullable
    static Vec3 find(ServerLevel level, ServerPlayer traveler) {
        Vec3 origin = traveler.position();
        if (!level.getWorldBorder().isWithinBounds(BlockPos.containing(origin))) return null;
        if (safe(level, traveler, origin)) return origin;

        Vec3 sameColumn = column(level, traveler, origin.x, origin.y, origin.z);
        if (sameColumn != null) return sameColumn;
        int x = Mth.floor(origin.x), z = Mth.floor(origin.z);
        for (int radius = 1; radius <= RADIUS; radius++) {
            for (int dx = -radius; dx <= radius; dx++) {
                int dz = radius - Math.abs(dx);
                Vec3 spot = column(level, traveler, x + dx + .5, origin.y, z + dz + .5);
                if (spot != null) return spot;
                if (dz > 0) {
                    spot = column(level, traveler, x + dx + .5, origin.y, z - dz + .5);
                    if (spot != null) return spot;
                }
            }
        }
        return null;
    }

    @Nullable
    private static Vec3 column(ServerLevel level, ServerPlayer traveler, double x, double targetY, double z) {
        int min = level.getMinBuildHeight() + 1;
        int max = level.getMaxBuildHeight() - 2;
        int center = Mth.clamp(Mth.floor(targetY), min, max);
        var cursor = new BlockPos.MutableBlockPos();
        int bx = Mth.floor(x), bz = Mth.floor(z);
        if (!level.getWorldBorder().isWithinBounds(cursor.set(bx, center, bz))) return null;
        var chunk = level.getChunk(bx >> 4, bz >> 4);
        for (int distance = 0; distance <= Math.max(center - min, max - center); distance++) {
            for (int side = 0; side < (distance == 0 ? 1 : 2); side++) {
                int y = center + (side == 0 ? -distance : distance);
                if (y < min || y > max) continue;
                if (chunk.getBlockState(cursor.set(bx, y, bz)).isCollisionShapeFullBlock(level, cursor)) continue;
                BlockState floor = chunk.getBlockState(cursor.set(bx, y - 1, bz));
                if (floor.isAir()) continue;
                double height = 1;
                if (!floor.isFaceSturdy(level, cursor, Direction.UP)) {
                    height = 0;
                    for (AABB part : floor.getCollisionShape(level, cursor).toAabbs()) {
                        if (x - bx >= part.minX && x - bx < part.maxX && z - bz >= part.minZ && z - bz < part.maxZ) {
                            height = Math.max(height, part.maxY);
                        }
                    }
                    if (height == 0) continue;
                }
                Vec3 spot = new Vec3(x, y - 1 + height, z);
                if (safe(level, traveler, spot)) return spot;
            }
        }
        return null;
    }

    private static boolean safe(ServerLevel level, ServerPlayer traveler, Vec3 spot) {
        AABB body = traveler.getDimensions(Pose.STANDING).makeBoundingBox(spot);
        if (body.minY < level.getMinBuildHeight() + 1 || body.maxY > level.getMaxBuildHeight()
                || !level.getWorldBorder().isWithinBounds(body)) return false;
        AABB support = new AABB(spot.x - .025, spot.y - .01, spot.z - .025, spot.x + .025, spot.y, spot.z + .025);
        if (!level.getBlockCollisions(traveler, support).iterator().hasNext() || !level.noCollision(traveler, body)) return false;
        for (BlockPos pos : BlockPos.betweenClosed(BlockPos.containing(body.minX, body.minY - .001, body.minZ),
                BlockPos.containing(body.maxX - .00001, body.maxY - .00001, body.maxZ - .00001))) {
            BlockState state = level.getBlockState(pos);
            if (!state.getFluidState().isEmpty() || state.is(BlockTags.FIRE) || state.is(Blocks.CACTUS)
                    || state.is(Blocks.MAGMA_BLOCK) || state.is(Blocks.POWDER_SNOW) || CampfireBlock.isLitCampfire(state)
                    || state.is(Blocks.WITHER_ROSE) || state.is(Blocks.SWEET_BERRY_BUSH)
                    || state.is(Blocks.NETHER_PORTAL) || state.is(Blocks.END_PORTAL) || state.is(Blocks.END_GATEWAY)) return false;
        }
        return true;
    }
}
