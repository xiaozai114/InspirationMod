package com.starcrosser.inspiration.abyss.flora;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.state.BlockState;

public final class AbyssSaplingBlock extends SaplingBlock {
    private static final MapCodec<AbyssSaplingBlock> CODEC = simpleCodec(AbyssSaplingBlock::new);

    public AbyssSaplingBlock(Properties properties) {
        super(AbyssFlora.GROWER, properties);
    }

    @Override
    public MapCodec<AbyssSaplingBlock> codec() {
        return CODEC;
    }

    @Override
    protected boolean mayPlaceOn(BlockState substrate, BlockGetter level, BlockPos pos) {
        return substrate.is(AbyssFlora.STONE);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (level.isAreaLoaded(pos, 1) && random.nextInt(7) == 0) {
            advanceTree(level, pos, state, random);
        }
    }
}
