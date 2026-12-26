package net.tearpelato.falldrop_backport.mob_effects;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.tearpelato.falldrop_backport.init.ModParticleTypes;

public class FreezingMobEffect extends MobEffect {
    public FreezingMobEffect(final MobEffectCategory category, final int color) {
        super(category, color, ModParticleTypes.freezing());
    }

    @Override
    public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity mob, int amplification) {
        if (mob.canFreeze() && !mob.isOnFire() && !mob.isInLava()) {
            mob.setTicksFrozen(Math.min(mob.getTicksRequiredToFreeze() + 2, mob.getTicksFrozen() + 3));
        }
        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }
}
