package com.tiomadre.foragersinsight.core.registry;

import net.minecraft.core.registries.Registries;

import com.tiomadre.foragersinsight.common.worldgen.trees.foliage.*;
import com.tiomadre.foragersinsight.core.ForagersInsight;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class FIFoliagePlacerType {
    public static final DeferredRegister<FoliagePlacerType<?>> FOLIAGE_PLACER_TYPE =
            DeferredRegister.create(Registries.FOLIAGE_PLACER_TYPE, ForagersInsight.MOD_ID);

    public static final DeferredHolder<FoliagePlacerType<?>, FoliagePlacerType<AppleTreeFoliagePlacer>> APPLE_FOLIAGE_PLACER =
            FOLIAGE_PLACER_TYPE.register("apple_tree_foliage_placer", () ->
                    new FoliagePlacerType<>(AppleTreeFoliagePlacer.CODEC));

    public static final DeferredHolder<FoliagePlacerType<?>, FoliagePlacerType<AcornTreeFoliagePlacer>> ACORN_FOLIAGE_PLACER =
            FOLIAGE_PLACER_TYPE.register("acorn_tree_foliage_placer", () ->
                    new FoliagePlacerType<>(AcornTreeFoliagePlacer.CODEC));

    public static final DeferredHolder<FoliagePlacerType<?>, FoliagePlacerType<SpruceTipTreeFoliagePlacer>> SPRUCE_TIP_FOLIAGE_PLACER =
            FOLIAGE_PLACER_TYPE.register("spruce_tip_tree_foliage_placer", () ->
                    new FoliagePlacerType<>(SpruceTipTreeFoliagePlacer.CODEC));

    public static final DeferredHolder<FoliagePlacerType<?>, FoliagePlacerType<LilacTreeFoliagePlacer>> LILAC_FOLIAGE_PLACER =
            FOLIAGE_PLACER_TYPE.register("lilac_tree_foliage_placer", () ->
                    new FoliagePlacerType<>(LilacTreeFoliagePlacer.CODEC));

    public static final DeferredHolder<FoliagePlacerType<?>, FoliagePlacerType<WoodlandsOakShrubFoliagePlacer>> WOODLANDS_OAK_SHRUB_FOLIAGE_PLACER =
            FOLIAGE_PLACER_TYPE.register("woodlands_oak_shrub_foliage_placer", () ->
                    new FoliagePlacerType<>(WoodlandsOakShrubFoliagePlacer.CODEC));
}