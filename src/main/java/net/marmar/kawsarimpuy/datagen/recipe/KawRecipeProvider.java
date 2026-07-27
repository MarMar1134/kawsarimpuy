package net.marmar.kawsarimpuy.datagen.recipe;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.marmar.kawsarimpuy.block.KawBlocks;
import net.marmar.kawsarimpuy.item.KawItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;

import java.util.function.Consumer;

public class KawRecipeProvider extends RecipeProvider {
    public KawRecipeProvider(PackOutput packOutput) {
        super(packOutput);
    }

    private static void addCraftingRecipes(Consumer<FinishedRecipe> pConsumer){
        //Chiseled D, A, G
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, KawBlocks.CHISELED_DIORITE.get(), 1)
                .pattern("#")
                .pattern("#")
                .define('#', Items.DIORITE_SLAB)
                .group("chiseled_diorite")
                .unlockedBy(getHasName(Items.DIORITE_SLAB), has(Items.DIORITE_SLAB))
                .unlockedBy(getHasName(KawBlocks.CHISELED_DIORITE.get()), has(KawBlocks.CHISELED_DIORITE.get()))
                .save(pConsumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, KawBlocks.CHISELED_ANDESITE.get(), 1)
                .pattern("#")
                .pattern("#")
                .define('#', Items.ANDESITE_SLAB)
                .group("chiseled_andesite")
                .unlockedBy(getHasName(Items.ANDESITE_SLAB), has(Items.ANDESITE_SLAB))
                .unlockedBy(getHasName(KawBlocks.CHISELED_ANDESITE.get()), has(KawBlocks.CHISELED_ANDESITE.get()))
                .save(pConsumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, KawBlocks.CHISELED_GRANITE.get(), 1)
                .pattern("#")
                .pattern("#")
                .define('#', Items.GRANITE_SLAB)
                .group("chiseled_granite")
                .unlockedBy(getHasName(Items.GRANITE_SLAB), has(Items.GRANITE_SLAB))
                .unlockedBy(getHasName(KawBlocks.CHISELED_GRANITE.get()), has(KawBlocks.CHISELED_GRANITE.get()))
                .save(pConsumer);

        //Chiseled polished D, A, G
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, KawBlocks.CHISELED_POLISHED_DIORITE.get(), 1)
                .pattern("#")
                .pattern("#")
                .define('#', Items.POLISHED_DIORITE_SLAB)
                .group("chiseled_polished_diorite")
                .unlockedBy(getHasName(Items.POLISHED_DIORITE_SLAB), has(Items.POLISHED_DIORITE_SLAB))
                .unlockedBy(getHasName(KawBlocks.CHISELED_POLISHED_DIORITE.get()), has(KawBlocks.CHISELED_POLISHED_DIORITE.get()))
                .save(pConsumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, KawBlocks.CHISELED_POLISHED_ANDESITE.get(), 1)
                .pattern("#")
                .pattern("#")
                .define('#', Items.POLISHED_ANDESITE_SLAB)
                .group("chiseled_polished_andesite")
                .unlockedBy(getHasName(Items.POLISHED_ANDESITE_SLAB), has(Items.POLISHED_ANDESITE_SLAB))
                .unlockedBy(getHasName(KawBlocks.CHISELED_POLISHED_ANDESITE.get()), has(KawBlocks.CHISELED_POLISHED_ANDESITE.get()))
                .save(pConsumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, KawBlocks.CHISELED_POLISHED_GRANITE.get(), 1)
                .pattern("#")
                .pattern("#")
                .define('#', Items.POLISHED_GRANITE_SLAB)
                .group("chiseled_polished_granite")
                .unlockedBy(getHasName(Items.POLISHED_GRANITE_SLAB), has(Items.POLISHED_GRANITE_SLAB))
                .unlockedBy(getHasName(KawBlocks.CHISELED_POLISHED_GRANITE.get()), has(KawBlocks.CHISELED_POLISHED_GRANITE.get()))
                .save(pConsumer);
    }

    private static void addSmeltingRecipes(Consumer<FinishedRecipe> pConsumer){
        //Llama
        smeltingByCampfire(pConsumer, KawItems.LLAMA_MEAT.get(), RecipeCategory.FOOD, KawItems.COOKED_LLAMA_MEAT.get(),
                0.35f, "llama_meat");
        oreSmelting(pConsumer, KawItems.LLAMA_MEAT.get(), RecipeCategory.FOOD, KawItems.COOKED_LLAMA_MEAT.get(),
                0.35f, "llama_meat");
        smoking(pConsumer, KawItems.LLAMA_MEAT.get(), KawItems.COOKED_LLAMA_MEAT.get(), "llama_meat");
    }

    private static void addStonecuttingRecipes(Consumer<FinishedRecipe> pConsumer){
        //Chiseled D, A, G
        stonecutting(pConsumer, Items.DIORITE, KawBlocks.CHISELED_DIORITE.get(), 1);
        stonecutting(pConsumer, Items.ANDESITE, KawBlocks.CHISELED_ANDESITE.get(), 1);
        stonecutting(pConsumer, Items.GRANITE, KawBlocks.CHISELED_GRANITE.get(), 1);

        //Polished D, A, G
        stonecutting(pConsumer, Items.DIORITE, KawBlocks.CHISELED_POLISHED_DIORITE.get(), 1);
        stonecutting(pConsumer, Items.ANDESITE, KawBlocks.CHISELED_POLISHED_ANDESITE.get(), 1);
        stonecutting(pConsumer, Items.GRANITE, KawBlocks.CHISELED_POLISHED_GRANITE.get(), 1);

        stonecutting(pConsumer, Items.POLISHED_DIORITE, KawBlocks.CHISELED_POLISHED_DIORITE.get(), 1);
        stonecutting(pConsumer, Items.POLISHED_ANDESITE, KawBlocks.CHISELED_POLISHED_ANDESITE.get(), 1);
        stonecutting(pConsumer, Items.POLISHED_GRANITE, KawBlocks.CHISELED_POLISHED_GRANITE.get(), 1);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> pConsumer) {
        addCraftingRecipes(pConsumer);
        addSmeltingRecipes(pConsumer);
        addStonecuttingRecipes(pConsumer);
    }

    //Cooking recipes
        //Smelting
        protected static void smeltingByCampfire(Consumer<FinishedRecipe> pFinishedRecipeConsumer, ItemLike pIngredient, RecipeCategory pCategory, ItemLike pResult, float pExperience, String pGroup){
            oreCookingSerializer(pFinishedRecipeConsumer, RecipeSerializer.CAMPFIRE_COOKING_RECIPE, pIngredient, pCategory, pResult, pExperience, 600, pGroup, "from_campfire");
        }
        protected static void oreSmelting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, ItemLike pIngredient, RecipeCategory pCategory, ItemLike pResult, float pExperience, String pGroup){
            oreCookingSerializer(pFinishedRecipeConsumer, RecipeSerializer.SMELTING_RECIPE, pIngredient, pCategory, pResult, pExperience, 200, pGroup, "from_smelting");
        }
        protected static void oreSmelting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, TagKey<Item> pIngredient, ItemLike pResult, float pExperience, String pGroup){
            oreCookingSerializerWithTag(pFinishedRecipeConsumer, RecipeSerializer.SMELTING_RECIPE, pIngredient, RecipeCategory.MISC, pResult, pExperience, 200, pGroup, "from_smelting");
        }

        //Blasting

        //Smoking
        protected static void smoking(Consumer<FinishedRecipe> pFinishedRecipeConsumer, ItemLike pIngredient, ItemLike pResult, String pGroup){
            oreCookingSerializer(pFinishedRecipeConsumer, RecipeSerializer.SMOKING_RECIPE, pIngredient, RecipeCategory.FOOD, pResult, 0.35f, 100, pGroup, "from_smoking");
        }

    //Stonecutting
    protected static void stonecutting(Consumer<FinishedRecipe> consumer, ItemLike input, ItemLike result, int count){
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(input), RecipeCategory.BUILDING_BLOCKS, result, count)
                .unlockedBy(getHasName(input), has(input))
                .save(consumer, Kawsarimpuy.MOD_ID + ":" + getItemName(result) + "_from_stone_cutting_" + getItemName(input));
    }

    //Templates
    protected static void oreCookingSerializer(Consumer<FinishedRecipe> pFinishedRecipeConsumer, RecipeSerializer<? extends AbstractCookingRecipe> pCookingSerializer, ItemLike pIngredient, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup, String pRecipeName){
        SimpleCookingRecipeBuilder.generic(Ingredient.of(pIngredient), pCategory, pResult, pExperience, pCookingTime, pCookingSerializer)
                .group(pGroup)
                .unlockedBy(getHasName(pIngredient), has(pIngredient))
                .save(pFinishedRecipeConsumer, Kawsarimpuy.MOD_ID + ":" + getItemName(pResult) + "_" + pRecipeName + "_" + getItemName(pIngredient));
    }

    protected static void oreCookingSerializerWithTag(Consumer<FinishedRecipe> pFinishedRecipeConsumer, RecipeSerializer<? extends AbstractCookingRecipe> pCookingSerializer, TagKey<Item> pIngredient, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup, String pRecipeName){
        SimpleCookingRecipeBuilder.generic(Ingredient.of(pIngredient), pCategory, pResult, pExperience, pCookingTime, pCookingSerializer)
                .group(pGroup)
                .unlockedBy(pIngredient.toString(), has(pIngredient))
                .save(pFinishedRecipeConsumer, Kawsarimpuy.MOD_ID + ":" + getItemName(pResult) + "_" + pRecipeName);
    }
}
