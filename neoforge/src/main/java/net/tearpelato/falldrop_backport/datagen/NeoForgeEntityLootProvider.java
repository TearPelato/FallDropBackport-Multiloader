package net.tearpelato.falldrop_backport.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.entity.EntityType;
import net.tearpelato.falldrop_backport.init.ModEntities;

import java.util.stream.Stream;

public class NeoForgeEntityLootProvider extends CommonEntityLootableProvider {
    public NeoForgeEntityLootProvider(HolderLookup.Provider registries) {
        super(registries);
    }

    @Override
    protected Stream<EntityType<?>> getKnownEntityTypes() {
        return Stream.of(ModEntities.FROSTBITE.get());
    }
}
