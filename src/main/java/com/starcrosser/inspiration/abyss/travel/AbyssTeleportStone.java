package com.starcrosser.inspiration.abyss.travel;

import java.util.List;
import java.util.Set;
import com.starcrosser.inspiration.abyss.AbyssContent;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public final class AbyssTeleportStone extends Item {
    public AbyssTeleportStone(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stone = player.getItemInHand(hand);
        if (player instanceof ServerPlayer traveler) {
            var key = level.dimension().equals(AbyssContent.DIMENSION) ? Level.OVERWORLD : AbyssContent.DIMENSION;
            var target = traveler.server.getLevel(key);
            var landing = target == null ? null : AbyssLanding.find(target, traveler);
            if (landing == null) {
                traveler.displayClientMessage(Component.translatable("message.inspiration.abyss_no_landing"), true);
                return InteractionResultHolder.fail(stone);
            }
            traveler.stopRiding();
            if (!traveler.teleportTo(target, landing.x, landing.y, landing.z, Set.of(), traveler.getYRot(), traveler.getXRot())) {
                return InteractionResultHolder.fail(stone);
            }
            traveler.setDeltaMovement(Vec3.ZERO);
            traveler.fallDistance = 0;
            traveler.getCooldowns().addCooldown(this, 10);
        }
        return InteractionResultHolder.sidedSuccess(stone, level.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
        lines.add(Component.translatable("tooltip.inspiration.abyss_teleport_stone"));
    }
}
