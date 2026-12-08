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
import com.tiomadre.foragersinsight.data.server.tags.FIItemTags;
import com.teamabnormals.blueprint.core.util.registry.RegistryHelper;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(ForagersInsight.MOD_ID)
public class ForagersInsight {
	public static final String MOD_ID = "foragersinsight";

	public static final RegistryHelper REGISTRY_HELPER = new RegistryHelper(MOD_ID);

	public ForagersInsight() {
		ModLoadingContext context = ModLoadingContext.get();
		IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
		MinecraftForge.EVENT_BUS.register(this);

		REGISTRY_HELPER.register(bus);
		FIBoatTypes.register();
		FIAdvancementCriteria.register();
		FIWoodTypes.register();
		FIEnchantments.register(bus);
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

		context.registerConfig(ModConfig.Type.COMMON, FIConfig.COMMON_SPEC);
	}

	public static ResourceLocation rl(String namespace) {
		return new ResourceLocation(MOD_ID, namespace);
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
		gen.addProvider(server, new FIWorldgen(event));
		gen.addProvider(server, new FIAdvancementData(event));


		boolean client = event.includeClient();
		gen.addProvider(client, new FIBlockStates(event));
		gen.addProvider(client, new FIItemModels(event));
		gen.addProvider(client, new FIParticles(event));
	}
}
