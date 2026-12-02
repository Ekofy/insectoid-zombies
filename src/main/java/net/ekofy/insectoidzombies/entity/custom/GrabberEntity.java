package net.ekofy.insectoidzombies.entity.custom;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;

public class GrabberEntity extends Monster {

    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;

    public final AnimationState walkAnimationState = new AnimationState();
    public float walkAnimWeight = 0f;
    public float idleAnimWeight = 1f;
    private static final EntityDataAccessor<Boolean> isDoneNavigating = SynchedEntityData.defineId(GrabberEntity.class, EntityDataSerializers.BOOLEAN);


    public GrabberEntity(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0,new FloatGoal(this));
        this.goalSelector.addGoal(1, new WaterAvoidingRandomStrollGoal(this,1.0));
        this.goalSelector.addGoal(2,new RandomLookAroundGoal(this));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder){
        super.defineSynchedData(builder);
        builder.define(isDoneNavigating, false);
    }

    @SubscribeEvent
    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.MOVEMENT_SPEED, 0.35D)
                .add(Attributes.ATTACK_DAMAGE, 3.0D);
    }

    private void setupAnimationStates() {
        if(this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 100;
            this.idleAnimationState.start(this.tickCount);
        } else {
            --this.idleAnimationTimeout;
        }

        if(this.entityData.get(isDoneNavigating)) {
            this.walkAnimationState.startIfStopped(this.tickCount);
        } else if(this.idleAnimWeight == 1f){
            this.walkAnimationState.stop();
        }
    }

    @Override
    public void tick() {
        super.tick();
        if(this.walkAnimation.isMoving()) {
            this.walkAnimWeight = Math.clamp(this.walkAnimWeight + 0.2f, 0, 1f);
        } else {
            this.walkAnimWeight = Math.clamp(this.walkAnimWeight - 0.2f, 0, 1f);
        }
        this.idleAnimWeight = 1f - this.walkAnimWeight;
        if(this.level().isClientSide()) {
            this.setupAnimationStates();
        } else{
            this.entityData.set(isDoneNavigating, !this.getNavigation().isDone());
        }
    }
}
