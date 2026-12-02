package com.starcrosser.inspiration.item.custom;

import com.starcrosser.inspiration.material.LatticeBath;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;

public final class ResonantMindLatticeItem extends Item {
    public ResonantMindLatticeItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean onEntityItemUpdate(ItemStack stack, ItemEntity entity) {
        Level level = entity.level();
        if (level.isClientSide) {
            return false;
        }
        AABB bounds = entity.getBoundingBox().deflate(0.001);
        BlockPos min = BlockPos.containing(bounds.minX, bounds.minY, bounds.minZ);
        BlockPos max = BlockPos.containing(bounds.maxX, bounds.maxY, bounds.maxZ);
        for (BlockPos pos : BlockPos.betweenClosed(min, max)) {
            FluidState fluid = level.getFluidState(pos);
            if (fluid.isEmpty() || pos.getY() + fluid.getHeight(level, pos) <= bounds.minY) {
                continue;
            }
            for (LatticeBath bath : LatticeBath.values()) {
                if (bath.matches(fluid)) {
                    entity.setItem(stack.transmuteCopy(bath.result(), stack.getCount()));
                    return false;
                }
            }
        }
        return false;
    }
}
