package com.tiomadre.foragersinsight.data.server.recipes;

import net.minecraft.core.registries.Registries;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.tiomadre.foragersinsight.common.block.entity.DiffuserBlockEntity;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;

import java.util.List;
import java.util.Optional;

public final class FIDiffusingRecipeSerializer implements RecipeSerializer<FIDiffusingRecipes> {
    private static final ResourceLocation UNBOUND_ID =
            ResourceLocation.fromNamespaceAndPath("foragersinsight", "unbound_diffusing_recipe");
    private static final Codec<FIDiffusingRecipes.IngredientCount> INPUT_CODEC = Ingredient.CODEC_NONEMPTY.xmap(
            ingredient -> FIDiffusingRecipes.IngredientCount.of(ingredient, 1),
            FIDiffusingRecipes.IngredientCount::ingredient);
    private static final MapCodec<FIDiffusingRecipes> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            INPUT_CODEC.listOf(1, DiffuserBlockEntity.INPUT_SLOT_COUNT).fieldOf("ingredients").forGetter(FIDiffusingRecipes::ingredients),
            ResourceLocation.CODEC.fieldOf("icon").forGetter(FIDiffusingRecipes::icon),
            ResourceLocation.CODEC.optionalFieldOf("particle").forGetter(recipe -> Optional.ofNullable(recipe.particle())),
            Codec.STRING.fieldOf("name").forGetter(FIDiffusingRecipes::translationKey),
            Codec.STRING.fieldOf("description").forGetter(FIDiffusingRecipes::descriptionKey),
            Codec.doubleRange(Double.MIN_VALUE, 64).fieldOf("radius").forGetter(FIDiffusingRecipes::radius),
            EffectData.CODEC.fieldOf("effect").forGetter(recipe -> EffectData.from(recipe.createEffectInstance().orElseThrow()))
    ).apply(instance, (ingredients, icon, particle, name, description, radius, effect) ->
            new FIDiffusingRecipes(UNBOUND_ID, ingredients, icon, particle.orElse(null), name, description,
                    radius, effect::create, -1)));

    @Override
    public MapCodec<FIDiffusingRecipes> codec() {
        return CODEC;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, FIDiffusingRecipes> streamCodec() {
        return net.minecraft.network.codec.ByteBufCodecs.fromCodecWithRegistries(CODEC.codec());
    }

    private record EffectData(Holder<MobEffect> effect, int duration, int amplifier) {
        private static final Codec<EffectData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                MobEffect.CODEC.fieldOf("id").forGetter(EffectData::effect),
                Codec.intRange(1, Integer.MAX_VALUE).fieldOf("duration").forGetter(EffectData::duration),
                Codec.intRange(0, 255).optionalFieldOf("amplifier", 0).forGetter(EffectData::amplifier)
        ).apply(instance, EffectData::new));

        private static EffectData from(MobEffectInstance instance) {
            return new EffectData(instance.getEffect(), instance.getDuration(), instance.getAmplifier());
        }

        private MobEffectInstance create() {
            return new MobEffectInstance(effect, duration, amplifier);
        }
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
        ResourceLocation effectId = instance.getEffect().unwrapKey().orElseThrow().location();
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
        Holder<MobEffect> effect = BuiltInRegistries.MOB_EFFECT.getHolder(effectId).orElse(null);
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

    private static ResourceLocation readId(String value, String field) {
        ResourceLocation id = ResourceLocation.tryParse(value);
        if (id == null) {
            throw new JsonSyntaxException("Invalid diffuser recipe " + field + ": " + value);
        }
        return id;
    }
}
