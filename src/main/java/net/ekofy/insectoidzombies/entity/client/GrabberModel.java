package net.ekofy.insectoidzombies.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.ekofy.insectoidzombies.InsectoidZombies;
import net.ekofy.insectoidzombies.entity.custom.GrabberEntity;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.joml.Vector3f;

public class GrabberModel<T extends GrabberEntity> extends HierarchicalModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(InsectoidZombies.MOD_ID, "grabber"), "main");
    private static final Vector3f vector = new Vector3f();
    private final ModelPart controller;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart right_arm;
    private final ModelPart right_forearm;
    private final ModelPart left_arm;
    private final ModelPart left_forearm;
    private final ModelPart right_tentacle_inner;
    private final ModelPart right_tentacle_middle;
    private final ModelPart right_tentacle_outer;
    private final ModelPart right_tentacle_claw_upper;
    private final ModelPart right_tentacle_claw_right;
    private final ModelPart right_tentacle_claw_left;
    private final ModelPart right_tentacle_claw_lower;
    private final ModelPart left_tentacle_inner;
    private final ModelPart left_tentacle_middle;
    private final ModelPart left_tentacle_outer;
    private final ModelPart left_tentacle_claw_upper;
    private final ModelPart left_tentacle_claw_right;
    private final ModelPart left_tentacle_claw_left;
    private final ModelPart left_tentacle_claw_lower;
    private final ModelPart front_tentacle_inner;
    private final ModelPart front_tentacle_outer;
    private final ModelPart front_tentacle_claw_upper;
    private final ModelPart front_tentacle_claw_right;
    private final ModelPart front_tentacle_claw_left;
    private final ModelPart front_tentacle_claw_lower;
    private final ModelPart right_leg;
    private final ModelPart right_calf;
    private final ModelPart left_leg;
    private final ModelPart left_calf;
    private final ModelPart root;

    public GrabberModel(ModelPart root) {
        this.root = root;
        this.controller = root.getChild("controller");
        this.body = this.controller.getChild("body");
        this.head = this.body.getChild("head");
        this.right_arm = this.body.getChild("right_arm");
        this.right_forearm = this.right_arm.getChild("right_forearm");
        this.left_arm = this.body.getChild("left_arm");
        this.left_forearm = this.left_arm.getChild("left_forearm");
        this.right_tentacle_inner = this.body.getChild("right_tentacle_inner");
        this.right_tentacle_middle = this.right_tentacle_inner.getChild("right_tentacle_middle");
        this.right_tentacle_outer = this.right_tentacle_middle.getChild("right_tentacle_outer");
        this.right_tentacle_claw_upper = this.right_tentacle_outer.getChild("right_tentacle_claw_upper");
        this.right_tentacle_claw_right = this.right_tentacle_outer.getChild("right_tentacle_claw_right");
        this.right_tentacle_claw_left = this.right_tentacle_outer.getChild("right_tentacle_claw_left");
        this.right_tentacle_claw_lower = this.right_tentacle_outer.getChild("right_tentacle_claw_lower");
        this.left_tentacle_inner = this.body.getChild("left_tentacle_inner");
        this.left_tentacle_middle = this.left_tentacle_inner.getChild("left_tentacle_middle");
        this.left_tentacle_outer = this.left_tentacle_middle.getChild("left_tentacle_outer");
        this.left_tentacle_claw_upper = this.left_tentacle_outer.getChild("left_tentacle_claw_upper");
        this.left_tentacle_claw_right = this.left_tentacle_outer.getChild("left_tentacle_claw_right");
        this.left_tentacle_claw_left = this.left_tentacle_outer.getChild("left_tentacle_claw_left");
        this.left_tentacle_claw_lower = this.left_tentacle_outer.getChild("left_tentacle_claw_lower");
        this.front_tentacle_inner = this.body.getChild("front_tentacle_inner");
        this.front_tentacle_outer = this.front_tentacle_inner.getChild("front_tentacle_outer");
        this.front_tentacle_claw_upper = this.front_tentacle_outer.getChild("front_tentacle_claw_upper");
        this.front_tentacle_claw_right = this.front_tentacle_outer.getChild("front_tentacle_claw_right");
        this.front_tentacle_claw_left = this.front_tentacle_outer.getChild("front_tentacle_claw_left");
        this.front_tentacle_claw_lower = this.front_tentacle_outer.getChild("front_tentacle_claw_lower");
        this.right_leg = this.controller.getChild("right_leg");
        this.right_calf = this.right_leg.getChild("right_calf");
        this.left_leg = this.controller.getChild("left_leg");
        this.left_calf = this.left_leg.getChild("left_calf");
    }



    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition controller = partdefinition.addOrReplaceChild("controller", CubeListBuilder.create(), PartPose.offset(0.0F, 8.0F, -0.5F));

        PartDefinition body = controller.addOrReplaceChild("body", CubeListBuilder.create().texOffs(40, 23).addBox(-5.0F, -16.0F, -2.5F, 10.0F, 16.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(46, 20).addBox(-3.0F, -14.0F, 2.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.5F))
                .texOffs(46, 20).mirror().addBox(2.0F, -8.0F, 2.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.5F)).mirror(false)
                .texOffs(46, 20).mirror().addBox(1.0F, -8.0F, -3.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.5F)).mirror(false), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 23).addBox(-5.0F, -10.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(60, 14).addBox(-4.0F, -8.0F, -6.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(60, 18).addBox(1.0F, -8.0F, -6.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -16.0F, -0.5F));

        PartDefinition right_arm = body.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(62, 44).addBox(-4.5F, -1.5F, -2.5F, 5.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.5F, -14.5F, 0.0F));

        PartDefinition right_forearm = right_arm.addOrReplaceChild("right_forearm", CubeListBuilder.create().texOffs(46, 0).addBox(-2.5F, 0.0F, 0.0F, 5.0F, 9.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 5.5F, -2.5F));

        PartDefinition left_arm = body.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(70, 12).addBox(-0.5F, -1.5F, -2.5F, 5.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(5.5F, -14.5F, 0.0F));

        PartDefinition left_forearm = left_arm.addOrReplaceChild("left_forearm", CubeListBuilder.create().texOffs(54, 58).addBox(-2.5F, 0.0F, 0.0F, 5.0F, 9.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, 5.5F, -2.5F));

        PartDefinition right_tentacle_inner = body.addOrReplaceChild("right_tentacle_inner", CubeListBuilder.create().texOffs(0, 43).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 15.0F, new CubeDeformation(0.1F))
                .texOffs(32, 72).addBox(-1.0F, -1.0F, 14.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)), PartPose.offset(-2.0F, -13.0F, 2.5F));

        PartDefinition right_tentacle_middle = right_tentacle_inner.addOrReplaceChild("right_tentacle_middle", CubeListBuilder.create().texOffs(34, 44).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 12.0F, new CubeDeformation(0.05F))
                .texOffs(40, 72).addBox(-1.0F, -1.0F, 11.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, 0.0F, 15.0F));

        PartDefinition right_tentacle_outer = right_tentacle_middle.addOrReplaceChild("right_tentacle_outer", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 21.0F, new CubeDeformation(0.0F))
                .texOffs(48, 72).addBox(-1.0F, -1.0F, 20.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, 0.0F, 12.0F));

        PartDefinition right_tentacle_claw_upper = right_tentacle_outer.addOrReplaceChild("right_tentacle_claw_upper", CubeListBuilder.create().texOffs(20, 60).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offset(0.0F, -1.0F, 22.0F));

        PartDefinition right_tentacle_claw_right = right_tentacle_outer.addOrReplaceChild("right_tentacle_claw_right", CubeListBuilder.create().texOffs(20, 66).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offset(-1.0F, 0.0F, 22.0F));

        PartDefinition right_tentacle_claw_left = right_tentacle_outer.addOrReplaceChild("right_tentacle_claw_left", CubeListBuilder.create().texOffs(70, 36).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offset(1.0F, 0.0F, 22.0F));

        PartDefinition right_tentacle_claw_lower = right_tentacle_outer.addOrReplaceChild("right_tentacle_claw_lower", CubeListBuilder.create().texOffs(46, 14).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offset(0.0F, 1.0F, 22.0F));

        PartDefinition left_tentacle_inner = body.addOrReplaceChild("left_tentacle_inner", CubeListBuilder.create().texOffs(0, 43).mirror().addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 15.0F, new CubeDeformation(0.1F)).mirror(false)
                .texOffs(32, 72).mirror().addBox(-1.0F, -1.0F, 14.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)).mirror(false), PartPose.offset(3.0F, -7.0F, 2.5F));

        PartDefinition left_tentacle_middle = left_tentacle_inner.addOrReplaceChild("left_tentacle_middle", CubeListBuilder.create().texOffs(34, 44).mirror().addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 12.0F, new CubeDeformation(0.05F)).mirror(false)
                .texOffs(40, 72).mirror().addBox(-1.0F, -1.0F, 11.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)).mirror(false), PartPose.offset(0.0F, 0.0F, 15.0F));

        PartDefinition left_tentacle_outer = left_tentacle_middle.addOrReplaceChild("left_tentacle_outer", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 21.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(48, 72).mirror().addBox(-1.0F, -1.0F, 20.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)).mirror(false), PartPose.offset(0.0F, 0.0F, 12.0F));

        PartDefinition left_tentacle_claw_upper = left_tentacle_outer.addOrReplaceChild("left_tentacle_claw_upper", CubeListBuilder.create().texOffs(20, 60).mirror().addBox(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offset(0.0F, -1.0F, 22.0F));

        PartDefinition left_tentacle_claw_right = left_tentacle_outer.addOrReplaceChild("left_tentacle_claw_right", CubeListBuilder.create().texOffs(20, 66).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offset(1.0F, 0.0F, 22.0F));

        PartDefinition left_tentacle_claw_left = left_tentacle_outer.addOrReplaceChild("left_tentacle_claw_left", CubeListBuilder.create().texOffs(70, 36).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offset(-1.0F, 0.0F, 22.0F));

        PartDefinition left_tentacle_claw_lower = left_tentacle_outer.addOrReplaceChild("left_tentacle_claw_lower", CubeListBuilder.create().texOffs(46, 14).mirror().addBox(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offset(0.0F, 1.0F, 22.0F));

        PartDefinition front_tentacle_inner = body.addOrReplaceChild("front_tentacle_inner", CubeListBuilder.create().texOffs(0, 43).mirror().addBox(-1.0F, -1.0F, -15.0F, 2.0F, 2.0F, 15.0F, new CubeDeformation(0.1F)).mirror(false)
                .texOffs(32, 72).mirror().addBox(-1.0F, -1.0F, -16.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)).mirror(false), PartPose.offset(2.0F, -7.0F, -2.5F));

        PartDefinition front_tentacle_outer = front_tentacle_inner.addOrReplaceChild("front_tentacle_outer", CubeListBuilder.create().texOffs(34, 44).mirror().addBox(-1.0F, -1.0F, -12.0F, 2.0F, 2.0F, 12.0F, new CubeDeformation(0.05F)).mirror(false)
                .texOffs(48, 72).mirror().addBox(-1.0F, -1.0F, -14.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)).mirror(false), PartPose.offset(0.0F, 0.0F, -15.0F));

        PartDefinition front_tentacle_claw_upper = front_tentacle_outer.addOrReplaceChild("front_tentacle_claw_upper", CubeListBuilder.create().texOffs(20, 60).mirror().addBox(-1.0F, -0.5F, -4.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offset(0.0F, -1.0F, -14.0F));

        PartDefinition front_tentacle_claw_right = front_tentacle_outer.addOrReplaceChild("front_tentacle_claw_right", CubeListBuilder.create().texOffs(20, 66).mirror().addBox(-0.5F, -1.0F, -4.0F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offset(1.0F, 0.0F, -14.0F));

        PartDefinition front_tentacle_claw_left = front_tentacle_outer.addOrReplaceChild("front_tentacle_claw_left", CubeListBuilder.create().texOffs(70, 36).mirror().addBox(-0.5F, -1.0F, -4.0F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offset(-1.0F, 0.0F, -14.0F));

        PartDefinition front_tentacle_claw_lower = front_tentacle_outer.addOrReplaceChild("front_tentacle_claw_lower", CubeListBuilder.create().texOffs(46, 14).mirror().addBox(-1.0F, -0.5F, -4.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offset(0.0F, 1.0F, -14.0F));

        PartDefinition right_leg = controller.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(66, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.5F, 0.0F, 0.0F));

        PartDefinition right_calf = right_leg.addOrReplaceChild("right_calf", CubeListBuilder.create().texOffs(34, 58).addBox(-2.5F, 0.0F, -5.0F, 5.0F, 9.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 7.0F, 2.5F));

        PartDefinition left_leg = controller.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(70, 24).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, 0.0F, 0.0F));

        PartDefinition left_calf = left_leg.addOrReplaceChild("left_calf", CubeListBuilder.create().texOffs(0, 60).addBox(-2.5F, 0.0F, -5.0F, 5.0F, 9.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 7.0F, 2.5F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(GrabberEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.applyHeadRotation(netHeadYaw,headPitch);

        //this.animate(entity.idleAnimationState, GrabberAnimations.ANIM_GRABBER_IDLE, ageInTicks, 1f);
        //this.animate(entity.walkAnimationState, GrabberAnimations.ANIM_GRABBER_WALK, ageInTicks, 1f);

        if(entity.idleAnimationState.isStarted()) {
            KeyframeAnimations.animate(this, GrabberAnimations.ANIM_GRABBER_IDLE, entity.idleAnimationState.getAccumulatedTime(), entity.idleAnimWeight, vector);
            entity.idleAnimationState.updateTime(ageInTicks, 1f);
        }
        if(entity.walkAnimationState.isStarted()) {
            KeyframeAnimations.animate(this, GrabberAnimations.ANIM_GRABBER_WALK, entity.walkAnimationState.getAccumulatedTime(), entity.walkAnimWeight, vector);
            entity.walkAnimationState.updateTime(ageInTicks, 1f);
        }
    }

    private void applyHeadRotation(float headYaw, float headPitch) {
        headYaw = Mth.clamp(headYaw, -30f, 30f);
        headPitch = Mth.clamp(headPitch, -25f, 25f);

        this.head.yRot = headYaw * ((float)Math.PI / 180f);
        this.head.xRot = headPitch * ((float)Math.PI / 180f);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        controller.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
    @Override
    public ModelPart root() {
        return this.root;
    }
}
