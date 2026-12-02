package com.starcrosser.inspiration.item.custom;

import com.starcrosser.inspiration.item.tool.ModToolTiers;
import com.starcrosser.inspiration.item.tool.ToolDurability;
import com.starcrosser.inspiration.mixin.LivingEntityDamageAccessor;
import net.minecraft.network.chat.Component;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public final class EphemeralAlloySword extends ExperienceSword {
    private static final int MAGIC_PERCENT = 5;

    public EphemeralAlloySword(Properties properties) {
        // Offset the iron tier's bonus so the wielder keeps their base attack damage (1 for a player).
        super(ModToolTiers.ephemeralUpgrade(Tiers.IRON, ToolDurability.EXP_SWORD),
                -(int) Tiers.IRON.getAttackDamageBonus(), -2.2F, 5, properties);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!target.level().isClientSide() && target.isAlive()) {
            // The successful physical hit just started i-frames. The magic is part of that same
            // swing; preserve both fields used by vanilla to evaluate the *next* attack.
            LivingEntityDamageAccessor damage = (LivingEntityDamageAccessor) target;
            int cooldown = target.invulnerableTime;
            float previousDamage = damage.inspiration$getLastHurt();
            try {
                target.invulnerableTime = 0;
                DamageSource magic = target.damageSources().source(DamageTypes.INDIRECT_MAGIC, null, attacker);
                target.hurt(magic, target.getMaxHealth() * MAGIC_PERCENT / 100F);
            } finally {
                target.invulnerableTime = cooldown;
                damage.inspiration$setLastHurt(previousDamage);
            }
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flags) {
        super.appendHoverText(stack, context, lines, flags);
        lines.add(Component.translatable("tooltip.inspiration.ephemeral_alloy_sword.magic", MAGIC_PERCENT));
    }
}
