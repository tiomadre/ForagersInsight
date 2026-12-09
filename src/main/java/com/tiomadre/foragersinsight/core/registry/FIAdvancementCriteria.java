package com.tiomadre.foragersinsight.core.registry;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.Optional;

import com.tiomadre.foragersinsight.core.ForagersInsight;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.server.level.ServerPlayer;


public final class FIAdvancementCriteria {
    public static final DeferredRegister<CriterionTrigger<?>> TRIGGERS =
            DeferredRegister.create(Registries.TRIGGER_TYPE, ForagersInsight.MOD_ID);

    public static final SimpleTrigger FIND_BLEWIT_MUSHROOM = register("find_blewit_mushroom");
    public static final SimpleTrigger BRUSH_SUSPICIOUS_LITTER = register("brush_suspicious_litter");
    public static final SimpleTrigger SCENTSATIONAL = register("scentsational");
    public static final SimpleTrigger STINKY_SITUATION = register("stinky_situation");
    public static final SimpleTrigger TAP_THAT = register("tap_that");
    public static final SimpleTrigger BIRCH_PLEASE = register("birch_please");
    public static final SimpleTrigger WILL_IT_CRUSH = register("will_it_crush");
    public static final SimpleTrigger SHEAR_BOUNTIFUL_TREE = register("shear_bountiful_tree");
    public static final SimpleTrigger PETAL_TO_THE_METAL = register("petal_to_the_metal");
    public static final SimpleTrigger CRACK_IT = register("crack_it");
    public static final SimpleTrigger UH_FIX_IT = register("uh_fix_it");


    private FIAdvancementCriteria() {
    }

    private static SimpleTrigger register(String name) {
        SimpleTrigger trigger = new SimpleTrigger();
        TRIGGERS.register(name, () -> trigger);
        return trigger;
    }

    public static class SimpleTrigger extends SimpleCriterionTrigger<SimpleTrigger.TriggerInstance> {
        @Override
        public Codec<TriggerInstance> codec() {
            return TriggerInstance.CODEC;
        }

        public void trigger(ServerPlayer player) {
            this.trigger(player, instance -> true);
        }

        public record TriggerInstance(Optional<ContextAwarePredicate> player) implements SimpleInstance {
            private static final Codec<TriggerInstance> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                    ContextAwarePredicate.CODEC.optionalFieldOf("player").forGetter(TriggerInstance::player)
            ).apply(instance, TriggerInstance::new));
        }
    }
}