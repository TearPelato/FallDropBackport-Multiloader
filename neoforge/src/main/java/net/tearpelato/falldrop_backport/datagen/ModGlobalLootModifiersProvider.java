package net.tearpelato.falldrop_backport.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;
import net.tearpelato.falldrop_backport.Constants;
import net.tearpelato.falldrop_backport.init.ModBlocks;
import net.tearpelato.falldrop_backport.loot_modifier.AddItemModifier;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModGlobalLootModifiersProvider extends GlobalLootModifierProvider {

    public ModGlobalLootModifiersProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, Constants.NAMESPACE);
    }

        @Override
        protected void start() {
            add("chiseled_soulslate_in_ancient_city",
                    new AddItemModifier(
                            new LootItemCondition[] {
                                    LootTableIdCondition.builder(
                                            Constants.vanilla("chests/ancient_city")
                                    ).build()
                            },
                            0,
                            ModBlocks.CHISELED_SOULSHALE.get().asItem().builtInRegistryHolder()
                    ),
                    List.of()
            );
        }
}
