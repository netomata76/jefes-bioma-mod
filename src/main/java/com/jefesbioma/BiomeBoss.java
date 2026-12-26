package com.jefesbioma;

import java.util.List;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class BiomeBoss extends Monster {
    private final BossDef def;
    private final ServerBossEvent bossBar;
    private int abilityCooldown = 80;

    public BiomeBoss(EntityType<? extends BiomeBoss> type, Level level, BossDef def) {
        super(type, level);
        this.def = def;
        this.bossBar = new ServerBossEvent(getDisplayName(), BossEvent.BossBarColor.RED,
                BossEvent.BossBarOverlay.NOTCHED_10);
        this.xpReward = (int) (def.health() * 2);
        setMaxUpStep(1.25f);
        setPersistenceRequired();
        if (!level.isClientSide) {
            setItemSlot(EquipmentSlot.MAINHAND, ((BossWeapon) JefesBioma.WEAPONS.get(def.id()).get()).furyStack());
            setDropChance(EquipmentSlot.MAINHAND, 0.0f); // se suelta en dropCustomDeathLoot
        }
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        boolean hit = super.doHurtTarget(entity);
        if (hit && entity instanceof LivingEntity living && getMainHandItem().getItem() instanceof BossWeapon weapon) {
            weapon.applyEffect(living, this);
        }
        return hit;
    }

    public BossDef def() {
        return def;
    }

    public static AttributeSupplier.Builder attributes(BossDef def) {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, Math.min(1024, def.health() * 1.8))
                .add(Attributes.ATTACK_DAMAGE, Math.max(1, def.damage() * 1.3 - 13)) // el arma encantada suma 13
                .add(Attributes.MOVEMENT_SPEED, 0.28)
                .add(Attributes.FOLLOW_RANGE, 40)
                .add(Attributes.ARMOR, 12)
                .add(Attributes.ARMOR_TOUGHNESS, 6)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.8);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.1, true));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 16));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        bossBar.setProgress(getHealth() / getMaxHealth());

        LivingEntity target = getTarget();
        if (target == null || !target.isAlive()) return;

        if (def.aquatic() && isInWater()) {
            Vec3 dir = target.position().subtract(position()).normalize().scale(0.04);
            setDeltaMovement(getDeltaMovement().add(dir));
        }

        if (--abilityCooldown <= 0) {
            boolean enraged = getHealth() < getMaxHealth() / 2;
            boolean desperate = getHealth() < getMaxHealth() / 4;
            abilityCooldown = desperate ? 30 : enraged ? 45 : 70;
            if (desperate) {
                addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 200, 1));
                addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 200, 0));
            }
            cast(def.abilities().get(random.nextInt(def.abilities().size())), target, (ServerLevel) level());
        }
    }

    private List<Player> playersNear(double radius) {
        return level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(radius),
                p -> p.isAlive() && !p.isCreative() && !p.isSpectator());
    }

    private void particles(ServerLevel level, ParticleOptions type, LivingEntity at, int count) {
        level.sendParticles(type, at.getX(), at.getY() + at.getBbHeight() / 2, at.getZ(), count, 0.6, 0.8, 0.6, 0.05);
    }

    private void effect(double radius, MobEffect effect, int ticks, int amplifier, ParticleOptions particle, ServerLevel level) {
        for (Player p : playersNear(radius)) {
            p.addEffect(new MobEffectInstance(effect, ticks, amplifier), this);
            particles(level, particle, p, 30);
        }
    }

    private void push(LivingEntity entity, Vec3 motion) {
        entity.setDeltaMovement(motion);
        entity.hurtMarked = true;
    }

    private void cast(Ability ability, LivingEntity target, ServerLevel level) {
        float power = (float) def.damage();
        Vec3 toTarget = target.position().subtract(position()).normalize();
        switch (ability) {
            case SHOCKWAVE -> {
                particles(level, ParticleTypes.EXPLOSION, this, 12);
                for (Player p : playersNear(6)) {
                    p.hurt(damageSources().mobAttack(this), power);
                    Vec3 away = p.position().subtract(position()).normalize();
                    push(p, new Vec3(away.x * 1.4, 0.6, away.z * 1.4));
                }
            }
            case LEAP -> push(this, new Vec3(toTarget.x * 1.2, 0.8, toTarget.z * 1.2));
            case CHARGE -> push(this, new Vec3(toTarget.x * 2.0, 0.2, toTarget.z * 2.0));
            case SUMMON -> {
                EntityType<? extends Mob> type = def.minion().get();
                int alive = level.getEntitiesOfClass(Mob.class, getBoundingBox().inflate(24),
                        m -> m.getType() == type).size();
                for (int i = 0; i < 4 && alive + i < 8; i++) {
                    Mob minion = type.spawn(level,
                            blockPosition().offset(random.nextInt(5) - 2, 1, random.nextInt(5) - 2),
                            MobSpawnType.MOB_SUMMONED);
                    if (minion != null) minion.setTarget(target);
                }
                particles(level, ParticleTypes.LARGE_SMOKE, this, 40);
            }
            case LIGHTNING -> {
                for (Player p : playersNear(20)) {
                    LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(level);
                    if (bolt == null) continue;
                    bolt.moveTo(p.position());
                    bolt.setVisualOnly(true);
                    level.addFreshEntity(bolt);
                    p.hurt(damageSources().lightningBolt(), power * 0.8f);
                }
            }
            case FIRE -> {
                for (Player p : playersNear(10)) {
                    p.setSecondsOnFire(6);
                    particles(level, ParticleTypes.FLAME, p, 40);
                }
            }
            case FREEZE -> {
                for (Player p : playersNear(10)) p.setTicksFrozen(p.getTicksRequiredToFreeze() + 160);
                effect(10, MobEffects.MOVEMENT_SLOWDOWN, 80, 2, ParticleTypes.SNOWFLAKE, level);
            }
            case POISON -> effect(10, MobEffects.POISON, 100, 1, ParticleTypes.ITEM_SLIME, level);
            case WITHER -> effect(10, MobEffects.WITHER, 100, 1, ParticleTypes.SOUL, level);
            case BLIND -> effect(12, MobEffects.BLINDNESS, 60, 0, ParticleTypes.SQUID_INK, level);
            case DARKNESS -> effect(20, MobEffects.DARKNESS, 160, 0, ParticleTypes.SCULK_SOUL, level);
            case LEVITATE -> effect(12, MobEffects.LEVITATION, 40, 1, ParticleTypes.END_ROD, level);
            case PULL -> {
                for (Player p : playersNear(16)) {
                    Vec3 in = position().subtract(p.position()).normalize();
                    push(p, new Vec3(in.x * 1.2, 0.4, in.z * 1.2));
                    particles(level, ParticleTypes.PORTAL, p, 30);
                }
            }
            case TELEPORT -> {
                particles(level, ParticleTypes.PORTAL, this, 50);
                randomTeleport(target.getX() + random.nextInt(7) - 3, target.getY(),
                        target.getZ() + random.nextInt(7) - 3, true);
            }
            case HEAL -> {
                heal(getMaxHealth() * 0.05f);
                particles(level, ParticleTypes.HAPPY_VILLAGER, this, 40);
            }
            case ARROWS -> {
                for (int i = 0; i < 6; i++) {
                    Arrow arrow = new Arrow(level, this);
                    double dx = target.getX() - getX();
                    double dz = target.getZ() - getZ();
                    double dy = target.getY(0.33) - arrow.getY() + Math.sqrt(dx * dx + dz * dz) * 0.2;
                    arrow.shoot(dx, dy, dz, 1.6f, 8);
                    arrow.setBaseDamage(3);
                    arrow.pickup = AbstractArrow.Pickup.DISALLOWED;
                    level.addFreshEntity(arrow);
                }
            }
        }
    }

    @Override
    protected void dropCustomDeathLoot(DamageSource source, int looting, boolean recentlyHit) {
        super.dropCustomDeathLoot(source, looting, recentlyHit);
        spawnAtLocation(new ItemStack(def.loot().get(), 2 + random.nextInt(3 + looting)));
        ItemStack trophy = new ItemStack(Items.PAPER);
        trophy.setHoverName(Component.translatable("item.jefesbioma.trophy", getDisplayName()));
        spawnAtLocation(trophy);
        spawnAtLocation(((BossWeapon) JefesBioma.WEAPONS.get(def.id()).get()).furyStack());
        spawnAtLocation(new ItemStack(Items.DIAMOND, 6 + random.nextInt(7)));
        spawnAtLocation(new ItemStack(Items.NETHERITE_SCRAP, 1 + random.nextInt(3)));
        spawnAtLocation(new ItemStack(Items.ENCHANTED_GOLDEN_APPLE));
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        bossBar.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        bossBar.removePlayer(player);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        bossBar.setName(getDisplayName());
    }

    @Override
    public void setCustomName(Component name) {
        super.setCustomName(name);
        if (bossBar != null) bossBar.setName(getDisplayName());
    }

    @Override
    public boolean canBreatheUnderwater() {
        return def.aquatic();
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }
}
