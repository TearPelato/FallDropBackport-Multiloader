package net.tearpelato.falldrop_backport.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.IntrinsicHolderTagsProvider;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;
import net.tearpelato.falldrop_backport.init.ModEntities;

import java.util.concurrent.CompletableFuture;

public class CommonEntityTagsProvider extends IntrinsicHolderTagsProvider<EntityType<?>> {
    public CommonEntityTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, Registries.ENTITY_TYPE, lookupProvider, entity -> entity.builtInRegistryHolder().key());
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(EntityTypeTags.ZOMBIES)
                .add(ModEntities.FROSTBITE.get());

        tag(EntityTypeTags.BURN_IN_DAYLIGHT)
                .add(ModEntities.FROSTBITE.get());

        tag(EntityTypeTags.SENSITIVE_TO_SMITE)
                .add(ModEntities.FROSTBITE.get());
    }
}
