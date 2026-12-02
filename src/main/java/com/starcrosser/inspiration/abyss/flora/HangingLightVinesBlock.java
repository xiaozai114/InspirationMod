package com.starcrosser.inspiration.abyss.flora;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;
import net.minecraft.world.level.block.NetherVines;
import net.minecraft.world.level.block.state.BlockState;

public final class HangingLightVinesBlock extends GrowingPlantHeadBlock {
    private static final MapCodec<HangingLightVinesBlock> CODEC = simpleCodec(HangingLightVinesBlock::new);
    private static final int MAX_LENGTH = 12;

    public HangingLightVinesBlock(Properties properties) {
        super(properties, Direction.DOWN, Block.box(3, 2, 3, 13, 16, 13), false, 0.1);
    }

    @Override
    protected MapCodec<HangingLightVinesBlock> codec() {
        return CODEC;
    }

    @Override
    protected Block getBodyBlock() {
        return AbyssFlora.HANGING_LIGHT_VINES_PLANT.get();
    }

    @Override
    protected boolean canGrowInto(BlockState state) {
        return state.isAir();
    }

    private int remainingLength(LevelReader level, BlockPos tip) {
        int length = 1;
        while (length < MAX_LENGTH && level.getBlockState(tip.above(length)).is(getBodyBlock())) {
            length++;
        }
        return MAX_LENGTH - length;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (remainingLength(level, pos) > 0) {
            super.randomTick(state, level, pos, random);
        }
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        return super.isValidBonemealTarget(level, pos, state) && remainingLength(level, pos) > 0;
    }

    @Override
    protected int getBlocksToGrowWhenBonemealed(RandomSource random) {
        return NetherVines.getBlocksToGrowWhenBonemealed(random);
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        int growth = Math.min(remainingLength(level, pos), getBlocksToGrowWhenBonemealed(random));
        for (int i = 1; i <= growth && canGrowInto(level.getBlockState(pos.below(i))); i++) {
            int age = Math.min(MAX_AGE, state.getValue(AGE) + i);
            level.setBlockAndUpdate(pos.below(i), state.setValue(AGE, age));
        }
    }
}
