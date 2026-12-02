package net.ekofy.insectoidzombies.event;


import net.ekofy.insectoidzombies.InsectoidZombies;
import net.ekofy.insectoidzombies.entity.ModEntities;
import net.ekofy.insectoidzombies.entity.client.GrabberModel;
import net.ekofy.insectoidzombies.entity.custom.GrabberEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;


@EventBusSubscriber(modid = InsectoidZombies.MOD_ID)
public class ModEventBusEvents {
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(GrabberModel.LAYER_LOCATION, GrabberModel::createBodyLayer);
    }
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.GRABBER.get(), GrabberEntity.createAttributes().build());
    }
}
