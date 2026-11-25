package net.tearpelato.falldrop_backport.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import net.tearpelato.falldrop_backport.Constants;
import net.tearpelato.falldrop_backport.init.ModBlocks;
import net.tearpelato.falldrop_backport.init.ModItems;
import net.tearpelato.falldrop_backport.init.ModTags;

import java.util.concurrent.CompletableFuture;

public class CommonItemTagsProvider extends TagsProvider<Item> {
    public CommonItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, Registries.ITEM,lookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        tag(ModTags.Items.POPLAR_LOGS)
                .add(Constants.getItemKey(ModBlocks.POPLAR_LOG.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.POPLAR_WOOD.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.STRIPPED_POPLAR_LOG.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.STRIPPED_POPLAR_WOOD.get().asItem()));
        tag(ItemTags.WOODEN_TOOL_MATERIALS).add(Constants.getItemKey(ModBlocks.POPLAR_PLANKS.get().asItem()));
        tag(ItemTags.PLANKS).add(Constants.getItemKey(ModBlocks.POPLAR_PLANKS.get().asItem()));

        tag(ItemTags.WOODEN_BUTTONS).add(Constants.getItemKey(ModBlocks.POPLAR_BUTTON.get().asItem()));
        tag(ItemTags.WOODEN_DOORS).add(Constants.getItemKey(ModBlocks.POPLAR_DOOR.get().asItem()));
        tag(ItemTags.WOODEN_FENCES).add(Constants.getItemKey(ModBlocks.POPLAR_FENCE.get().asItem()));
        tag(ItemTags.WOODEN_SLABS).add(Constants.getItemKey(ModBlocks.POPLAR_SLAB.get().asItem()));
        tag(ItemTags.WOODEN_PRESSURE_PLATES).add(Constants.getItemKey(ModBlocks.POPLAR_PRESSURE_PLATE.get().asItem()));
        tag(ItemTags.WOODEN_STAIRS).add(Constants.getItemKey(ModBlocks.POPLAR_STAIRS.get().asItem()));
        tag(ItemTags.WOODEN_TRAPDOORS).add(Constants.getItemKey(ModBlocks.POPLAR_TRAPDOOR.get().asItem()));
        tag(ItemTags.WOODEN_STAIRS).add(Constants.getItemKey(ModBlocks.POPLAR_STAIRS.get().asItem()));
        tag(ItemTags.FENCE_GATES).add(Constants.getItemKey(ModBlocks.POPLAR_FENCE_GATE.get().asItem()));
        tag(ItemTags.SIGNS).add(Constants.getItemKey(ModBlocks.POPLAR_SIGN.get().asItem()));
        tag(ItemTags.HANGING_SIGNS).add(Constants.getItemKey(ModBlocks.POPLAR_HANGING_SIGN.get().asItem()));
        tag(ItemTags.BOATS).add(Constants.getItemKey(ModItems.POPLAR_BOAT.get()));
        tag(ItemTags.CHEST_BOATS).add(Constants.getItemKey(ModItems.POPLAR_CHEST_BOAT.get()));

        tag(ModTags.Items.WOOL_SET)
                .add(Constants.getItemKey(ModBlocks.WHITE_WOOL_STAIRS.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.LIGHT_GRAY_WOOL_STAIRS.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.GRAY_WOOL_STAIRS.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.BLACK_WOOL_STAIRS.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.BROWN_WOOL_STAIRS.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.RED_WOOL_STAIRS.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.ORANGE_WOOL_STAIRS.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.YELLOW_WOOL_STAIRS.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.LIME_WOOL_STAIRS.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.GREEN_WOOL_STAIRS.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.CYAN_WOOL_STAIRS.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.LIGHT_BLUE_WOOL_STAIRS.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.BLUE_WOOL_STAIRS.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.PURPLE_WOOL_STAIRS.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.MAGENTA_WOOL_STAIRS.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.PINK_WOOL_STAIRS.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.WHITE_WOOL_SLAB.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.LIGHT_GRAY_WOOL_SLAB.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.GRAY_WOOL_SLAB.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.BLACK_WOOL_SLAB.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.BROWN_WOOL_SLAB.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.RED_WOOL_SLAB.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.ORANGE_WOOL_SLAB.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.YELLOW_WOOL_SLAB.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.LIME_WOOL_SLAB.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.GREEN_WOOL_SLAB.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.CYAN_WOOL_SLAB.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.LIGHT_BLUE_WOOL_SLAB.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.BLUE_WOOL_SLAB.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.PURPLE_WOOL_SLAB.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.MAGENTA_WOOL_SLAB.get().asItem()))
                .add(Constants.getItemKey(ModBlocks.PINK_WOOL_SLAB.get().asItem()));
        tag(ModTags.Items.SULFUR_CUBE_ARCHETYPE_COLD).add(Constants.getItemKey(Blocks.BLUE_ICE.asItem()));

    }
}