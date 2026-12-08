package com.tiomadre.foragersinsight.data.server.recipes;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.tiomadre.foragersinsight.common.block.entity.DiffuserBlockEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public final class FIDiffusingRecipeSerializer implements RecipeSerializer<FIDiffusingRecipes> {
    @Override
    public FIDiffusingRecipes fromJson(ResourceLocation id, JsonObject json) {
        JsonArray inputs = GsonHelper.getAsJsonArray(json, "ingredients");
        validateInputCount(inputs.size());
        List<FIDiffusingRecipes.IngredientCount> ingredients = new ArrayList<>(inputs.size());
        for (JsonElement input : inputs) {
            ingredients.add(FIDiffusingRecipes.IngredientCount.of(Ingredient.fromJson(input), 1));
        }
        return readScent(id, ingredients, json);
    }

    @Override
    public FIDiffusingRecipes fromNetwork(ResourceLocation id, FriendlyByteBuf buffer) {
        int size = buffer.readVarInt();
        validateInputCount(size);
        List<FIDiffusingRecipes.IngredientCount> ingredients = new ArrayList<>(size);
        for (int index = 0; index < size; index++) {
            ingredients.add(FIDiffusingRecipes.IngredientCount.of(Ingredient.fromNetwork(buffer), 1));
        }
        return readScent(id, ingredients, parseScent(buffer.readUtf()));
    }

    @Override
    public void toNetwork(FriendlyByteBuf buffer, FIDiffusingRecipes recipe) {
        buffer.writeVarInt(recipe.ingredients().size());
        for (FIDiffusingRecipes.IngredientCount input : recipe.ingredients()) {
            input.ingredient().toNetwork(buffer);
        }
        buffer.writeUtf(writeSnapshot(recipe));
    }

    static void writeRecipe(JsonObject json, FIDiffusingRecipes recipe) {
        JsonArray ingredients = new JsonArray();
        for (FIDiffusingRecipes.IngredientCount input : recipe.ingredients()) {
            ingredients.add(input.ingredient().toJson());
        }
        json.add("ingredients", ingredients);
        writeScent(json, recipe);
    }

    public static String writeSnapshot(FIDiffusingRecipes recipe) {
        JsonObject json = new JsonObject();
        writeScent(json, recipe);
        return json.toString();
    }

    public static Optional<FIDiffusingRecipes> readSnapshot(ResourceLocation id, String snapshot) {
        try {
            return Optional.of(readScent(id, List.of(), parseScent(snapshot)));
        } catch (JsonParseException exception) {
            return Optional.empty();
        }
    }

    private static JsonObject parseScent(String value) {
        return GsonHelper.convertToJsonObject(JsonParser.parseString(value), "diffuser scent");
    }

    private static void writeScent(JsonObject json, FIDiffusingRecipes recipe) {
        json.addProperty("icon", recipe.icon().toString());
        if (recipe.particle() != null) {
            json.addProperty("particle", recipe.particle().toString());
        }
        json.addProperty("name", recipe.translationKey());
        json.addProperty("description", recipe.descriptionKey());
        json.addProperty("radius", recipe.radius());

        MobEffectInstance instance = recipe.createEffectInstance().orElseThrow();
        ResourceLocation effectId = Objects.requireNonNull(ForgeRegistries.MOB_EFFECTS.getKey(instance.getEffect()));
        JsonObject effect = new JsonObject();
        effect.addProperty("id", effectId.toString());
        effect.addProperty("duration", instance.getDuration());
        effect.addProperty("amplifier", instance.getAmplifier());
        json.add("effect", effect);
    }

    private static FIDiffusingRecipes readScent(ResourceLocation id,
                                               List<FIDiffusingRecipes.IngredientCount> ingredients,
                                               JsonObject json) {
        ResourceLocation icon = readId(GsonHelper.getAsString(json, "icon"), "icon");
        ResourceLocation particle = json.has("particle")
                ? readId(GsonHelper.getAsString(json, "particle"), "particle") : null;
        String name = GsonHelper.getAsString(json, "name");
        String description = GsonHelper.getAsString(json, "description");
        double radius = GsonHelper.getAsDouble(json, "radius");
        if (!Double.isFinite(radius) || radius <= 0 || radius > 64) {
            throw new JsonSyntaxException("Diffuser radius must range from 0 to 64 at its peak");
        }

        JsonObject effectData = GsonHelper.getAsJsonObject(json, "effect");
        ResourceLocation effectId = readId(GsonHelper.getAsString(effectData, "id"), "effect.id");
        MobEffect effect = ForgeRegistries.MOB_EFFECTS.getValue(effectId);
        if (effect == null) {
            throw new JsonSyntaxException("Unknown diffuser effect: " + effectId);
        }
        int duration = GsonHelper.getAsInt(effectData, "duration");
        int amplifier = GsonHelper.getAsInt(effectData, "amplifier", 0);
        if (duration < 1 || amplifier < 0 || amplifier > 255) {
            throw new JsonSyntaxException("Diffused effects need a positive duration and amplifier value from 0 to 255");
        }

        return new FIDiffusingRecipes(id, ingredients, icon, particle, name, description, radius,
                () -> new MobEffectInstance(effect, duration, amplifier), -1);
    }

    private static void validateInputCount(int size) {
        if (size < 1 || size > DiffuserBlockEntity.INPUT_SLOT_COUNT) {
            throw new JsonSyntaxException("Diffusing recipes require 1-3 ingredient entries");
        }
    }

    private static ResourceLocation readId(String value, String field) {
        ResourceLocation id = ResourceLocation.tryParse(value);
        if (id == null) {
            throw new JsonSyntaxException("Invalid diffuser recipe " + field + ": " + value);
        }
        return id;
    }
}
