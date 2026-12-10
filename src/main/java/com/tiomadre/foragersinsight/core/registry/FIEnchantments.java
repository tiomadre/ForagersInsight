package com.tiomadre.foragersinsight.core.registry;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.tiomadre.foragersinsight.core.ForagersInsight;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.resources.HolderSetCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShearsItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.holdersets.HolderSetType;
import net.neoforged.neoforge.registries.holdersets.ICustomHolderSet;
import net.neoforged.neoforge.registries.holdersets.OrHolderSet;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import vectorwing.farmersdelight.common.item.KnifeItem;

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
                new FarmhandToolSet<>(Registries.ITEM, items.getOrThrow(FARMHAND_ITEMS)), 5, 1,
                Enchantment.constantCost(11), Enchantment.constantCost(16),
                2, EquipmentSlotGroup.MAINHAND)).build(FARMHAND.location()));
        context.register(LUCK_OF_THE_TREES, Enchantment.enchantment(Enchantment.definition(
                HolderSet.direct(Items.BRUSH.builtInRegistryHolder()), 2, 3,
                Enchantment.dynamicCost(15, 10), Enchantment.dynamicCost(40, 10),
                4, EquipmentSlotGroup.MAINHAND)).build(LUCK_OF_THE_TREES.location()));
    }

    private static final DeferredRegister<HolderSetType> HOLDER_SET_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.HOLDER_SET_TYPES, ForagersInsight.MOD_ID);
    private static final DeferredHolder<HolderSetType, FarmhandToolType> FARMHAND_TOOL_TYPE = HOLDER_SET_TYPES.register("farmhand_tools", FarmhandToolType::new);

    public static void register(IEventBus bus) {
        HOLDER_SET_TYPES.register(bus);
    }

    private static final class FarmhandToolSet<T> extends OrHolderSet<T> {
        private final HolderSet<T> taggedItems;

        private FarmhandToolSet(ResourceKey<? extends Registry<T>> registryKey, HolderSet<T> taggedItems) {
            super(taggedItems, matchingTools(registryKey));
            this.taggedItems = taggedItems;
        }

        private static <T> HolderSet<T> matchingTools(ResourceKey<? extends Registry<T>> registryKey) {
            if (!Registries.ITEM.equals(registryKey)) {
                throw new IllegalArgumentException("Farmhand requires particular tools");
            }
            @SuppressWarnings("unchecked")
            Registry<T> items = (Registry<T>) BuiltInRegistries.ITEM;
            return HolderSet.direct(items.holders()
                    .filter(holder -> holder.value() instanceof HoeItem
                            || holder.value() instanceof ShearsItem
                            || holder.value() instanceof KnifeItem)
                    .toList());
        }

        @Override
        public HolderSetType type() {
            return FARMHAND_TOOL_TYPE.get();
        }
    }

    private static final class FarmhandToolType implements HolderSetType {
        @Override
        public <T> MapCodec<? extends ICustomHolderSet<T>> makeCodec(
                ResourceKey<? extends Registry<T>> registryKey, Codec<Holder<T>> holderCodec, boolean forceList) {
            return HolderSetCodec.create(registryKey, holderCodec, forceList).fieldOf("items")
                    .xmap(items -> new FarmhandToolSet<>(registryKey, items), set -> set.taggedItems);
        }

        @Override
        public <T> StreamCodec<RegistryFriendlyByteBuf, ? extends ICustomHolderSet<T>> makeStreamCodec(
                ResourceKey<? extends Registry<T>> registryKey) {
            return ByteBufCodecs.holderSet(registryKey)
                    .map(items -> new FarmhandToolSet<>(registryKey, items), set -> set.taggedItems);
        }
    }
}
