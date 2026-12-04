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

    public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity mob, int amplification) {
        if (mob.canFreeze()) {
            mob.setTicksFrozen(Math.min(mob.getTicksRequiredToFreeze(), mob.getTicksFrozen() + 1));
        }

        return true;
    }

    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }
}
