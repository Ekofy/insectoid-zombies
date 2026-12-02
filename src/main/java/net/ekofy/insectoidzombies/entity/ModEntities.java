package net.ekofy.insectoidzombies.entity;

import net.ekofy.insectoidzombies.InsectoidZombies;
import net.ekofy.insectoidzombies.entity.custom.GrabberEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, InsectoidZombies.MOD_ID);


    public static final Supplier<EntityType<GrabberEntity>> GRABBER =
            ENTITY_TYPES.register("grabber", () -> EntityType.Builder.of(GrabberEntity::new, MobCategory.MONSTER)
                    .sized(1.5f,2f).build("grabber"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
