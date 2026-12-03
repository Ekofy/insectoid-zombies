package net.ekofy.insectoidzombies.entity;

import net.ekofy.insectoidzombies.InsectoidZombies;
import net.ekofy.insectoidzombies.entity.custom.SprinterEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, InsectoidZombies.MOD_ID);


    public static final Supplier<EntityType<SprinterEntity>> SPRINTER =
            ENTITY_TYPES.register("sprinter", () -> EntityType.Builder.of(SprinterEntity::new, MobCategory.MONSTER)
                    .sized(1.5f,2f).build("sprinter"));


    //public static final Supplier<EntityType<SprinterEntity>> SPRINTER =

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
