package com.tiomadre.foragersinsight.core.other;

import com.tiomadre.foragersinsight.core.registry.FIBlocks;
import com.tiomadre.foragersinsight.core.registry.FIItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.color.item.ItemColors;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.ArrayList;
import java.util.List;

public class FIClientCompat {
    public static void registerCompat() {
        registerItemColors();
        registerBlockColors();
    }

    private static void registerItemColors() {
        ItemColors itemColors = Minecraft.getInstance().getItemColors();
        itemColors.register(
                (stack, tintIndex) -> tintIndex == 0
                        ? 0xFF000000 | com.tiomadre.foragersinsight.common.item.AmadouCapItem.getColor(stack)
                        : 0xFFFFFFFF,
                FIItems.AMADOU_CAP.get()
        );
    }
    private static void registerBlockColors() {
        BlockColors blockColors = Minecraft.getInstance().getBlockColors();
        ItemColors itemColors = Minecraft.getInstance().getItemColors();


        List<DeferredHolder<Block, Block>> genericFoliage = new ArrayList<>();
        genericFoliage.add(FIBlocks.BOUNTIFUL_OAK_LEAVES);
        genericFoliage.add(FIBlocks.BOUNTIFUL_DARK_OAK_LEAVES);
        genericFoliage.add(FIBlocks.WOODLAND_FERN);

        List<DeferredHolder<Block, Block>> lilacLeaves = new ArrayList<>();
        lilacLeaves.add(FIBlocks.LILAC_LEAVES);
        lilacLeaves.add(FIBlocks.BLOSSOMING_LILAC_LEAVES);

        List<DeferredHolder<Block, Block>> spruceLeaves = new ArrayList<>();
        spruceLeaves.add(FIBlocks.BOUNTIFUL_SPRUCE_LEAVES);

                blockColors.register((state, world, pos, tintIndex) -> 0xFFFFFF, spruceLeaves.stream().map(DeferredHolder::get).toArray(Block[]::new));
        itemColors.register((stack, tintIndex) -> 0xFFFFFF, spruceLeaves.stream().map(DeferredHolder::get).toArray(Block[]::new));

        blockColors.register((state, world, pos, tintIndex) -> 0xFFFFFF, lilacLeaves.stream().map(DeferredHolder::get).toArray(Block[]::new));
        itemColors.register((stack, tintIndex) -> 0xFFFFFF, lilacLeaves.stream().map(DeferredHolder::get).toArray(Block[]::new));

        blockColors.register((state, world, pos, tintIndex) ->
                        (world != null && pos != null)
                                ? BiomeColors.getAverageFoliageColor(world, pos)
                                : FoliageColor.get(0.5D, 1.0D),
                genericFoliage.stream().map(DeferredHolder::get).toArray(Block[]::new)
        );
        itemColors.register((stack, tintIndex) -> FoliageColor.get(0.5D, 1.0D),
                genericFoliage.stream().map(DeferredHolder::get).toArray(Block[]::new)
        );


    }
}