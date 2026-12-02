package net.ekofy.insectoidzombies.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.ekofy.insectoidzombies.InsectoidZombies;
import net.ekofy.insectoidzombies.entity.custom.GrabberEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class GrabberRenderer extends MobRenderer<GrabberEntity, GrabberModel<GrabberEntity>> {
    public GrabberRenderer(EntityRendererProvider.Context context) {
        super(context, new GrabberModel<>(context.bakeLayer(GrabberModel.LAYER_LOCATION)), 1f);
    }

    @Override
    public ResourceLocation getTextureLocation(GrabberEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(InsectoidZombies.MOD_ID, "textures/entity/grabber/grabber.png");
    }

    @Override
    public void render(GrabberEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {

        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }
}
