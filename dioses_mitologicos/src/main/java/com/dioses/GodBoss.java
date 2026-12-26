package com.dioses;

import java.util.List;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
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
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class GodBoss extends Monster {
    private final God god;
    private final ServerBossEvent bossBar;
    private int cooldown = 60;

    public GodBoss(EntityType<? extends GodBoss> type, Level level, God god) {
        super(type, level);
        this.god = god;
        this.bossBar = new ServerBossEvent(getDisplayName(), BossEvent.BossBarColor.YELLOW,
                BossEvent.BossBarOverlay.NOTCHED_10);
        this.xpReward = (int) god.health();
        setMaxUpStep(1.25f);
        setPersistenceRequired();
        if (!level.isClientSide) {
            setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Dioses.WEAPONS.get(god.id()).get()));
            setDropChance(EquipmentSlot.MAINHAND, 0.0f);
        }
    }

    public static AttributeSupplier.Builder attributes(God god) {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, god.health())
                .add(Attributes.ATTACK_DAMAGE, god.damage() - 7)
                .add(Attributes.MOVEMENT_SPEED, 0.29)
                .add(Attributes.FOLLOW_RANGE, 40)
                .add(Attributes.ARMOR, 12)
                .add(Attributes.ARMOR_TOUGHNESS, 6)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.9);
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
        if (target == null || !target.isAlive() || --cooldown > 0) return;

        cooldown = getHealth() < getMaxHealth() / 4 ? 35 : getHealth() < getMaxHealth() / 2 ? 50 : 75;
        ServerLevel level = (ServerLevel) level();
        Power power = god.powers().get(random.nextInt(god.powers().size()));
        if (power == Power.SUMMON) {
            summon(level, target);
            return;
        }
        List<Player> players = level.getEntitiesOfClass(Player.class, getBoundingBox().inflate(18),
                p -> p.isAlive() && !p.isCreative() && !p.isSpectator());
        if (!players.isEmpty()) Powers.cast(power, this, players, level, (float) god.damage());
    }

    private void summon(ServerLevel level, LivingEntity target) {
        EntityType<? extends Mob> type = god.minion().get();
        int alive = level.getEntitiesOfClass(Mob.class, getBoundingBox().inflate(24), m -> m.getType() == type).size();
        for (int i = 0; i < 3 && alive + i < 7; i++) {
            Mob minion = type.spawn(level, blockPosition().offset(random.nextInt(5) - 2, 1, random.nextInt(5) - 2),
                    MobSpawnType.MOB_SUMMONED);
            if (minion != null) minion.setTarget(target);
        }
        level.sendParticles(ParticleTypes.LARGE_SMOKE, getX(), getY() + 1, getZ(), 50, 1, 1, 1, 0.05);
    }

    @Override
    protected void dropCustomDeathLoot(DamageSource damageSource, int looting, boolean recentlyHit) {
        super.dropCustomDeathLoot(damageSource, looting, recentlyHit);
        spawnAtLocation(new ItemStack(Dioses.WEAPONS.get(god.id()).get()));
        spawnAtLocation(new ItemStack(Items.NETHER_STAR));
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
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }
}
