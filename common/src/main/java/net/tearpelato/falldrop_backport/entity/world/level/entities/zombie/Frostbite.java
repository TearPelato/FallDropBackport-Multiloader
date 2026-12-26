package net.tearpelato.falldrop_backport.entity.world.level.entities.zombie;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.turtle.Turtle;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.monster.zombie.ZombifiedPiglin;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;
import net.tearpelato.falldrop_backport.init.ModItems;
import net.tearpelato.falldrop_backport.init.ModMobEffects;
import net.tearpelato.falldrop_backport.init.ModSounds;
import net.tearpelato.falldrop_backport.init.ModTags;
import net.tearpelato.falldrop_backport.item.projectile.IceBall;

public class Frostbite extends RangedZombie {
    public Frostbite(final EntityType<? extends Frostbite> type, final Level level) {
        super(type, level);
        this.setPathfindingMalus(PathType.POWDER_SNOW, 0.0F);
        this.setPathfindingMalus(PathType.ON_TOP_OF_POWDER_SNOW, 0.0F);
    }

    protected void addBehaviourGoals() {
        this.goalSelector.addGoal(1, new RangedZombie.RangedZombieRangedAttackGoal(this, 1.0F, this.getRangedAttackIntervalMin(), this.getRangedAttackIntervalMax(), 16.0F, false, false));
        this.goalSelector.addGoal(2, new RangedZombie.RangedZombieMeleeAttackGoal(this,1.0F, false, 30, false));
        this.goalSelector.addGoal(3, new RandomStrollGoal(this,1.0F));
        this.targetSelector.addGoal(1, (new HurtByTargetGoal(this)).setAlertOthers(ZombifiedPiglin.class));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true, false));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, AbstractVillager.class, false));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
        this.targetSelector.addGoal(5, new NearestAttackableTargetGoal<>(this, Turtle.class, 10, true, false, Turtle.BABY_ON_LAND_SELECTOR));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Zombie.createAttributes().add(Attributes.MAX_HEALTH,24.0F).add(Attributes.MOVEMENT_SPEED,0.21F);
    }

    protected SoundEvent getAmbientSound() {
        return ModSounds.FROSTBITE_AMBIENT.get();
    }

    protected SoundEvent getHurtSound(final DamageSource source) {
        return ModSounds.FROSTBITE_HURT.get();
    }

    protected SoundEvent getDeathSound() {
        return ModSounds.FROSTBITE_DEATH.get();
    }

    protected SoundEvent getStepSound() {
        return ModSounds.FROSTBITE_STEP.get();
    }

    protected void populateDefaultEquipmentSlots(final RandomSource random, final DifficultyInstance difficulty) {
        if (random.nextFloat() > 0.75F) {
            this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ModItems.ICE_BALL.get()));
        }

    }

    public Item getRangedWeaponType() {
        return ModItems.ICE_BALL.get();
    }

    protected Projectile getProjectile(final Level level, final LivingEntity owner, final ItemStack item) {
        return new IceBall(level, owner, item);
    }

    protected SoundEvent getRangedAttackSound() {
        return ModSounds.ICE_BALL_THROW.get();
    }

    public TagKey<Item> getPreferredWeaponType() {
        return ModTags.Items.FROSTBITE_PREFERRED_WEAPONS;
    }

    public boolean doHurtTarget(final ServerLevel level, final Entity target) {
        boolean result = super.doHurtTarget(level,target);
        if (result && target instanceof LivingEntity livingEntity) {
            livingEntity.addEffect(new MobEffectInstance(ModMobEffects.FREEZING.holder(), 60), this);
        }

        return result;
    }

    private int getRangedAttackIntervalMin() {
        return (int) (20.0F * switch (this.level().getDifficulty()) {
            case PEACEFUL, NORMAL -> 1.0F;
            case EASY -> 3.0F;
            case HARD -> 0.75F;
        });
    }

    private int getRangedAttackIntervalMax() {
        return (int) (20.0F * switch (this.level().getDifficulty()) {
            case PEACEFUL, NORMAL -> 2.0F;
            case EASY -> 3.0F;
            case HARD -> 1.5F;
        });
    }

    public void makeStuckInBlock(final BlockState state, final Vec3 speedMultiplier) {
        if (!state.is(Blocks.POWDER_SNOW)) {
            super.makeStuckInBlock(state, speedMultiplier);
        }

    }

    public void performRangedAttack(final LivingEntity target, final float power) {
        super.performRangedAttack(target, power);
        this.swing(InteractionHand.MAIN_HAND);
    }

    protected void doUnderWaterConversion(ServerLevel level) {
        this.convertToZombieType(level,EntityType.ZOMBIE);
    }
}