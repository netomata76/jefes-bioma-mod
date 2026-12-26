package com.jefesbioma;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;

/** Arma de un jefe: su efecto al golpear depende de la primera habilidad del jefe. */
public class BossWeapon extends SwordItem {
    private final BossDef def;

    public BossWeapon(BossDef def) {
        super(Tiers.NETHERITE, 3, -2.6f, new Properties().rarity(Rarity.EPIC).fireResistant());
        this.def = def;
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        applyEffect(target, attacker);
        int fury = EnchantmentHelper.getItemEnchantmentLevel(JefesBioma.FURY.get(), stack);
        if (fury > 0 && attacker instanceof Player player) {
            for (LivingEntity other : target.level().getEntitiesOfClass(LivingEntity.class,
                    target.getBoundingBox().inflate(1 + fury),
                    e -> e != target && e != player && e instanceof Enemy && e.isAlive())) {
                other.hurt(other.damageSources().playerAttack(player), 2.0f * fury);
                applyEffect(other, attacker);
            }
            player.heal(0.5f * fury);
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    public ItemStack furyStack() {
        ItemStack stack = new ItemStack(this);
        stack.enchant(JefesBioma.FURY.get(), 3);
        return stack;
    }

    public void applyEffect(LivingEntity target, LivingEntity attacker) {
        switch (def.abilities().get(0)) {
            case FIRE -> target.setSecondsOnFire(5);
            case FREEZE -> {
                add(target, MobEffects.MOVEMENT_SLOWDOWN, 80, 2);
                target.setTicksFrozen(target.getTicksRequiredToFreeze() + 100);
            }
            case POISON -> add(target, MobEffects.POISON, 100, 1);
            case WITHER -> add(target, MobEffects.WITHER, 80, 1);
            case BLIND, DARKNESS -> add(target, MobEffects.BLINDNESS, 50, 0);
            case LEVITATE -> add(target, MobEffects.LEVITATION, 30, 1);
            case HEAL -> attacker.heal(2.0f);
            case SHOCKWAVE, CHARGE, LEAP -> target.knockback(1.2,
                    attacker.getX() - target.getX(), attacker.getZ() - target.getZ());
            case PULL -> {
                target.setDeltaMovement(attacker.position().subtract(target.position()).normalize().scale(0.8));
                target.hurtMarked = true;
            }
            case LIGHTNING -> {
                if (target.level() instanceof ServerLevel level && attacker.getRandom().nextInt(3) == 0) {
                    LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(level);
                    if (bolt != null) {
                        bolt.moveTo(target.position());
                        bolt.setVisualOnly(true);
                        level.addFreshEntity(bolt);
                        target.hurt(target.damageSources().lightningBolt(), 4);
                    }
                }
            }
            default -> add(target, MobEffects.WEAKNESS, 80, 0);
        }
    }

    private static void add(LivingEntity target, MobEffect effect, int ticks, int amplifier) {
        target.addEffect(new MobEffectInstance(effect, ticks, amplifier));
    }
}
