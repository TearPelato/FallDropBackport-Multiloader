package net.tearpelato.falldrop_backport.init;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.tearpelato.craftcorelib.api.registry.ObjectRegistries;
import net.tearpelato.falldrop_backport.Constants;
import net.tearpelato.falldrop_backport.worldgen.feature.CrevasseConfiguration;
import net.tearpelato.falldrop_backport.worldgen.feature.CrevasseFeature;

public class ModFeatures {

    public static final ObjectRegistries<Feature<CrevasseConfiguration>> CREVASSE = ObjectRegistries.registerCustom(BuiltInRegistries.FEATURE, Constants.vanilla("crevasse"),
            ()-> new CrevasseFeature(CrevasseConfiguration.CODEC.codec()));

    public static void init() {}
}
