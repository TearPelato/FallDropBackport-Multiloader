package net.tearpelato.falldrop_backport.noise;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

import java.util.function.DoubleSupplier;

public class SpatialNoiseThresholdConditionSource implements SurfaceRules.ConditionSource {
    public static final MapCodec<SpatialNoiseThresholdConditionSource> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            ResourceKey.codec(Registries.NOISE).fieldOf("noise").forGetter(condition -> condition.noise),
            Codec.DOUBLE.fieldOf("min_threshold").forGetter(condition -> condition.minThreshold),
            Codec.DOUBLE.fieldOf("max_threshold").forGetter(condition -> condition.maxThreshold)
    ).apply(instance, SpatialNoiseThresholdConditionSource::new));

    private final ResourceKey<NormalNoise.NoiseParameters> noise;
    private final double minThreshold;
    private final double maxThreshold;

    public SpatialNoiseThresholdConditionSource(ResourceKey<NormalNoise.NoiseParameters> noise, double minThreshold, double maxThreshold) {
        this.noise = noise;
        this.minThreshold = minThreshold;
        this.maxThreshold = maxThreshold;
    }



    @Override
    public SurfaceRules.Condition apply(SurfaceRules.Context context) {
        DoubleSupplier noise = ((ContextNoiseSampler) (Object) context).getNoiseSampler3D(this.noise);
        return new NoiseThresholdCondition(this, noise);
    }

    @Override
    public MapCodec<? extends SurfaceRules.ConditionSource> codec() {
        return MAP_CODEC;
    }

    private record NoiseThresholdCondition(SpatialNoiseThresholdConditionSource source, DoubleSupplier noise) implements SurfaceRules.Condition {
        @Override
        public boolean test() {
            double value = noise.getAsDouble();
            return value >= source.minThreshold && value <= source.maxThreshold;
        }
    }
}
