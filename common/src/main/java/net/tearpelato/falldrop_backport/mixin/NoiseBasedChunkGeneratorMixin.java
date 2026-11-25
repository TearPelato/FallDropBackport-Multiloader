package net.tearpelato.falldrop_backport.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.*;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.tearpelato.falldrop_backport.init.ModSurfaceRules;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Set;

@Mixin(NoiseBasedChunkGenerator.class)
public class NoiseBasedChunkGeneratorMixin {

    @Shadow @Final
    private Holder<NoiseGeneratorSettings> settings;

    @WrapOperation(
            method = "buildSurface(Lnet/minecraft/world/level/chunk/ChunkAccess;Lnet/minecraft/world/level/levelgen/WorldGenerationContext;Lnet/minecraft/world/level/levelgen/RandomState;Lnet/minecraft/world/level/StructureManager;Lnet/minecraft/world/level/biome/BiomeManager;Lnet/minecraft/world/level/levelgen/blending/Blender;Ljava/util/Set;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/levelgen/NoiseGeneratorSettings;surfaceRule()Lnet/minecraft/world/level/levelgen/SurfaceRules$RuleSource;"
            )
    )
    private SurfaceRules.RuleSource vb$injectSurfaceRules(
            NoiseGeneratorSettings instance,
            Operation<SurfaceRules.RuleSource> original,
            ChunkAccess chunk,
            WorldGenerationContext context,
            RandomState randomState,
            StructureManager structureManager,
            BiomeManager biomeManager,
            Blender blender,
            Set<Holder<Biome>> possibleBiomes
    ) {
        SurfaceRules.RuleSource base = original.call(instance);

        if (this.settings.is(NoiseGeneratorSettings.OVERWORLD)) {
            HolderGetter<Biome> biomes = structureManager.registryAccess()
                    .lookupOrThrow(Registries.BIOME);

            return SurfaceRules.sequence(
                    ModSurfaceRules.makeRules(biomes),
                    base
            );
        }
        return base;
    }
}