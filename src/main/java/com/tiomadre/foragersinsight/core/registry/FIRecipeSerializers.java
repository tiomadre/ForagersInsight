package com.tiomadre.foragersinsight.core.registry;

import net.minecraft.core.registries.Registries;

import com.tiomadre.foragersinsight.data.server.recipes.FIDiffusingRecipes;
import com.tiomadre.foragersinsight.data.server.recipes.FIDiffusingRecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import com.tiomadre.foragersinsight.common.crafting.WaxedBootsRecipe;
import com.tiomadre.foragersinsight.core.ForagersInsight;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class FIRecipeSerializers {
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, ForagersInsight.MOD_ID);

    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, ForagersInsight.MOD_ID);

    public static final DeferredHolder<RecipeType<?>, RecipeType<FIDiffusingRecipes>> DIFFUSING_TYPE =
            RECIPE_TYPES.register("diffusing", () -> new RecipeType<FIDiffusingRecipes>() {
                @Override
                public String toString() {
                    return ForagersInsight.rl("diffusing").toString();
                }
            });

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<FIDiffusingRecipes>> DIFFUSING =
            RECIPE_SERIALIZERS.register("diffusing", FIDiffusingRecipeSerializer::new);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<WaxedBootsRecipe>> WAXED_BOOTS = RECIPE_SERIALIZERS.register(
            "crafting_special_waxedboots",
            () -> new net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer<>(WaxedBootsRecipe::new)
    );
}