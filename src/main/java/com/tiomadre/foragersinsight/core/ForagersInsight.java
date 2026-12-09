package com.tiomadre.foragersinsight.core;

import com.tiomadre.foragersinsight.data.server.FIAdvancementData;
import com.tiomadre.foragersinsight.data.server.recipes.FIDiffusingRecipes;
import com.tiomadre.foragersinsight.core.registry.FIEnchantments;
import com.tiomadre.foragersinsight.core.other.FIClientCompat;
import com.tiomadre.foragersinsight.core.registry.FICompostable;
import com.tiomadre.foragersinsight.core.registry.*;
import com.tiomadre.foragersinsight.data.client.FIBlockStates;
import com.tiomadre.foragersinsight.data.client.FIItemModels;
import com.tiomadre.foragersinsight.data.client.FIParticles;
import com.tiomadre.foragersinsight.core.registry.FILoot;
import com.tiomadre.foragersinsight.data.server.FIWorldgen;
import com.tiomadre.foragersinsight.data.server.recipes.FICraftingRecipes;
import com.tiomadre.foragersinsight.data.server.tags.FIBiomeTags;
import com.tiomadre.foragersinsight.data.server.tags.FIBlockTags;
import com.tiomadre.foragersinsight.data.server.tags.FIEnchantmentTags;
import com.tiomadre.foragersinsight.data.server.tags.FIItemTags;
import com.teamabnormals.blueprint.core.util.registry.RegistryHelper;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(ForagersInsight.MOD_ID)
public class ForagersInsight {
	public static final String MOD_ID = "foragersinsight";

	public static final RegistryHelper REGISTRY_HELPER = new RegistryHelper(MOD_ID);

	public ForagersInsight(IEventBus bus, ModContainer container) {

		REGISTRY_HELPER.register(bus);
		FIBoatTypes.register();
		FIAdvancementCriteria.TRIGGERS.register(bus);
		FIWoodTypes.register();
		FIBiomeFeatures.register(bus);
		FIBlockEntityTypes.register(bus);
		FIFoliagePlacerType.FOLIAGE_PLACER_TYPE.register(bus);
		FILootModifiers.LOOT_MODIFIERS.register(bus);
		FIMenuTypes.MENUS.register(bus);
		FIMobEffects.MOB_EFFECTS.register(bus);
		FIParticleTypes.register(bus);
		FITabs.TABS.register(bus);
		FITreeDecoratorTypes.TREE_DECORATOR_TYPES.register(bus);
		FIRecipeSerializers.RECIPE_SERIALIZERS.register(bus);
		FIRecipeSerializers.RECIPE_TYPES.register(bus);
		FITappables.bootstrap();


		bus.addListener(this::commonSetup);
		bus.addListener(this::clientSetup);
		bus.addListener(this::dataSetup);
        bus.addListener((net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent event) ->
                event.registerItem(net.neoforged.neoforge.capabilities.Capabilities.ItemHandler.ITEM,
                        (stack, context) -> com.tiomadre.foragersinsight.common.item.HandbasketItem.inventory(stack),
                        FIItems.HANDBASKET.get()));

		container.registerConfig(ModConfig.Type.COMMON, FIConfig.COMMON_SPEC);
	}

	public static ResourceLocation rl(String namespace) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, namespace);
	}

	private void commonSetup(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			FICompostable.registerCompat();
			FIDiffusingRecipes.bootstrap();
		});
	}

	private void clientSetup(FMLClientSetupEvent event) {
		event.enqueueWork(FIClientCompat::registerCompat);
	}

	private void dataSetup(GatherDataEvent event) {
		DataGenerator gen = event.getGenerator();

		boolean server = event.includeServer();
		FIBlockTags blockTags = new FIBlockTags(event);
		gen.addProvider(server, blockTags);
		gen.addProvider(server, new FIBiomeTags(event));
		gen.addProvider(server, new FIItemTags(event, blockTags));
		gen.addProvider(server, new FILoot(event));
		gen.addProvider(server, new FICraftingRecipes(event));
		FIWorldgen worldgen = new FIWorldgen(event);
		gen.addProvider(server, worldgen);
		gen.addProvider(server, new FIEnchantmentTags(event, worldgen));
		gen.addProvider(server, new FIAdvancementData(event));


		boolean client = event.includeClient();
		gen.addProvider(client, new FIBlockStates(event));
		gen.addProvider(client, new FIItemModels(event));
		gen.addProvider(client, new FIParticles(event));
	}
}
