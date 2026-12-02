package com.starcrosser.inspiration.machine.block;

import com.hrznstudio.titanium.block.RotatableBlock;
import com.hrznstudio.titanium.module.BlockWithTile;
import com.starcrosser.inspiration.machine.blockentity.CoolerTile;
import com.starcrosser.inspiration.machine.spec.MachineSpec;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.function.Supplier;

public final class CoolerBlock extends RotatableBlock<CoolerTile> {
    private final MachineSpec spec;
    private final Supplier<BlockWithTile> entry;

    public CoolerBlock(String name, int tier, Supplier<BlockWithTile> entry) {
        super(name, Properties.ofFullCopy(Blocks.IRON_BLOCK).requiresCorrectToolForDrops(), CoolerTile.class);
        this.spec = MachineSpec.of(tier, 1, 1, DyeColor.LIGHT_BLUE);
        this.entry = entry;
    }

    @Override
    public RotationType getRotationType() {
        return RotationType.FOUR_WAY;
    }

    @Override
    public BlockEntityType.BlockEntitySupplier<CoolerTile> getTileEntityFactory() {
        return (pos, state) -> new CoolerTile(spec, this, entry.get().type().get(), pos, state);
    }
}
