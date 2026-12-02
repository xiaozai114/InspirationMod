package com.starcrosser.inspiration.item.custom;

import com.starcrosser.inspiration.item.tool.ModToolTiers;
import com.starcrosser.inspiration.item.tool.ToolDurability;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public final class EphemeralAlloyPickaxe extends ExperiencePickaxe {
    private static final int MINING_MULTIPLIER = 16;

    public EphemeralAlloyPickaxe(Properties properties) {
        super(ModToolTiers.ephemeralUpgrade(Tiers.DIAMOND, ToolDurability.EXP_PICKAXE), 0, -2.4F, 1, properties);
    }

    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        float baseSpeed = super.getDestroySpeed(stack, state);
        return stack.isCorrectToolForDrops(state) ? baseSpeed * MINING_MULTIPLIER : baseSpeed;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flags) {
        super.appendHoverText(stack, context, lines, flags);
        lines.add(Component.translatable("tooltip.inspiration.ephemeral_alloy_pickaxe.speed", MINING_MULTIPLIER));
    }
}
