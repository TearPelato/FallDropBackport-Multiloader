package net.tearpelato.falldrop_backport.mixin;

import net.minecraft.core.HolderGetter;
import net.minecraft.data.worldgen.SurfaceRuleData;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.tearpelato.falldrop_backport.init.ModSurfaceRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SurfaceRuleData.class)
public abstract class SurfaceRuleDataMixin {

    @Inject(method = "overworld", at = @At("RETURN"), cancellable = true)
    private static void vb$overworld(HolderGetter<Biome> biomes, CallbackInfoReturnable<SurfaceRules.RuleSource> cir) {
        cir.setReturnValue(ModSurfaceRules.mergedWith(biomes, cir.getReturnValue()));
    }
}