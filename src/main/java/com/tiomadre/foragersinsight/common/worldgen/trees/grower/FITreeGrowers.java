package com.tiomadre.foragersinsight.common.worldgen.trees.grower;

import com.tiomadre.foragersinsight.common.worldgen.FIConfiguredFeatures;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

import java.util.Optional;

public final class FITreeGrowers {
    public static final TreeGrower BOUNTIFUL_OAK = create("bountiful_oak", FIConfiguredFeatures.APPLE_TREE_KEY);
    public static final TreeGrower BOUNTIFUL_DARK_OAK = new TreeGrower("foragersinsight:bountiful_dark_oak",
            Optional.of(FIConfiguredFeatures.ACORN_TREE_KEY),
            Optional.of(FIConfiguredFeatures.YOUNG_ACORN_TREE_KEY), Optional.empty());
    public static final TreeGrower BOUNTIFUL_SPRUCE = create("bountiful_spruce", FIConfiguredFeatures.SPRUCE_TIP_TREE_KEY);
    public static final TreeGrower SAPPY_BIRCH = create("sappy_birch", FIConfiguredFeatures.SAPPY_BIRCH_TREE_KEY);

    private FITreeGrowers() {
    }

    private static TreeGrower create(String name, ResourceKey<ConfiguredFeature<?, ?>> feature) {
        return new TreeGrower("foragersinsight:" + name, Optional.empty(), Optional.of(feature), Optional.empty());
    }
}
