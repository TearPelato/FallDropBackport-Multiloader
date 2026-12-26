package net.tearpelato.falldrop_backport.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.tearpelato.falldrop_backport.Constants;
import net.tearpelato.falldrop_backport.init.ModBlocks;
import net.tearpelato.falldrop_backport.init.ModTags;

import java.util.concurrent.CompletableFuture;

public class CommonBlockTagsProvider extends TagsProvider<Block> {
    public CommonBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, Registries.BLOCK, lookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.POPLAR_STAIRS.getKey())
                .add(ModBlocks.POPLAR_PLANKS.getKey())
                .add(ModBlocks.POPLAR_SLAB.getKey())
                .add(ModBlocks.POPLAR_FENCE.getKey())
                .add(ModBlocks.POPLAR_SIGN.getKey())
                .add(ModBlocks.POPLAR_WALL_SIGN.getKey())
                .add(ModBlocks.POPLAR_HANGING_SIGN.getKey())
                .add(ModBlocks.POPLAR_WALL_HANGING_SIGN.getKey())
                .add(ModBlocks.POPLAR_DOOR.getKey())
                .add(ModBlocks.POPLAR_TRAPDOOR.getKey())
                .add(ModBlocks.POPLAR_BUTTON.getKey())
                .add(ModBlocks.POPLAR_PRESSURE_PLATE.getKey());

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.WHITE_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.LIGHT_GRAY_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.GRAY_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.BLACK_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.BROWN_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.RED_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.ORANGE_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.YELLOW_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.LIME_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.GREEN_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.CYAN_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.LIGHT_BLUE_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.BLUE_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.PURPLE_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.MAGENTA_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.PINK_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.WHITE_CONCRETE_SLAB.getKey())
                .add(ModBlocks.LIGHT_GRAY_CONCRETE_SLAB.getKey())
                .add(ModBlocks.GRAY_CONCRETE_SLAB.getKey())
                .add(ModBlocks.BLACK_CONCRETE_SLAB.getKey())
                .add(ModBlocks.BROWN_CONCRETE_SLAB.getKey())
                .add(ModBlocks.RED_CONCRETE_SLAB.getKey())
                .add(ModBlocks.ORANGE_CONCRETE_SLAB.getKey())
                .add(ModBlocks.YELLOW_CONCRETE_SLAB.getKey())
                .add(ModBlocks.LIME_CONCRETE_SLAB.getKey())
                .add(ModBlocks.GREEN_CONCRETE_SLAB.getKey())
                .add(ModBlocks.CYAN_CONCRETE_SLAB.getKey())
                .add(ModBlocks.LIGHT_BLUE_CONCRETE_SLAB.getKey())
                .add(ModBlocks.BLUE_CONCRETE_SLAB.getKey())
                .add(ModBlocks.PURPLE_CONCRETE_SLAB.getKey())
                .add(ModBlocks.MAGENTA_CONCRETE_SLAB.getKey())
                .add(ModBlocks.PINK_CONCRETE_SLAB.getKey())

                .add(ModBlocks.CALCITE_PILLAR.getKey())
                .add(ModBlocks.CALCITE_SLAB.getKey())
                .add(ModBlocks.CALCITE_STAIRS.getKey())
                .add(ModBlocks.CALCITE_WALL.getKey())
                .add(ModBlocks.POLISHED_CALCITE.getKey())
                .add(ModBlocks.POLISHED_CALCITE_SLAB.getKey())
                .add(ModBlocks.POLISHED_CALCITE_STAIRS.getKey())
                .add(ModBlocks.POLISHED_CALCITE_WALL.getKey())
                .add(ModBlocks.POLISHED_CALCITE_BRICKS.getKey())
                .add(ModBlocks.POLISHED_CALCITE_BRICK_SLAB.getKey())
                .add(ModBlocks.POLISHED_CALCITE_BRICK_STAIRS.getKey())
                .add(ModBlocks.POLISHED_CALCITE_BRICK_WALL.getKey())
                .add(ModBlocks.CHISELED_SOULSHALE.getKey())
                .add(ModBlocks.PACKED_ICE_BRICKS.getKey())
                .add(ModBlocks.PACKED_ICE_BRICK_STAIRS.getKey())
                .add(ModBlocks.PACKED_ICE_BRICK_SLAB.getKey())
                .add(ModBlocks.PACKED_ICE_BRICK_WALL.getKey())
                .add(ModBlocks.ICE_CRYSTAL.getKey())
                .add(ModBlocks.ICICLE.getKey())
                .add(ModBlocks.BRITTLE_ICE.getKey())
        ;

        tag(BlockTags.MINEABLE_WITH_HOE).add(ModBlocks.STRAW_BED.getKey());

        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(ModBlocks.SNOW_BRICKS.getKey())
                .add(ModBlocks.SNOW_BRICK_STAIRS.getKey())
                .add(ModBlocks.SNOW_BRICK_SLAB.getKey())
                .add(ModBlocks.SNOW_BRICK_WALL.getKey());

        tag(BlockTags.LOGS)
                .add(ModBlocks.POPLAR_LOG.getKey())
                .add(ModBlocks.POPLAR_WOOD.getKey())
                .add(ModBlocks.STRIPPED_POPLAR_WOOD.getKey())
                .add(ModBlocks.STRIPPED_POPLAR_LOG.getKey());

        tag(BlockTags.LEAVES)
                .add(ModBlocks.RED_POPLAR_LEAVES.getKey())
                .add(ModBlocks.ORANGE_POPLAR_LEAVES.getKey())
                .add(ModBlocks.YELLOW_POPLAR_LEAVES.getKey());


        tag(BlockTags.STAIRS)
                .add(ModBlocks.POPLAR_STAIRS.getKey())
                .add(ModBlocks.WHITE_WOOL_STAIRS.getKey())
                .add(ModBlocks.LIGHT_GRAY_WOOL_STAIRS.getKey())
                .add(ModBlocks.GRAY_WOOL_STAIRS.getKey())
                .add(ModBlocks.BLACK_WOOL_STAIRS.getKey())
                .add(ModBlocks.BROWN_WOOL_STAIRS.getKey())
                .add(ModBlocks.RED_WOOL_STAIRS.getKey())
                .add(ModBlocks.ORANGE_WOOL_STAIRS.getKey())
                .add(ModBlocks.YELLOW_WOOL_STAIRS.getKey())
                .add(ModBlocks.LIME_WOOL_STAIRS.getKey())
                .add(ModBlocks.GREEN_WOOL_STAIRS.getKey())
                .add(ModBlocks.CYAN_WOOL_STAIRS.getKey())
                .add(ModBlocks.LIGHT_BLUE_WOOL_STAIRS.getKey())
                .add(ModBlocks.BLUE_WOOL_STAIRS.getKey())
                .add(ModBlocks.PURPLE_WOOL_STAIRS.getKey())
                .add(ModBlocks.MAGENTA_WOOL_STAIRS.getKey())
                .add(ModBlocks.PINK_WOOL_STAIRS.getKey())
                .add(ModBlocks.WHITE_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.LIGHT_GRAY_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.GRAY_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.BLACK_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.BROWN_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.RED_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.ORANGE_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.YELLOW_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.LIME_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.GREEN_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.CYAN_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.LIGHT_BLUE_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.BLUE_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.PURPLE_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.MAGENTA_CONCRETE_STAIRS.getKey())
                .add(ModBlocks.PINK_CONCRETE_STAIRS.getKey());

        tag(BlockTags.SLABS)
                .add(ModBlocks.POPLAR_SLAB.getKey())
                .add(ModBlocks.WHITE_WOOL_SLAB.getKey())
                .add(ModBlocks.LIGHT_GRAY_WOOL_SLAB.getKey())
                .add(ModBlocks.GRAY_WOOL_SLAB.getKey())
                .add(ModBlocks.BLACK_WOOL_SLAB.getKey())
                .add(ModBlocks.BROWN_WOOL_SLAB.getKey())
                .add(ModBlocks.RED_WOOL_SLAB.getKey())
                .add(ModBlocks.ORANGE_WOOL_SLAB.getKey())
                .add(ModBlocks.YELLOW_WOOL_SLAB.getKey())
                .add(ModBlocks.LIME_WOOL_SLAB.getKey())
                .add(ModBlocks.GREEN_WOOL_SLAB.getKey())
                .add(ModBlocks.CYAN_WOOL_SLAB.getKey())
                .add(ModBlocks.LIGHT_BLUE_WOOL_SLAB.getKey())
                .add(ModBlocks.BLUE_WOOL_SLAB.getKey())
                .add(ModBlocks.PURPLE_WOOL_SLAB.getKey())
                .add(ModBlocks.MAGENTA_WOOL_SLAB.getKey())
                .add(ModBlocks.PINK_WOOL_SLAB.getKey())
                .add(ModBlocks.WHITE_CONCRETE_SLAB.getKey())
                .add(ModBlocks.LIGHT_GRAY_CONCRETE_SLAB.getKey())
                .add(ModBlocks.GRAY_CONCRETE_SLAB.getKey())
                .add(ModBlocks.BLACK_CONCRETE_SLAB.getKey())
                .add(ModBlocks.BROWN_CONCRETE_SLAB.getKey())
                .add(ModBlocks.RED_CONCRETE_SLAB.getKey())
                .add(ModBlocks.ORANGE_CONCRETE_SLAB.getKey())
                .add(ModBlocks.YELLOW_CONCRETE_SLAB.getKey())
                .add(ModBlocks.LIME_CONCRETE_SLAB.getKey())
                .add(ModBlocks.GREEN_CONCRETE_SLAB.getKey())
                .add(ModBlocks.CYAN_CONCRETE_SLAB.getKey())
                .add(ModBlocks.LIGHT_BLUE_CONCRETE_SLAB.getKey())
                .add(ModBlocks.BLUE_CONCRETE_SLAB.getKey())
                .add(ModBlocks.PURPLE_CONCRETE_SLAB.getKey())
                .add(ModBlocks.MAGENTA_CONCRETE_SLAB.getKey())
                .add(ModBlocks.PINK_CONCRETE_SLAB.getKey());

        tag(BlockTags.FENCES).add(ModBlocks.POPLAR_FENCE.getKey());
        tag(BlockTags.FENCE_GATES).add(ModBlocks.POPLAR_FENCE_GATE.getKey());
        tag(BlockTags.DOORS).add(ModBlocks.POPLAR_DOOR.getKey());
        tag(BlockTags.TRAPDOORS).add(ModBlocks.POPLAR_TRAPDOOR.getKey());
        tag(BlockTags.WOODEN_SHELVES).add(ModBlocks.POPLAR_SHELF.getKey());


        tag(BlockTags.FLOWER_POTS)
                .add(ModBlocks.POPLAR_SAPLING_POTTED.getKey())
                .add(ModBlocks.RED_SHRUB_POTTED.getKey());

        tag(BlockTags.WOODEN_BUTTONS).add(ModBlocks.POPLAR_BUTTON.getKey());
        tag(BlockTags.WOODEN_DOORS).add(ModBlocks.POPLAR_DOOR.getKey());
        tag(BlockTags.WOODEN_FENCES).add(ModBlocks.POPLAR_FENCE.getKey());
        tag(BlockTags.WOODEN_SLABS).add(ModBlocks.POPLAR_SLAB.getKey());
        tag(BlockTags.WOODEN_PRESSURE_PLATES).add(ModBlocks.POPLAR_PRESSURE_PLATE.getKey());
        tag(BlockTags.WOODEN_STAIRS).add(ModBlocks.POPLAR_STAIRS.getKey());
        tag(BlockTags.WOODEN_TRAPDOORS).add(ModBlocks.POPLAR_TRAPDOOR.getKey());
        tag(BlockTags.WOODEN_STAIRS).add(ModBlocks.POPLAR_STAIRS.getKey());
        tag(BlockTags.FENCE_GATES).add(ModBlocks.POPLAR_FENCE_GATE.getKey());
        tag(BlockTags.SIGNS).add(ModBlocks.POPLAR_SIGN.getKey());
        tag(BlockTags.ALL_HANGING_SIGNS).add(ModBlocks.POPLAR_HANGING_SIGN.getKey());
       tag(BlockTags.PLANKS).add(ModBlocks.POPLAR_PLANKS.getKey());

        tag(BlockTags.WOOL)
                .add(ModBlocks.WHITE_WOOL_STAIRS.getKey())
                .add(ModBlocks.LIGHT_GRAY_WOOL_STAIRS.getKey())
                .add(ModBlocks.GRAY_WOOL_STAIRS.getKey())
                .add(ModBlocks.BLACK_WOOL_STAIRS.getKey())
                .add(ModBlocks.BROWN_WOOL_STAIRS.getKey())
                .add(ModBlocks.RED_WOOL_STAIRS.getKey())
                .add(ModBlocks.ORANGE_WOOL_STAIRS.getKey())
                .add(ModBlocks.YELLOW_WOOL_STAIRS.getKey())
                .add(ModBlocks.LIME_WOOL_STAIRS.getKey())
                .add(ModBlocks.GREEN_WOOL_STAIRS.getKey())
                .add(ModBlocks.CYAN_WOOL_STAIRS.getKey())
                .add(ModBlocks.LIGHT_BLUE_WOOL_STAIRS.getKey())
                .add(ModBlocks.BLUE_WOOL_STAIRS.getKey())
                .add(ModBlocks.PURPLE_WOOL_STAIRS.getKey())
                .add(ModBlocks.MAGENTA_WOOL_STAIRS.getKey())
                .add(ModBlocks.PINK_WOOL_STAIRS.getKey())
                .add(ModBlocks.WHITE_WOOL_SLAB.getKey())
                .add(ModBlocks.LIGHT_GRAY_WOOL_SLAB.getKey())
                .add(ModBlocks.GRAY_WOOL_SLAB.getKey())
                .add(ModBlocks.BLACK_WOOL_SLAB.getKey())
                .add(ModBlocks.BROWN_WOOL_SLAB.getKey())
                .add(ModBlocks.RED_WOOL_SLAB.getKey())
                .add(ModBlocks.ORANGE_WOOL_SLAB.getKey())
                .add(ModBlocks.YELLOW_WOOL_SLAB.getKey())
                .add(ModBlocks.LIME_WOOL_SLAB.getKey())
                .add(ModBlocks.GREEN_WOOL_SLAB.getKey())
                .add(ModBlocks.CYAN_WOOL_SLAB.getKey())
                .add(ModBlocks.LIGHT_BLUE_WOOL_SLAB.getKey())
                .add(ModBlocks.BLUE_WOOL_SLAB.getKey())
                .add(ModBlocks.PURPLE_WOOL_SLAB.getKey())
                .add(ModBlocks.MAGENTA_WOOL_SLAB.getKey())
                .add(ModBlocks.PINK_WOOL_SLAB.getKey());

        tag(ModTags.Blocks.CUSHION_USES_COLLISION_SHAPE)
                .add(Constants.getBlockKey(Blocks.CAULDRON))
                .add(Constants.getBlockKey(Blocks.WATER_CAULDRON))
                .add(Constants.getBlockKey(Blocks.LAVA_CAULDRON))
                .add(Constants.getBlockKey(Blocks.POWDER_SNOW_CAULDRON))
                .add(Constants.getBlockKey(Blocks.HOPPER))
                .add(Constants.getBlockKey(Blocks.COMPOSTER));

        tag(BlockTags.SPELEOTHEMS).add(ModBlocks.ICICLE.getKey());
        tag(ModTags.Blocks.MELTS_ICICLE_ABOVE).add(Constants.getBlockKey(Blocks.MAGMA_BLOCK));

        tag(ModTags.Blocks.ICE_CREVASSE_REPLACEABLES)
                .add(Constants.getBlockKey(Blocks.MAGMA_BLOCK));

        tag(ModTags.Blocks.ICE_CAVE_ORE_REPLACEABLES)
                .addOptionalTag(BlockTags.STONE_ORE_REPLACEABLES)
                .addOptionalTag(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

        tag(ModTags.Blocks.ICE_CREVASSE_REPLACEABLES)
                .add(Constants.getBlockKey(Blocks.MAGMA_BLOCK))
                .addOptionalTag(BlockTags.BASE_STONE_OVERWORLD)
                .add(Constants.getBlockKey(Blocks.PACKED_ICE))
                .add(Constants.getBlockKey(Blocks.ICE))
                .add(Constants.getBlockKey(Blocks.BLUE_ICE))
                .add(Constants.getBlockKey(Blocks.SNOW_BLOCK))
                .add(Constants.getBlockKey(Blocks.CALCITE));

        tag(ModTags.Blocks.LARGE_ICICLE_REPLACEABLE)
                .addOptionalTag(BlockTags.BASE_STONE_OVERWORLD)
                .add(Constants.getBlockKey(Blocks.PACKED_ICE))
                .add(Constants.getBlockKey(Blocks.ICE))
                .add(Constants.getBlockKey(Blocks.BLUE_ICE))
                .add(Constants.getBlockKey(Blocks.SNOW_BLOCK))
                .add(Constants.getBlockKey(Blocks.CALCITE))
                .add(Constants.getBlockKey(Blocks.STONE))
                .add(Constants.getBlockKey(Blocks.DEEPSLATE));

        tag(ModTags.Blocks.JUKEBOX_CONTAINERS)
                .add(Constants.getBlockKey(Blocks.CHEST))
                .add(Constants.getBlockKey(Blocks.TRAPPED_CHEST))
                .addOptionalTag(BlockTags.COPPER_CHESTS);
    }
}