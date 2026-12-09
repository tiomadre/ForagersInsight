package com.tiomadre.foragersinsight.core.registry;

import net.minecraft.core.registries.Registries;

import com.tiomadre.foragersinsight.common.block.entity.DiffuserBlockEntity;
import com.tiomadre.foragersinsight.common.block.entity.SapTrapBlockEntity;
import com.tiomadre.foragersinsight.common.block.entity.TapperBlockEntity;
import com.tiomadre.foragersinsight.common.block.entity.suspiciouslitter.SuspiciousLitterBlockEntity;
import com.tiomadre.foragersinsight.core.ForagersInsight;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class FIBlockEntityTypes {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, ForagersInsight.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DiffuserBlockEntity>> DIFFUSER =
            BLOCK_ENTITY_TYPES.register("diffuser",
                    () -> BlockEntityType.Builder.of(DiffuserBlockEntity::new, FIBlocks.DIFFUSER.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SuspiciousLitterBlockEntity>> SUSPICIOUS_LEAF_LITTER =
            BLOCK_ENTITY_TYPES.register("suspicious_leaf_litter",
                    () -> BlockEntityType.Builder.of(SuspiciousLitterBlockEntity::new, FIBlocks.SUSPICIOUS_LEAF_LITTER.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<TapperBlockEntity>> TAPPER =
            BLOCK_ENTITY_TYPES.register("tapper",
                    () -> BlockEntityType.Builder.of(TapperBlockEntity::new, FIBlocks.TAPPER.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SapTrapBlockEntity>> SAP_TRAP =
            BLOCK_ENTITY_TYPES.register("sap_trap",
                    () -> BlockEntityType.Builder.of(SapTrapBlockEntity::new, FIBlocks.SAP_TRAP.get()).build(null));

    public static void register(IEventBus bus) {
        BLOCK_ENTITY_TYPES.register(bus);
    }

}