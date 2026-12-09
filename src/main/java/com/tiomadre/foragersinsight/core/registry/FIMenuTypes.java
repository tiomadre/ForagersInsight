package com.tiomadre.foragersinsight.core.registry;

import net.minecraft.core.registries.Registries;

import com.tiomadre.foragersinsight.common.gui.DiffuserMenu;
import com.tiomadre.foragersinsight.common.gui.HandbasketMenu;
import com.tiomadre.foragersinsight.core.ForagersInsight;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class FIMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, ForagersInsight.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<HandbasketMenu>> HANDBASKET_MENU =
            MENUS.register("handbasket",
                    () -> IMenuTypeExtension.create(HandbasketMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<DiffuserMenu>> DIFFUSER_MENU =
            MENUS.register("diffuser",
                    () -> IMenuTypeExtension.create(DiffuserMenu::new));
}
