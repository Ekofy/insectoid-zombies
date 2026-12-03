package net.ekofy.insectoidzombies.event;


import net.ekofy.insectoidzombies.InsectoidZombies;
import net.ekofy.insectoidzombies.entity.ModEntities;
import net.ekofy.insectoidzombies.entity.custom.SprinterEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;


@EventBusSubscriber(modid = InsectoidZombies.MOD_ID)
public class ModEventBusEvents {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.SPRINTER.get(), SprinterEntity.createAttributes().build());
    }
}
