package net.ekofy.insectoidzombies.entity.client;

import net.ekofy.insectoidzombies.entity.custom.SprinterEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class SprinterRenderer extends GeoEntityRenderer<SprinterEntity> {
    public SprinterRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new SprinterModel());
    }
}
