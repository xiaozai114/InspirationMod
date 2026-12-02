package com.starcrosser.inspiration.mixin;

import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LivingEntity.class)
public interface LivingEntityDamageAccessor {
    @Accessor("lastHurt")
    float inspiration$getLastHurt();

    @Accessor("lastHurt")
    void inspiration$setLastHurt(float amount);
}
