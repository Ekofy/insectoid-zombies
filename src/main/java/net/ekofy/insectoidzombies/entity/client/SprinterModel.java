package net.ekofy.insectoidzombies.entity.client;

import net.ekofy.insectoidzombies.InsectoidZombies;
import net.ekofy.insectoidzombies.entity.custom.SprinterEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class SprinterModel extends DefaultedEntityGeoModel<SprinterEntity> {
    public SprinterModel() {
        super(ResourceLocation.fromNamespaceAndPath(InsectoidZombies.MOD_ID, "sprinter"));
    }

}
