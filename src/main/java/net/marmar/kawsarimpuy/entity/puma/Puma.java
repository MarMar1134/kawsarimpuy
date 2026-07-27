package net.marmar.kawsarimpuy.entity.puma;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.marmar.kawsarimpuy.entity.KawEntityTypes;
import net.marmar.kawsarimpuy.util.KawSounds;
import net.minecraft.Util;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.Nullable;

import java.util.function.Predicate;

public class Puma extends Animal implements VariantHolder<PumaVariant> {
    private static final EntityDataAccessor<Integer> PUMA_VARIANT = SynchedEntityData.defineId(Puma.class, EntityDataSerializers.INT);
    public static final Predicate<LivingEntity> PREY_SELECTOR = (entity) -> {
        EntityType<?> entityType = entity.getType();
        //TODO: Add Guanacos
        return entityType == EntityType.LLAMA || entityType == EntityType.FOX;
    };

    public final AnimationState walkingAnimationState = new AnimationState();

    public Puma(EntityType<? extends Animal> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public static AttributeSupplier.Builder createPumaAttributes(){
        return Animal.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 22d)
                .add(Attributes.ARMOR, 4d)
                .add(Attributes.MOVEMENT_SPEED, 0.24d)
                .add(Attributes.ATTACK_DAMAGE, 6d);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(PUMA_VARIANT, 0);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag pCompound) {
        super.addAdditionalSaveData(pCompound);
        pCompound.putInt("variant", this.getVariant().getId());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag pCompound) {
        super.readAdditionalSaveData(pCompound);
        this.setVariant(PumaVariant.byId(pCompound.getInt("variant")));
    }

    @Override
    protected void registerGoals() {
        //Goals
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PumaAttackGoal(this));
        this.goalSelector.addGoal(2, new PumaPanicGoal());
        this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.25D));
        this.goalSelector.addGoal(5, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(9, new RandomLookAroundGoal(this));

        //Targets
        this.targetSelector.addGoal(3, (new HurtByTargetGoal(this)).setAlertOthers());
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, Player.class, true, false));
        this.targetSelector.addGoal(5, new PumaHuntPreyGoal<>(this, Animal.class, false, PREY_SELECTOR));
        this.targetSelector.addGoal(7, new NearestAttackableTargetGoal<>(this, AbstractSkeleton.class, false));
    }

    private boolean isMoving() {
        return this.getDeltaMovement().horizontalDistance() > 0.01f;
    }

    private void setUpAnimations(){
        if(this.isAlive()) {
            walkingAnimationState.animateWhen(this.isMoving(), this.tickCount);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()){
            setUpAnimations();
        }
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel pLevel, AgeableMob pOtherParent) {
        return KawEntityTypes.PUMA.get().create(pLevel);
    }

    public ResourceLocation getTextureLocation(){
        return this.getVariant().getTexture();
    }

    @Override
    public void setVariant(PumaVariant pVariant) {
        this.entityData.set(PUMA_VARIANT, pVariant.getId());
    }

    @Override
    public PumaVariant getVariant() {
        return PumaVariant.byId(this.entityData.get(PUMA_VARIANT));
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return KawSounds.PUMA_AMBIENT.get();
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource pDamageSource) {
        return KawSounds.PUMA_HURT.get();
    }

    @Override
    protected @Nullable SoundEvent getDeathSound() {
        return KawSounds.PUMA_DEATH.get();
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor pLevel, DifficultyInstance pDifficulty, MobSpawnType pReason, @Nullable SpawnGroupData pSpawnData, @Nullable CompoundTag pDataTag) {
        RandomSource randomsource = pLevel.getRandom();
        PumaVariant variant;

        if (pSpawnData instanceof PumaGroupData) {
            variant = ((PumaGroupData)pSpawnData).variant;
        } else {
            variant = Util.getRandom(PumaVariant.values(), randomsource);
            pSpawnData = new PumaGroupData(variant);
        }

        this.setVariant(variant);
        return super.finalizeSpawn(pLevel, pDifficulty, pReason, pSpawnData, pDataTag);
    }

    //Spawn group data
    public static class PumaGroupData extends AgeableMob.AgeableMobGroupData {
        private final PumaVariant variant;

        public PumaGroupData(PumaVariant pVariant) {
            super(true);
            this.variant = pVariant;
        }
    }

    //Goals and targets
    private class PumaPanicGoal extends PanicGoal {
        public PumaPanicGoal() {
            super(Puma.this, 2d);
        }

        @Override
        protected boolean shouldPanic() {
            return this.mob.getLastHurtByMob() != null && (this.mob.isBaby() || this.mob.isOnFire());
        }
    }

    private static class PumaAttackGoal extends MeleeAttackGoal {
        public PumaAttackGoal(PathfinderMob pMob) {
            super(pMob, 1.3d, true);
        }
    }

    private static class PumaHuntPreyGoal<T extends LivingEntity> extends NearestAttackableTargetGoal<T> {
        public PumaHuntPreyGoal(Mob pMob, Class<T> pTargetType, boolean pMustSee, Predicate<LivingEntity> pTargetPredicate) {
            super(pMob, pTargetType, pMustSee, pTargetPredicate);
        }

        @Override
        public boolean canUse() {
            return super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return this.target != null ? this.targetConditions.test(this.mob, this.target) : super.canContinueToUse();
        }
    }
}
