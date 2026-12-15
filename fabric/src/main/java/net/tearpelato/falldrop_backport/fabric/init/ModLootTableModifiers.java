package net.tearpelato.falldrop_backport.fabric.init;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.tearpelato.falldrop_backport.Constants;
import net.tearpelato.falldrop_backport.init.ModBlocks;
import net.tearpelato.falldrop_backport.init.ModItems;

public class ModLootTableModifiers {

    private static final ResourceKey<LootTable> ANCIENT_CITY =
            ResourceKey.create(Registries.LOOT_TABLE, Constants.vanilla("chests/ancient_city"));
    private static final ResourceKey<LootTable> IGLOO_CHEST =
            ResourceKey.create(Registries.LOOT_TABLE, Constants.vanilla("chests/igloo_chest"));


    public static void init() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (source.isBuiltin() && key.equals(ANCIENT_CITY)) {

                LootPool.Builder pool = LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModBlocks.CHISELED_SOULSHALE.get())
                                .setWeight(3));

                tableBuilder.withPool(pool);
            }
        });

        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (source.isBuiltin() && IGLOO_CHEST.equals(key)) {
                tableBuilder.withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .when(LootItemRandomChanceCondition.randomChance(0.3f))
                        .add(LootItem.lootTableItem(ModItems.FLURRY_MUSIC_DISC.get())));
            }
        });
    }
}