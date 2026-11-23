package net.tearpelato.falldrop_backport.init;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.MapDecorations;
import net.minecraft.world.level.block.ColorCollection;
import net.tearpelato.craftcorelib.api.registry.ObjectRegistries;
import net.tearpelato.falldrop_backport.Constants;
import net.tearpelato.falldrop_backport.item.CushionItem;
import net.tearpelato.falldrop_backport.item.IceBallItem;

public class ModItems {

    public static final ObjectRegistries<Item> POPLAR_SIGN = ObjectRegistries.registerBlockItem(Constants.vanilla("poplar_sign"), ModBlocks.POPLAR_SIGN,
            (block,properties) -> new SignItem(ModBlocks.POPLAR_SIGN.get(), ModBlocks.POPLAR_WALL_SIGN.get(), properties.stacksTo(16)));

    public static final ObjectRegistries<Item> POPLAR_HANGING_SIGN = ObjectRegistries.registerBlockItem(Constants.vanilla("poplar_hanging_sign"), ModBlocks.POPLAR_HANGING_SIGN,
           (block,properties) -> new HangingSignItem(ModBlocks.POPLAR_HANGING_SIGN.get(), ModBlocks.POPLAR_WALL_HANGING_SIGN.get(), properties.stacksTo(16)));

    public static final ObjectRegistries<Item> POPLAR_BOAT = ObjectRegistries.registerItem(Constants.vanilla("poplar_boat"),
            properties -> new BoatItem(ModEntities.POPLAR_BOAT.get(), properties.stacksTo(1)), Item.Properties::new);

    public static final ObjectRegistries<Item> POPLAR_CHEST_BOAT = ObjectRegistries.registerItem(Constants.vanilla("poplar_chest_boat"),
            properties -> new BoatItem(ModEntities.POPLAR_CHEST_BOAT.get(), properties.stacksTo(1)), Item.Properties::new);

    public static ColorCollection<ObjectRegistries<Item>> CUSHION = ObjectRegistries.registerColoredItems(Constants.vanilla("cushion"),
            (color,properties)-> new CushionItem(properties.stacksTo(16), color), Item.Properties::new);

    public static final ObjectRegistries<Item> STRAW_BED = ObjectRegistries.registerBlockItem(Constants.vanilla("straw_bed"), ModBlocks.STRAW_BED,
            (block, properties) -> new BlockItem(block,properties.stacksTo(16)));

    public static final ObjectRegistries<MapItem> OCEAN_MONUMENT_MAP = ObjectRegistries.registerItem(Constants.vanilla("ocean_monument_map"),
            properties -> new MapItem(properties.component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY)), Item.Properties::new);
    public static final ObjectRegistries<MapItem> WOODLAND_MANSION_MAP = ObjectRegistries.registerItem(Constants.vanilla("woodland_mansion_map"),
            properties -> new MapItem(properties.component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY)), Item.Properties::new);
    public static final ObjectRegistries<MapItem> BURIED_TRIAL_MAP = ObjectRegistries.registerItem(Constants.vanilla("buried_trial_map"),
            properties -> new MapItem(properties.component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY)), Item.Properties::new);
    public static final ObjectRegistries<MapItem> JUNGLE_PYRAMID_MAP = ObjectRegistries.registerItem(Constants.vanilla("jungle_pyramid_map"),
            properties -> new MapItem(properties.component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY)), Item.Properties::new);
    public static final ObjectRegistries<MapItem> SWAMP_HUT_MAP = ObjectRegistries.registerItem(Constants.vanilla("swamp_hut_map"),
            properties -> new MapItem(properties.component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY)), Item.Properties::new);
    public static final ObjectRegistries<MapItem> DESERT_VILLAGE_MAP = ObjectRegistries.registerItem(Constants.vanilla("desert_village_map"),
            properties -> new MapItem(properties.component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY)), Item.Properties::new);
    public static final ObjectRegistries<MapItem> PLAINS_VILLAGE_MAP = ObjectRegistries.registerItem(Constants.vanilla("plains_village_map"),
            properties -> new MapItem(properties.component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY)), Item.Properties::new);
    public static final ObjectRegistries<MapItem> SAVANNA_VILLAGE_MAP = ObjectRegistries.registerItem(Constants.vanilla("savanna_village_map"),
            properties -> new MapItem(properties.component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY)), Item.Properties::new);
    public static final ObjectRegistries<MapItem> SNOWY_VILLAGE_MAP = ObjectRegistries.registerItem(Constants.vanilla("snowy_village_map"),
            properties -> new MapItem(properties.component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY)), Item.Properties::new);
    public static final ObjectRegistries<MapItem> TAIGA_VILLAGE_MAP = ObjectRegistries.registerItem(Constants.vanilla("taiga_village_map"),
            properties -> new MapItem(properties.component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY)), Item.Properties::new);
    public static final ObjectRegistries<MapItem> BURIED_TREASURE_MAP = ObjectRegistries.registerItem(Constants.vanilla("buried_treasure_map"),
            properties -> new MapItem(properties.component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY)), Item.Properties::new);
    public static final ObjectRegistries<MapItem> BURIED_ANCIENT_CITY_MAP = ObjectRegistries.registerItem(Constants.vanilla("buried_ancient_city_map"),
            properties -> new MapItem(properties.component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY)), Item.Properties::new);
    public static final ObjectRegistries<MapItem> BURIED_MINESHAFT_MAP = ObjectRegistries.registerItem(Constants.vanilla("buried_mineshaft_map"),
            properties -> new MapItem(properties.component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY)), Item.Properties::new);
    public static final ObjectRegistries<MapItem> DESERT_PYRAMID_MAP = ObjectRegistries.registerItem(Constants.vanilla("desert_pyramid_map"),
            properties -> new MapItem(properties.component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY)), Item.Properties::new);
    public static final ObjectRegistries<MapItem> ABANDONED_CAMP_MAP = ObjectRegistries.registerItem(Constants.vanilla("abandoned_camp_map"),
            properties -> new MapItem(properties.component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY)), Item.Properties::new);
    public static final ObjectRegistries<MapItem> WARM_OCEAN_RUINS_MAP = ObjectRegistries.registerItem(Constants.vanilla("warm_ocena_ruins_map"),
            properties -> new MapItem(properties.component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY)), Item.Properties::new);

    public static final ObjectRegistries<IceBallItem> ICE_BALL = ObjectRegistries.registerItem(Constants.vanilla("ice_ball"),
            properties-> new IceBallItem(properties.stacksTo(16)), Item.Properties::new);

    public static final ObjectRegistries<Item> FLURRY_MUSIC_DISC = ObjectRegistries.registerItem(Constants.vanilla("music_disc_flurry"),
            properties-> new Item(properties.stacksTo(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(ModJukeboxSongs.FLURRY)), Item.Properties::new);

    public static final ObjectRegistries<SpawnEggItem> FROSTBITE_SPAWN_EGG = ObjectRegistries.registerItem(Constants.vanilla("frostbite_spawn_egg"),
            properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.FROSTBITE.get())), Item.Properties::new);



    public static void init() {}

}