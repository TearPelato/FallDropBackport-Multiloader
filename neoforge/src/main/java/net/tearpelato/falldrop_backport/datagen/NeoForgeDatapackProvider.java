package net.tearpelato.falldrop_backport.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.tearpelato.falldrop_backport.Constants;
import net.tearpelato.falldrop_backport.datagen.villager.CommonWanderingTraderTrades;
import net.tearpelato.falldrop_backport.init.ModArcheType;
import net.tearpelato.falldrop_backport.init.ModBiomes;
import net.tearpelato.falldrop_backport.init.ModJukeboxSongs;
import net.tearpelato.falldrop_backport.init.ModNoises;
import net.tearpelato.falldrop_backport.worldgen.ModConfiguredFeatures;
import net.tearpelato.falldrop_backport.worldgen.ModPlacedFeatures;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class NeoForgeDatapackProvider extends DatapackBuiltinEntriesProvider {

    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, ModConfiguredFeatures::bootstrap)
            .add(Registries.PLACED_FEATURE, ModPlacedFeatures::bootstrap)
            //.add(Registries.BIOME, ModBiomes::bootstrap)
            .add(Registries.VILLAGER_TRADE, CommonWanderingTraderTrades::bootstrap)
            .add(Registries.JUKEBOX_SONG, ModJukeboxSongs::bootstrap)
            .add(Registries.NOISE, ModNoises::bootstrap);
            //.add(Registries.SULFUR_CUBE_ARCHETYPE, ModArcheType::bootstrap);

    public NeoForgeDatapackProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(Constants.NAMESPACE));
    }
}