package net.tearpelato.falldrop_backport.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.ConversionParams;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.tearpelato.falldrop_backport.init.ModEntities;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Zombie.class)
public abstract class ZombieMixin {

    @Unique
    private static final int falldrop$CONVERSION_TICKS = 600;

    @Unique
    private int falldrop$powderSnowTime;

    @Inject(method = "tick", at = @At("TAIL"))
    private void falldrop$powderSnowConversion(CallbackInfo ci) {
        Zombie self = (Zombie) (Object) this;
        if (!(self.level() instanceof ServerLevel) || !self.isAlive() || self.isNoAi()) return;

        EntityType<?> type = self.getType();
        boolean isZombie = type == EntityTypes.ZOMBIE;
        if (!isZombie && type != EntityTypes.HUSK && type != EntityTypes.DROWNED) return;

        if (!self.isInPowderSnow || falldrop$wearsLeather(self)) {
            falldrop$powderSnowTime = 0;
            return;
        }

        if (++falldrop$powderSnowTime < falldrop$CONVERSION_TICKS) return;

        if (isZombie) {
            self.convertTo(
                    ModEntities.FROSTBITE.get(),
                    ConversionParams.single(self, true, true),
                    converted -> {});
        } else {
            self.convertTo(
                    EntityTypes.ZOMBIE,
                    ConversionParams.single(self, true, true),
                    converted -> {});
        }
    }

    @Unique
    private static boolean falldrop$wearsLeather(Zombie zombie) {
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (zombie.getItemBySlot(slot).is(ItemTags.FREEZE_IMMUNE_WEARABLES)) return true;
        }
        return false;
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void falldrop$save(ValueOutput output, CallbackInfo ci) {
        output.putInt("FallDropPowderSnowTime", falldrop$powderSnowTime);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void falldrop$load(ValueInput input, CallbackInfo ci) {
        falldrop$powderSnowTime = input.getIntOr("FallDropPowderSnowTime", 0);
    }
}