package net.tearpelato.falldrop_backport.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;
import net.tearpelato.falldrop_backport.init.ModBlocks;
import net.tearpelato.falldrop_backport.init.ModItems;
import net.tearpelato.falldrop_backport.init.ModTags;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class CommonRecipeProvider extends RecipeProvider {
    protected CommonRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    private static final List<Item> DYE_ITEMS = List.of(
            Items.DYE.white(), Items.DYE.lightGray(), Items.DYE.gray(), Items.DYE.black(),
            Items.DYE.brown(), Items.DYE.red(), Items.DYE.orange(), Items.DYE.yellow(),
            Items.DYE.lime(), Items.DYE.green(), Items.DYE.cyan(), Items.DYE.lightBlue(),
            Items.DYE.blue(), Items.DYE.purple(), Items.DYE.magenta(), Items.DYE.pink()
    );


    @Override
    public void buildRecipes() {

        stairBuilder(ModBlocks.WHITE_WOOL_STAIRS.get(), Ingredient.of(Blocks.WOOL.white()))
                .unlockedBy(getHasName(Blocks.WOOL.white()), has(Blocks.WOOL.white()))
                .save(output);

        stairBuilder(ModBlocks.LIGHT_GRAY_WOOL_STAIRS.get(), Ingredient.of(Blocks.WOOL.lightGray()))
                .unlockedBy(getHasName(Blocks.WOOL.lightGray()), has(Blocks.WOOL.lightGray()))
                .save(output);

        stairBuilder(ModBlocks.GRAY_WOOL_STAIRS.get(), Ingredient.of(Blocks.WOOL.gray()))
                .unlockedBy(getHasName(Blocks.WOOL.gray()), has(Blocks.WOOL.gray()))
                .save(output);

        stairBuilder(ModBlocks.BLACK_WOOL_STAIRS.get(), Ingredient.of(Blocks.WOOL.black()))
                .unlockedBy(getHasName(Blocks.WOOL.black()), has(Blocks.WOOL.black()))
                .save(output);

        stairBuilder(ModBlocks.BROWN_WOOL_STAIRS.get(), Ingredient.of(Blocks.WOOL.brown()))
                .unlockedBy(getHasName(Blocks.WOOL.brown()), has(Blocks.WOOL.brown()))
                .save(output);

        stairBuilder(ModBlocks.RED_WOOL_STAIRS.get(), Ingredient.of(Blocks.WOOL.red()))
                .unlockedBy(getHasName(Blocks.WOOL.red()), has(Blocks.WOOL.red()))
                .save(output);

        stairBuilder(ModBlocks.ORANGE_WOOL_STAIRS.get(), Ingredient.of(Blocks.WOOL.orange()))
                .unlockedBy(getHasName(Blocks.WOOL.orange()), has(Blocks.WOOL.orange()))
                .save(output);

        stairBuilder(ModBlocks.YELLOW_WOOL_STAIRS.get(), Ingredient.of(Blocks.WOOL.yellow()))
                .unlockedBy(getHasName(Blocks.WOOL.yellow()), has(Blocks.WOOL.yellow()))
                .save(output);

        stairBuilder(ModBlocks.LIME_WOOL_STAIRS.get(), Ingredient.of(Blocks.WOOL.lime()))
                .unlockedBy(getHasName(Blocks.WOOL.lime()), has(Blocks.WOOL.lime()))
                .save(output);

        stairBuilder(ModBlocks.GREEN_WOOL_STAIRS.get(), Ingredient.of(Blocks.WOOL.green()))
                .unlockedBy(getHasName(Blocks.WOOL.green()), has(Blocks.WOOL.green()))
                .save(output);

        stairBuilder(ModBlocks.CYAN_WOOL_STAIRS.get(), Ingredient.of(Blocks.WOOL.cyan()))
                .unlockedBy(getHasName(Blocks.WOOL.cyan()), has(Blocks.WOOL.cyan()))
                .save(output);

        stairBuilder(ModBlocks.LIGHT_BLUE_WOOL_STAIRS.get(), Ingredient.of(Blocks.WOOL.lightBlue()))
                .unlockedBy(getHasName(Blocks.WOOL.lightBlue()), has(Blocks.WOOL.lightBlue()))
                .save(output);

        stairBuilder(ModBlocks.BLUE_WOOL_STAIRS.get(), Ingredient.of(Blocks.WOOL.blue()))
                .unlockedBy(getHasName(Blocks.WOOL.blue()), has(Blocks.WOOL.blue()))
                .save(output);

        stairBuilder(ModBlocks.PURPLE_WOOL_STAIRS.get(), Ingredient.of(Blocks.WOOL.purple()))
                .unlockedBy(getHasName(Blocks.WOOL.purple()), has(Blocks.WOOL.purple()))
                .save(output);

        stairBuilder(ModBlocks.MAGENTA_WOOL_STAIRS.get(), Ingredient.of(Blocks.WOOL.magenta()))
                .unlockedBy(getHasName(Blocks.WOOL.magenta()), has(Blocks.WOOL.magenta()))
                .save(output);

        stairBuilder(ModBlocks.PINK_WOOL_STAIRS.get(), Ingredient.of(Blocks.WOOL.pink()))
                .unlockedBy(getHasName(Blocks.WOOL.pink()), has(Blocks.WOOL.pink()))
                .save(output);

        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_WOOL_SLAB.get(), Blocks.WOOL.white());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_WOOL_SLAB.get(), Blocks.WOOL.lightGray());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_WOOL_SLAB.get(), Blocks.WOOL.gray());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_WOOL_SLAB.get(), Blocks.WOOL.black());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BROWN_WOOL_SLAB.get(), Blocks.WOOL.brown());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_WOOL_SLAB.get(), Blocks.WOOL.red());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_WOOL_SLAB.get(), Blocks.WOOL.orange());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_WOOL_SLAB.get(), Blocks.WOOL.yellow());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_WOOL_SLAB.get(), Blocks.WOOL.lime());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_WOOL_SLAB.get(), Blocks.WOOL.green());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_WOOL_SLAB.get(), Blocks.WOOL.cyan());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_WOOL_SLAB.get(), Blocks.WOOL.lightBlue());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_WOOL_SLAB.get(), Blocks.WOOL.blue());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_WOOL_SLAB.get(), Blocks.WOOL.purple());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_WOOL_SLAB.get(), Blocks.WOOL.magenta());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_WOOL_SLAB.get(), Blocks.WOOL.pink());

        stairBuilder(ModBlocks.WHITE_CONCRETE_STAIRS.get(), Ingredient.of(Blocks.CONCRETE.white()))
                .unlockedBy(getHasName(Blocks.CONCRETE.white()), has(Blocks.CONCRETE.white()))
                .save(output);

        stairBuilder(ModBlocks.LIGHT_GRAY_CONCRETE_STAIRS.get(), Ingredient.of(Blocks.CONCRETE.lightGray()))
                .unlockedBy(getHasName(Blocks.CONCRETE.lightGray()), has(Blocks.CONCRETE.lightGray()))
                .save(output);

        stairBuilder(ModBlocks.GRAY_CONCRETE_STAIRS.get(), Ingredient.of(Blocks.CONCRETE.gray()))
                .unlockedBy(getHasName(Blocks.CONCRETE.gray()), has(Blocks.CONCRETE.gray()))
                .save(output);

        stairBuilder(ModBlocks.BLACK_CONCRETE_STAIRS.get(), Ingredient.of(Blocks.CONCRETE.black()))
                .unlockedBy(getHasName(Blocks.CONCRETE.black()), has(Blocks.CONCRETE.black()))
                .save(output);

        stairBuilder(ModBlocks.BROWN_CONCRETE_STAIRS.get(), Ingredient.of(Blocks.CONCRETE.brown()))
                .unlockedBy(getHasName(Blocks.CONCRETE.brown()), has(Blocks.CONCRETE.brown()))
                .save(output);

        stairBuilder(ModBlocks.RED_CONCRETE_STAIRS.get(), Ingredient.of(Blocks.CONCRETE.red()))
                .unlockedBy(getHasName(Blocks.CONCRETE.red()), has(Blocks.CONCRETE.red()))
                .save(output);

        stairBuilder(ModBlocks.ORANGE_CONCRETE_STAIRS.get(), Ingredient.of(Blocks.CONCRETE.orange()))
                .unlockedBy(getHasName(Blocks.CONCRETE.orange()), has(Blocks.CONCRETE.orange()))
                .save(output);

        stairBuilder(ModBlocks.YELLOW_CONCRETE_STAIRS.get(), Ingredient.of(Blocks.CONCRETE.yellow()))
                .unlockedBy(getHasName(Blocks.CONCRETE.yellow()), has(Blocks.CONCRETE.yellow()))
                .save(output);

        stairBuilder(ModBlocks.LIME_CONCRETE_STAIRS.get(), Ingredient.of(Blocks.CONCRETE.lime()))
                .unlockedBy(getHasName(Blocks.CONCRETE.lime()), has(Blocks.CONCRETE.lime()))
                .save(output);

        stairBuilder(ModBlocks.GREEN_CONCRETE_STAIRS.get(), Ingredient.of(Blocks.CONCRETE.green()))
                .unlockedBy(getHasName(Blocks.CONCRETE.green()), has(Blocks.CONCRETE.green()))
                .save(output);

        stairBuilder(ModBlocks.CYAN_CONCRETE_STAIRS.get(), Ingredient.of(Blocks.CONCRETE.cyan()))
                .unlockedBy(getHasName(Blocks.CONCRETE.cyan()), has(Blocks.CONCRETE.cyan()))
                .save(output);

        stairBuilder(ModBlocks.LIGHT_BLUE_CONCRETE_STAIRS.get(), Ingredient.of(Blocks.CONCRETE.lightBlue()))
                .unlockedBy(getHasName(Blocks.CONCRETE.lightBlue()), has(Blocks.CONCRETE.lightBlue()))
                .save(output);

        stairBuilder(ModBlocks.BLUE_CONCRETE_STAIRS.get(), Ingredient.of(Blocks.CONCRETE.blue()))
                .unlockedBy(getHasName(Blocks.CONCRETE.blue()), has(Blocks.CONCRETE.blue()))
                .save(output);

        stairBuilder(ModBlocks.PURPLE_CONCRETE_STAIRS.get(), Ingredient.of(Blocks.CONCRETE.purple()))
                .unlockedBy(getHasName(Blocks.CONCRETE.purple()), has(Blocks.CONCRETE.purple()))
                .save(output);

        stairBuilder(ModBlocks.MAGENTA_CONCRETE_STAIRS.get(), Ingredient.of(Blocks.CONCRETE.magenta()))
                .unlockedBy(getHasName(Blocks.CONCRETE.magenta()), has(Blocks.CONCRETE.magenta()))
                .save(output);

        stairBuilder(ModBlocks.PINK_CONCRETE_STAIRS.get(), Ingredient.of(Blocks.CONCRETE.pink()))
                .unlockedBy(getHasName(Blocks.CONCRETE.pink()), has(Blocks.CONCRETE.pink()))
                .save(output);

        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_CONCRETE_SLAB.get(), Blocks.CONCRETE.white());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_CONCRETE_SLAB.get(), Blocks.CONCRETE.lightGray());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_CONCRETE_SLAB.get(), Blocks.CONCRETE.gray());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_CONCRETE_SLAB.get(), Blocks.CONCRETE.black());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BROWN_CONCRETE_SLAB.get(), Blocks.CONCRETE.brown());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_CONCRETE_SLAB.get(), Blocks.CONCRETE.red());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_CONCRETE_SLAB.get(), Blocks.CONCRETE.orange());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_CONCRETE_SLAB.get(), Blocks.CONCRETE.yellow());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_CONCRETE_SLAB.get(), Blocks.CONCRETE.lime());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_CONCRETE_SLAB.get(), Blocks.CONCRETE.green());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_CONCRETE_SLAB.get(), Blocks.CONCRETE.cyan());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_CONCRETE_SLAB.get(), Blocks.CONCRETE.lightBlue());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_CONCRETE_SLAB.get(), Blocks.CONCRETE.blue());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_CONCRETE_SLAB.get(), Blocks.CONCRETE.purple());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_CONCRETE_SLAB.get(), Blocks.CONCRETE.magenta());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_CONCRETE_SLAB.get(), Blocks.CONCRETE.pink());

        woodFromLogs(ModBlocks.POPLAR_WOOD.get(), ModBlocks.POPLAR_LOG.get());
        planksFromLogs(ModBlocks.POPLAR_PLANKS.get(), ModTags.Items.POPLAR_LOGS, 4);
        doorBuilder(ModBlocks.POPLAR_DOOR.get(), Ingredient.of(ModBlocks.POPLAR_PLANKS.get()))
                .unlockedBy(getHasName(ModBlocks.POPLAR_PLANKS.get()), has(ModBlocks.POPLAR_PLANKS.get()))
                .save(output);
        trapdoorBuilder(ModBlocks.POPLAR_TRAPDOOR.get(), Ingredient.of(ModBlocks.POPLAR_PLANKS.get()))
                .unlockedBy(getHasName(ModBlocks.POPLAR_PLANKS.get()), has(ModBlocks.POPLAR_PLANKS.get()))
                .save(output);
        stairBuilder(ModBlocks.POPLAR_STAIRS.get(), Ingredient.of(ModBlocks.POPLAR_PLANKS.get()))
                .unlockedBy(getHasName(ModBlocks.POPLAR_PLANKS.get()), has(ModBlocks.POPLAR_PLANKS.get()))
                .save(output);
        slab(RecipeCategory.BUILDING_BLOCKS,ModBlocks.POPLAR_SLAB.get(), ModBlocks.POPLAR_PLANKS.get());
        fenceBuilder(ModBlocks.POPLAR_FENCE.get(), Ingredient.of(ModBlocks.POPLAR_PLANKS.get()))
                .unlockedBy(getHasName(ModBlocks.POPLAR_PLANKS.get()), has(ModBlocks.POPLAR_PLANKS.get()))
                .save(output);
        fenceGateBuilder(ModBlocks.POPLAR_FENCE_GATE.get(), Ingredient.of(ModBlocks.POPLAR_PLANKS.get()))
                .unlockedBy(getHasName(ModBlocks.POPLAR_PLANKS.get()), has(ModBlocks.POPLAR_PLANKS.get()))
                .save(output);
        pressurePlate(ModBlocks.POPLAR_PRESSURE_PLATE.get(), ModBlocks.POPLAR_PLANKS.get());
        buttonBuilder(ModBlocks.POPLAR_BUTTON.get(), Ingredient.of(ModBlocks.POPLAR_PLANKS.get()))
                .unlockedBy(getHasName(ModBlocks.POPLAR_PLANKS.get()), has(ModBlocks.POPLAR_PLANKS.get()))
                .save(output);
        signBuilder(ModBlocks.POPLAR_SIGN.get(), Ingredient.of(ModBlocks.POPLAR_PLANKS.get()))
                .unlockedBy(getHasName(ModBlocks.POPLAR_PLANKS.get()), has(ModBlocks.POPLAR_PLANKS.get()))
                .save(output);
        hangingSignBuilder(ModBlocks.POPLAR_HANGING_SIGN.get(),Ingredient.of(ModBlocks.STRIPPED_POPLAR_LOG.get()));
        woodenBoat(ModItems.POPLAR_BOAT.get(), ModBlocks.POPLAR_PLANKS.get());
        chestBoat(ModItems.POPLAR_CHEST_BOAT.get(), ModItems.POPLAR_BOAT.get());
        shelf(ModBlocks.POPLAR_SHELF.get(), ModBlocks.STRIPPED_POPLAR_LOG.get());
        woodFromLogs(ModBlocks.STRIPPED_POPLAR_WOOD.get(), ModBlocks.STRIPPED_POPLAR_LOG.get());

        cushionRecipe(ModBlocks.WHITE_WOOL_SLAB.get().asItem(), ModItems.CUSHION.white().get());
        cushionRecipe(ModBlocks.LIGHT_GRAY_WOOL_SLAB.get().asItem(), ModItems.CUSHION.lightGray().get());
        cushionRecipe(ModBlocks.GRAY_WOOL_SLAB.get().asItem(), ModItems.CUSHION.gray().get());
        cushionRecipe(ModBlocks.BLACK_WOOL_SLAB.get().asItem(), ModItems.CUSHION.black().get());
        cushionRecipe(ModBlocks.BROWN_WOOL_SLAB.get().asItem(), ModItems.CUSHION.brown().get());
        cushionRecipe(ModBlocks.RED_WOOL_SLAB.get().asItem(), ModItems.CUSHION.red().get());
        cushionRecipe(ModBlocks.ORANGE_WOOL_SLAB.get().asItem(), ModItems.CUSHION.orange().get());
        cushionRecipe(ModBlocks.YELLOW_WOOL_SLAB.get().asItem(), ModItems.CUSHION.yellow().get());
        cushionRecipe(ModBlocks.LIME_WOOL_SLAB.get().asItem(), ModItems.CUSHION.lime().get());
        cushionRecipe(ModBlocks.GREEN_WOOL_SLAB.get().asItem(), ModItems.CUSHION.green().get());
        cushionRecipe(ModBlocks.CYAN_WOOL_SLAB.get().asItem(), ModItems.CUSHION.cyan().get());
        cushionRecipe(ModBlocks.LIGHT_BLUE_WOOL_SLAB.get().asItem(), ModItems.CUSHION.lightBlue().get());
        cushionRecipe(ModBlocks.BLUE_WOOL_SLAB.get().asItem(), ModItems.CUSHION.blue().get());
        cushionRecipe(ModBlocks.PURPLE_WOOL_SLAB.get().asItem(), ModItems.CUSHION.purple().get());
        cushionRecipe(ModBlocks.MAGENTA_WOOL_SLAB.get().asItem(), ModItems.CUSHION.magenta().get());
        cushionRecipe(ModBlocks.PINK_WOOL_SLAB.get().asItem(), ModItems.CUSHION.pink().get());
        shaped(RecipeCategory.MISC,ModBlocks.STRAW_BED.get(),4)
                .pattern("###")
                .define('#', Blocks.HAY_BLOCK)
                .unlockedBy(getHasName(Blocks.HAY_BLOCK), this.has(Blocks.HAY_BLOCK))
                .save(this.output);

        colorItemWithDye(DYE_ITEMS, List.of(
                ModBlocks.WHITE_WOOL_STAIRS.get().asItem(), ModBlocks.LIGHT_GRAY_WOOL_STAIRS.get().asItem(), ModBlocks.GRAY_WOOL_STAIRS.get().asItem(), ModBlocks.BLACK_WOOL_STAIRS.get().asItem(),
                ModBlocks.BROWN_WOOL_STAIRS.get().asItem(), ModBlocks.RED_WOOL_STAIRS.get().asItem(), ModBlocks.ORANGE_WOOL_STAIRS.get().asItem(), ModBlocks.YELLOW_WOOL_STAIRS.get().asItem(),
                ModBlocks.LIME_WOOL_STAIRS.get().asItem(), ModBlocks.GREEN_WOOL_STAIRS.get().asItem(), ModBlocks.CYAN_WOOL_STAIRS.get().asItem(), ModBlocks.LIGHT_BLUE_WOOL_STAIRS.get().asItem(),
                ModBlocks.BLUE_WOOL_STAIRS.get().asItem(), ModBlocks.PURPLE_WOOL_STAIRS.get().asItem(), ModBlocks.MAGENTA_WOOL_STAIRS.get().asItem(), ModBlocks.PINK_WOOL_STAIRS.get().asItem()
        ), "wool_stairs_dye", RecipeCategory.BUILDING_BLOCKS);

        colorItemWithDye(DYE_ITEMS, List.of(
                ModBlocks.WHITE_WOOL_SLAB.get().asItem(), ModBlocks.LIGHT_GRAY_WOOL_SLAB.get().asItem(), ModBlocks.GRAY_WOOL_SLAB.get().asItem(), ModBlocks.BLACK_WOOL_SLAB.get().asItem(),
                ModBlocks.BROWN_WOOL_SLAB.get().asItem(), ModBlocks.RED_WOOL_SLAB.get().asItem(), ModBlocks.ORANGE_WOOL_SLAB.get().asItem(), ModBlocks.YELLOW_WOOL_SLAB.get().asItem(),
                ModBlocks.LIME_WOOL_SLAB.get().asItem(), ModBlocks.GREEN_WOOL_SLAB.get().asItem(), ModBlocks.CYAN_WOOL_SLAB.get().asItem(), ModBlocks.LIGHT_BLUE_WOOL_SLAB.get().asItem(),
                ModBlocks.BLUE_WOOL_SLAB.get().asItem(), ModBlocks.PURPLE_WOOL_SLAB.get().asItem(), ModBlocks.MAGENTA_WOOL_SLAB.get().asItem(), ModBlocks.PINK_WOOL_SLAB.get().asItem()
        ), "WOOL_SLAB.get()_dye", RecipeCategory.BUILDING_BLOCKS);

        colorItemWithDye(DYE_ITEMS, List.of(
                ModItems.CUSHION.white().get().asItem(), ModItems.CUSHION.lightGray().get().asItem(), ModItems.CUSHION.gray().get().asItem(), ModItems.CUSHION.black().get().asItem(),
                ModItems.CUSHION.brown().get().asItem(), ModItems.CUSHION.red().get().asItem(), ModItems.CUSHION.orange().get().asItem(), ModItems.CUSHION.yellow().get().asItem(),
                ModItems.CUSHION.lime().get().asItem(), ModItems.CUSHION.green().get().asItem(), ModItems.CUSHION.cyan().get().asItem(), ModItems.CUSHION.lightBlue().get().asItem(),
                ModItems.CUSHION.blue().get().asItem(), ModItems.CUSHION.purple().get().asItem(), ModItems.CUSHION.magenta().get().asItem(), ModItems.CUSHION.pink().get().asItem()
        ), "cushion_dye", RecipeCategory.DECORATIONS);

        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE.get(), Blocks.CALCITE);
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_BRICKS.get(), ModBlocks.POLISHED_CALCITE.get());
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SNOW_BRICKS.get(), Blocks.SNOW_BLOCK);
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_ICE_BRICKS.get(), Blocks.PACKED_ICE);



        stairBuilder(ModBlocks.CALCITE_STAIRS.get(),Ingredient.of(Blocks.CALCITE));
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CALCITE_STAIRS.get(), Blocks.CALCITE);
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CALCITE_WALL.get(), Blocks.CALCITE);

        stairBuilder(ModBlocks.POLISHED_CALCITE_STAIRS.get(),Ingredient.of(ModBlocks.POLISHED_CALCITE.get()));
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_STAIRS.get(), ModBlocks.POLISHED_CALCITE.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_WALL.get(), ModBlocks.POLISHED_CALCITE.get());

        stairBuilder(ModBlocks.POLISHED_CALCITE_BRICK_STAIRS.get(),Ingredient.of(ModBlocks.POLISHED_CALCITE_BRICKS.get()));
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_BRICK_STAIRS.get(), ModBlocks.POLISHED_CALCITE_BRICKS.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_BRICK_WALL.get(), ModBlocks.POLISHED_CALCITE_BRICKS.get());

        stairBuilder(ModBlocks.PACKED_ICE_BRICK_STAIRS.get(),Ingredient.of(ModBlocks.PACKED_ICE_BRICKS.get()));
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_ICE_BRICK_STAIRS.get(), ModBlocks.PACKED_ICE_BRICKS.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_ICE_BRICK_WALL.get(), ModBlocks.PACKED_ICE_BRICKS.get());

        stairBuilder(ModBlocks.SNOW_BRICK_STAIRS.get(),Ingredient.of(ModBlocks.SNOW_BRICKS.get()));
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SNOW_BRICK_STAIRS.get(), ModBlocks.SNOW_BRICKS.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SNOW_BRICK_WALL.get(), ModBlocks.SNOW_BRICKS.get());

        chiseled(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_PACKED_ICE.get(), ModBlocks.PACKED_ICE_BRICK_SLAB.get());

        this.shaped(RecipeCategory.BUILDING_BLOCKS,ModBlocks.CALCITE_PILLAR.get())
                .pattern(" # ")
                .pattern(" # ")
                .define('#', Blocks.CALCITE)
                .unlockedBy("has_calcite", has(Blocks.CALCITE))
                .save(output);

        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE.get(), Blocks.CALCITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CALCITE_STAIRS.get(), Blocks.CALCITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CALCITE_SLAB.get(), Blocks.CALCITE, 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CALCITE_WALL.get(), Blocks.CALCITE);

        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_BRICKS.get(), ModBlocks.POLISHED_CALCITE.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_STAIRS.get(), ModBlocks.POLISHED_CALCITE.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_SLAB.get(), ModBlocks.POLISHED_CALCITE.get(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_WALL.get(), ModBlocks.POLISHED_CALCITE.get());

        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_BRICK_STAIRS.get(), ModBlocks.POLISHED_CALCITE_BRICKS.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_BRICK_SLAB.get(), ModBlocks.POLISHED_CALCITE_BRICKS.get(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_BRICK_WALL.get(), ModBlocks.POLISHED_CALCITE_BRICKS.get());

        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_ICE_BRICKS.get(), Blocks.PACKED_ICE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_ICE_BRICK_STAIRS.get(), ModBlocks.PACKED_ICE_BRICKS.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_ICE_BRICK_SLAB.get(), ModBlocks.PACKED_ICE_BRICKS.get(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_ICE_BRICK_WALL.get(), ModBlocks.PACKED_ICE_BRICKS.get());


    }


    protected void cushionRecipe(final Item woolSlab, final Item result) {
        this.shaped(RecipeCategory.DECORATIONS, result, 1).define('#', woolSlab).group("cushion").unlockedBy(getHasName(woolSlab), this.has(woolSlab)).pattern("###").save(this.output);
    }



    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
            super(packOutput, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new CommonRecipeProvider(registries, output);
        }

        @Override
        public String getName() {
            return "";
        }
    }
}