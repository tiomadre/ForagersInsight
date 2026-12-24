package com.tiomadre.foragersinsight.common.item;

import com.tiomadre.foragersinsight.common.gui.HandbasketMenu;
import com.tiomadre.foragersinsight.data.server.tags.FITags;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ComponentItemHandler;
import org.jetbrains.annotations.NotNull;

public class HandbasketItem extends Item {
    public HandbasketItem(Properties properties) {
        super(properties);
    }

    public static IItemHandler inventory(ItemStack stack) {
        return new ComponentItemHandler(stack, DataComponents.CONTAINER, 10) {
            @Override
            public boolean isItemValid(int slot, ItemStack input) {
                return input.isEmpty() || (!(input.getItem() instanceof HandbasketItem)
                        && input.is(FITags.ItemTag.HANDBASKET_ALLOWED));
            }
        };
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level world, Player player, @NotNull InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (!world.isClientSide() && player instanceof ServerPlayer server) {
            int slotIndex = hand == InteractionHand.MAIN_HAND
                    ? player.getInventory().selected
                    : Inventory.SLOT_OFFHAND;

            server.openMenu(
                    new SimpleMenuProvider(
                            (id, inv, p) -> new HandbasketMenu(id, inv, held, slotIndex),
                            Component.translatable("container.foragersinsight.handbasket")
                    ),
                    buf -> {
                        ItemStack.OPTIONAL_STREAM_CODEC.encode(buf, held);
                        buf.writeVarInt(slotIndex);
                    }
            );
        }
        return InteractionResultHolder.sidedSuccess(held, world.isClientSide());
    }
}
