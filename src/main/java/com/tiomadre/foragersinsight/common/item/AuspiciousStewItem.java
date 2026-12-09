package com.tiomadre.foragersinsight.common.item;

import net.minecraft.core.registries.Registries;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.item.ConsumableItem;

public class AuspiciousStewItem extends ConsumableItem {
    private static final int EFFECT_DURATION = 400;
    private static final String EFFECT_TAG = "AuspiciousEffect";

    public AuspiciousStewItem(Properties properties, boolean hasFoodEffectTooltip) {
        super(properties, hasFoodEffectTooltip);
    }

    public static ItemStack withEffect(ItemStack stack, Holder<MobEffect> effect) {
        ResourceLocation id = effect.unwrapKey().orElseThrow().location();
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putString(EFFECT_TAG, id.toString()));
        return stack;
    }

    @Override
    public void affectConsumer(ItemStack stack, Level level, LivingEntity entity) {
        if (level.isClientSide) {
            return;
        }
        var tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        if (tag == null || !tag.contains(EFFECT_TAG, Tag.TAG_STRING)) {
            return;
        }
        ResourceLocation effectId = ResourceLocation.tryParse(tag.getString(EFFECT_TAG));
        if (effectId == null) {
            return;
        }
        Holder<MobEffect> effect = BuiltInRegistries.MOB_EFFECT.getHolder(effectId).orElse(null);
        if (effect != null) {
            entity.addEffect(new MobEffectInstance(effect, EFFECT_DURATION));
        }
    }
}