package com.tiomadre.foragersinsight.core.registry;

import com.tiomadre.foragersinsight.core.ForagersInsight;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;

public final class FIEnchantments {
    public static final ResourceKey<Enchantment> FARMHAND =
            ResourceKey.create(Registries.ENCHANTMENT, ForagersInsight.rl("farmhand"));
    public static final ResourceKey<Enchantment> LUCK_OF_THE_TREES =
            ResourceKey.create(Registries.ENCHANTMENT, ForagersInsight.rl("luck_of_the_trees"));
    public static final TagKey<Item> FARMHAND_ITEMS =
            TagKey.create(Registries.ITEM, ForagersInsight.rl("enchantable/farmhand"));

    private FIEnchantments() {
    }

    public static int level(RegistryAccess registries, ResourceKey<Enchantment> key, ItemStack stack) {
        return registries.registryOrThrow(Registries.ENCHANTMENT).getHolder(key)
                .map(holder -> stack.getEnchantmentLevel(holder))
                .orElse(0);
    }

    public static void bootstrap(BootstrapContext<Enchantment> context) {
        var items = context.lookup(Registries.ITEM);
        context.register(FARMHAND, Enchantment.enchantment(Enchantment.definition(
                items.getOrThrow(FARMHAND_ITEMS), 5, 1,
                Enchantment.constantCost(11), Enchantment.constantCost(16),
                2, EquipmentSlotGroup.MAINHAND)).build(FARMHAND.location()));
        context.register(LUCK_OF_THE_TREES, Enchantment.enchantment(Enchantment.definition(
                HolderSet.direct(Items.BRUSH.builtInRegistryHolder()), 2, 3,
                Enchantment.dynamicCost(15, 10), Enchantment.dynamicCost(40, 10),
                4, EquipmentSlotGroup.MAINHAND)).build(LUCK_OF_THE_TREES.location()));
    }
}
