package com.tiomadre.foragersinsight.data.server.tags;

import com.tiomadre.foragersinsight.core.ForagersInsight;
import com.tiomadre.foragersinsight.core.registry.FIEnchantments;
import com.tiomadre.foragersinsight.data.server.FIWorldgen;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.tags.EnchantmentTagsProvider;
import net.minecraft.tags.EnchantmentTags;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public final class FIEnchantmentTags extends EnchantmentTagsProvider {
    public FIEnchantmentTags(GatherDataEvent event, FIWorldgen registries) {
        super(event.getGenerator().getPackOutput(), registries.getRegistryProvider(),
                ForagersInsight.MOD_ID, event.getExistingFileHelper());
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(EnchantmentTags.NON_TREASURE).add(FIEnchantments.FARMHAND, FIEnchantments.LUCK_OF_THE_TREES);
    }
}
