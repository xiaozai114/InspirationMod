package com.starcrosser.inspiration.abyss.flora;

import com.mojang.serialization.MapCodec;
import net.minecraft.BlockUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.GrowingPlantBodyBlock;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;
import net.minecraft.world.level.block.state.BlockState;

public final class HangingLightVinesPlantBlock extends GrowingPlantBodyBlock {
    private static final MapCodec<HangingLightVinesPlantBlock> CODEC = simpleCodec(HangingLightVinesPlantBlock::new);

    public HangingLightVinesPlantBlock(Properties properties) {
        super(properties, Direction.DOWN, Block.box(3, 0, 3, 13, 16, 13), false);
    }

    @Override
    protected MapCodec<HangingLightVinesPlantBlock> codec() {
        return CODEC;
    }

    @Override
    protected GrowingPlantHeadBlock getHeadBlock() {
        return AbyssFlora.HANGING_LIGHT_VINES.get();
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        GrowingPlantHeadBlock tip = getHeadBlock();
        return BlockUtil.getTopConnectedBlock(level, pos, this, Direction.DOWN, tip)
                .filter(end -> tip.isValidBonemealTarget(level, end, level.getBlockState(end))).isPresent();
    }
}
