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
                .add(Constants.getBlockKey(ModBlocks.POPLAR_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.POPLAR_PLANKS.get()))
                .add(Constants.getBlockKey(ModBlocks.POPLAR_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.POPLAR_FENCE.get()))
                .add(Constants.getBlockKey(ModBlocks.POPLAR_SIGN.get()))
                .add(Constants.getBlockKey(ModBlocks.POPLAR_WALL_SIGN.get()))
                .add(Constants.getBlockKey(ModBlocks.POPLAR_HANGING_SIGN.get()))
                .add(Constants.getBlockKey(ModBlocks.POPLAR_WALL_HANGING_SIGN.get()))
                .add(Constants.getBlockKey(ModBlocks.POPLAR_DOOR.get()))
                .add(Constants.getBlockKey(ModBlocks.POPLAR_TRAPDOOR.get()))
                .add(Constants.getBlockKey(ModBlocks.POPLAR_BUTTON.get()))
                .add(Constants.getBlockKey(ModBlocks.POPLAR_PRESSURE_PLATE.get()));

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(Constants.getBlockKey(ModBlocks.WHITE_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.LIGHT_GRAY_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.GRAY_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.BLACK_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.BROWN_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.RED_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.ORANGE_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.YELLOW_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.LIME_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.GREEN_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.CYAN_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.LIGHT_BLUE_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.BLUE_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.PURPLE_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.MAGENTA_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.PINK_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.WHITE_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.LIGHT_GRAY_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.GRAY_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.BLACK_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.BROWN_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.RED_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.ORANGE_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.YELLOW_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.LIME_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.GREEN_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.CYAN_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.LIGHT_BLUE_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.BLUE_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.PURPLE_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.MAGENTA_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.PINK_CONCRETE_SLAB.get()))

                .add(Constants.getBlockKey(ModBlocks.CALCITE_PILLAR.get()))
                .add(Constants.getBlockKey(ModBlocks.CALCITE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.CALCITE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.CALCITE_WALL.get()))
                .add(Constants.getBlockKey(ModBlocks.POLISHED_CALCITE.get()))
                .add(Constants.getBlockKey(ModBlocks.POLISHED_CALCITE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.POLISHED_CALCITE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.POLISHED_CALCITE_WALL.get()))
                .add(Constants.getBlockKey(ModBlocks.POLISHED_CALCITE_BRICKS.get()))
                .add(Constants.getBlockKey(ModBlocks.POLISHED_CALCITE_BRICK_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.POLISHED_CALCITE_BRICK_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.POLISHED_CALCITE_BRICK_WALL.get()))
                .add(Constants.getBlockKey(ModBlocks.CHISELED_SOULSHALE.get()));

        tag(BlockTags.MINEABLE_WITH_HOE).add(Constants.getBlockKey(ModBlocks.STRAW_BED.get()));

        tag(BlockTags.LOGS)
                .add(Constants.getBlockKey(ModBlocks.POPLAR_LOG.get()))
                .add(Constants.getBlockKey(ModBlocks.POPLAR_WOOD.get()))
                .add(Constants.getBlockKey(ModBlocks.STRIPPED_POPLAR_WOOD.get()))
                .add(Constants.getBlockKey(ModBlocks.STRIPPED_POPLAR_LOG.get()));

        tag(BlockTags.LEAVES)
                .add(Constants.getBlockKey(ModBlocks.RED_POPLAR_LEAVES.get()))
                .add(Constants.getBlockKey(ModBlocks.ORANGE_POPLAR_LEAVES.get()))
                .add(Constants.getBlockKey(ModBlocks.YELLOW_POPLAR_LEAVES.get()));

        tag(BlockTags.STAIRS)
                .add(Constants.getBlockKey(ModBlocks.POPLAR_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.WHITE_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.LIGHT_GRAY_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.GRAY_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.BLACK_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.BROWN_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.RED_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.ORANGE_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.YELLOW_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.LIME_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.GREEN_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.CYAN_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.LIGHT_BLUE_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.BLUE_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.PURPLE_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.MAGENTA_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.PINK_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.WHITE_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.LIGHT_GRAY_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.GRAY_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.BLACK_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.BROWN_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.RED_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.ORANGE_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.YELLOW_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.LIME_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.GREEN_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.CYAN_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.LIGHT_BLUE_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.BLUE_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.PURPLE_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.MAGENTA_CONCRETE_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.PINK_CONCRETE_STAIRS.get()));

        tag(BlockTags.SLABS)
                .add(Constants.getBlockKey(ModBlocks.POPLAR_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.WHITE_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.LIGHT_GRAY_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.GRAY_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.BLACK_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.BROWN_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.RED_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.ORANGE_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.YELLOW_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.LIME_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.GREEN_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.CYAN_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.LIGHT_BLUE_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.BLUE_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.PURPLE_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.MAGENTA_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.PINK_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.WHITE_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.LIGHT_GRAY_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.GRAY_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.BLACK_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.BROWN_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.RED_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.ORANGE_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.YELLOW_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.LIME_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.GREEN_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.CYAN_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.LIGHT_BLUE_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.BLUE_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.PURPLE_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.MAGENTA_CONCRETE_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.PINK_CONCRETE_SLAB.get()));

        tag(BlockTags.FENCES).add(Constants.getBlockKey(ModBlocks.POPLAR_FENCE.get()));
        tag(BlockTags.FENCE_GATES).add(Constants.getBlockKey(ModBlocks.POPLAR_FENCE_GATE.get()));
        tag(BlockTags.DOORS).add(Constants.getBlockKey(ModBlocks.POPLAR_DOOR.get()));
        tag(BlockTags.TRAPDOORS).add(Constants.getBlockKey(ModBlocks.POPLAR_TRAPDOOR.get()));
        tag(BlockTags.WOODEN_SHELVES).add(Constants.getBlockKey(ModBlocks.POPLAR_SHELF.get()));


        tag(BlockTags.FLOWER_POTS)
                .add(Constants.getBlockKey(ModBlocks.POPLAR_SAPLING_POTTED.get()))
                .add(Constants.getBlockKey(ModBlocks.RED_SHRUB_POTTED.get()));

        tag(BlockTags.WOODEN_BUTTONS).add(Constants.getBlockKey(ModBlocks.POPLAR_BUTTON.get()));
        tag(BlockTags.WOODEN_DOORS).add(Constants.getBlockKey(ModBlocks.POPLAR_DOOR.get()));
        tag(BlockTags.WOODEN_FENCES).add(Constants.getBlockKey(ModBlocks.POPLAR_FENCE.get()));
        tag(BlockTags.WOODEN_SLABS).add(Constants.getBlockKey(ModBlocks.POPLAR_SLAB.get()));
        tag(BlockTags.WOODEN_PRESSURE_PLATES).add(Constants.getBlockKey(ModBlocks.POPLAR_PRESSURE_PLATE.get()));
        tag(BlockTags.WOODEN_STAIRS).add(Constants.getBlockKey(ModBlocks.POPLAR_STAIRS.get()));
        tag(BlockTags.WOODEN_TRAPDOORS).add(Constants.getBlockKey(ModBlocks.POPLAR_TRAPDOOR.get()));
        tag(BlockTags.WOODEN_STAIRS).add(Constants.getBlockKey(ModBlocks.POPLAR_STAIRS.get()));
        tag(BlockTags.FENCE_GATES).add(Constants.getBlockKey(ModBlocks.POPLAR_FENCE_GATE.get()));
        tag(BlockTags.SIGNS).add(Constants.getBlockKey(ModBlocks.POPLAR_SIGN.get()));
        tag(BlockTags.ALL_HANGING_SIGNS).add(Constants.getBlockKey(ModBlocks.POPLAR_HANGING_SIGN.get()));
        tag(BlockTags.PLANKS).add(Constants.getBlockKey(ModBlocks.POPLAR_PLANKS.get()));

        tag(BlockTags.WOOL)
                .add(Constants.getBlockKey(ModBlocks.WHITE_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.LIGHT_GRAY_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.GRAY_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.BLACK_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.BROWN_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.RED_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.ORANGE_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.YELLOW_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.LIME_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.GREEN_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.CYAN_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.LIGHT_BLUE_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.BLUE_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.PURPLE_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.MAGENTA_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.PINK_WOOL_STAIRS.get()))
                .add(Constants.getBlockKey(ModBlocks.WHITE_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.LIGHT_GRAY_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.GRAY_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.BLACK_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.BROWN_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.RED_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.ORANGE_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.YELLOW_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.LIME_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.GREEN_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.CYAN_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.LIGHT_BLUE_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.BLUE_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.PURPLE_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.MAGENTA_WOOL_SLAB.get()))
                .add(Constants.getBlockKey(ModBlocks.PINK_WOOL_SLAB.get()));

        tag(ModTags.Blocks.CUSHION_USES_COLLISION_SHAPE)
                .add(Constants.getBlockKey(Blocks.CAULDRON))
                .add(Constants.getBlockKey(Blocks.WATER_CAULDRON))
                .add(Constants.getBlockKey(Blocks.LAVA_CAULDRON))
                .add(Constants.getBlockKey(Blocks.POWDER_SNOW_CAULDRON))
                .add(Constants.getBlockKey(Blocks.HOPPER))
                .add(Constants.getBlockKey(Blocks.COMPOSTER));

        tag(BlockTags.SPELEOTHEMS).add(Constants.getBlockKey(ModBlocks.ICICLE.get()));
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