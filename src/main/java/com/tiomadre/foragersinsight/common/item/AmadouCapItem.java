package com.tiomadre.foragersinsight.common.item;

import com.tiomadre.foragersinsight.core.registry.FIItems;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import net.minecraft.world.entity.ai.attributes.Attributes;
import java.util.List;


public class AmadouCapItem extends Item implements Equipable {
    private static final net.minecraft.world.item.component.ItemAttributeModifiers HEAD_MODIFIERS =
            net.minecraft.world.item.component.ItemAttributeModifiers.builder()
                    .add(Attributes.ARMOR, new AttributeModifier(
                            com.tiomadre.foragersinsight.core.ForagersInsight.rl("amadou_cap_armor"),
                            1.0D, AttributeModifier.Operation.ADD_VALUE),
                            net.minecraft.world.entity.EquipmentSlotGroup.HEAD)
                    .build();
    public AmadouCapItem(Properties properties) {
        super(properties.attributes(HEAD_MODIFIERS));
    }

    @Override
    public EquipmentSlot getEquipmentSlot() {
        return EquipmentSlot.HEAD;
    }

    @Override
    public EquipmentSlot getEquipmentSlot(ItemStack stack) {
        return EquipmentSlot.HEAD;
    }

    @Override
    public boolean isValidRepairItem(@NotNull ItemStack itemToRepair, @NotNull ItemStack repairItem) {
        return repairItem.is(FIItems.AMADOU.get());
    }
    public static int applyLuckOfTheTrees(Player player, int enchantmentLevel) {
        if (player.getItemBySlot(EquipmentSlot.HEAD).is(FIItems.AMADOU_CAP.get())) {
            return Math.max(enchantmentLevel, 1);
        }
        return enchantmentLevel;
    }

    public static int getColor(ItemStack stack) {
        int color = net.minecraft.world.item.component.DyedItemColor.getOrDefault(stack, 0xFFFFFF);
        return lesscolor(color);
    }

    private static int lesscolor(int color) {
        int red = color >> 16 & 255;
        int green = color >> 8 & 255;
        int blue = color & 255;
        int gray = (int) (red * 0.3F + green * 0.59F + blue * 0.11F);

        red = desaturateChannel(red, gray);
        green = desaturateChannel(green, gray);
        blue = desaturateChannel(blue, gray);

        return red << 16 | green << 8 | blue;
    }

    private static int desaturateChannel(int channel, int gray) {
        return (int) (channel * 0.67F + gray * 0.33F);
    }


    @Override
    public void appendHoverText(@NotNull ItemStack stack, TooltipContext context, @NotNull List<Component> tooltip,
                                @NotNull TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        tooltip.add(Component.translatable("enchantment.foragersinsight.luck_of_the_trees")
                .withStyle(ChatFormatting.BLUE));

    }

}