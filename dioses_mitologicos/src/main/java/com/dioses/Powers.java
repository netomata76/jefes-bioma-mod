package com.dioses;

import java.util.List;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.EvokerFangs;
import net.minecraft.world.entity.projectile.SmallFireball;
import net.minecraft.world.entity.projectile.ThrownTrident;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/** Los poderes divinos; los usan el jefe y su arma. */
public final class Powers {
    public static void cast(Power power, LivingEntity caster, List<? extends LivingEntity> targets,
                            ServerLevel level, float damage) {
        LivingEntity first = targets.isEmpty() ? null : targets.get(0);
        Vec3 aim = first == null ? caster.getLookAngle()
                : first.position().subtract(caster.position()).normalize();
        DamageSource source = caster instanceof Player player
                ? caster.damageSources().playerAttack(player)
                : caster.damageSources().mobAttack(caster);

        switch (power) {
            case LIGHTNING -> {
                for (LivingEntity t : targets) {
                    bolt(level, t);
                    t.hurt(t.damageSources().lightningBolt(), damage * 0.8f);
                }
            }
            case SHOCKWAVE -> {
                burst(level, ParticleTypes.EXPLOSION, caster, 12);
                for (LivingEntity t : targets) {
                    if (t.distanceTo(caster) > 7) continue;
                    t.hurt(source, damage);
                    Vec3 away = t.position().subtract(caster.position()).normalize();
                    push(t, new Vec3(away.x * 1.5, 0.7, away.z * 1.5));
                }
            }
            case LEVITATE -> status(level, targets, MobEffects.LEVITATION, 50, 1, ParticleTypes.END_ROD);
            case HEAL -> {
                caster.heal(caster instanceof Player ? 8.0f : caster.getMaxHealth() * 0.05f);
                burst(level, ParticleTypes.HAPPY_VILLAGER, caster, 40);
            }
            case TRIDENTS -> {
                for (LivingEntity t : targets) {
                    for (int i = -1; i <= 1; i++) {
                        ThrownTrident trident = new ThrownTrident(level, caster, new ItemStack(Items.TRIDENT));
                        trident.pickup = AbstractArrow.Pickup.DISALLOWED;
                        shoot(trident, t, i, 1.8f);
                        level.addFreshEntity(trident);
                    }
                }
            }
            case VOLLEY -> {
                for (LivingEntity t : targets) {
                    for (int i = -2; i <= 2; i++) {
                        Arrow arrow = new Arrow(level, caster);
                        arrow.pickup = AbstractArrow.Pickup.DISALLOWED;
                        arrow.setBaseDamage(3);
                        shoot(arrow, t, i * 0.6, 1.7f);
                        level.addFreshEntity(arrow);
                    }
                }
            }
            case TIDE -> {
                for (LivingEntity t : targets) {
                    Vec3 in = caster.position().subtract(t.position()).normalize();
                    push(t, new Vec3(in.x * 1.3, 0.5, in.z * 1.3));
                    t.hurt(source, damage * 0.5f);
                    burst(level, ParticleTypes.SPLASH, t, 80);
                }
            }
            case PULL -> {
                for (LivingEntity t : targets) {
                    Vec3 in = caster.position().subtract(t.position()).normalize();
                    push(t, new Vec3(in.x * 1.3, 0.4, in.z * 1.3));
                    burst(level, ParticleTypes.PORTAL, t, 30);
                }
            }
            case WIND -> {
                for (LivingEntity t : targets) {
                    Vec3 away = t.position().subtract(caster.position()).normalize();
                    push(t, new Vec3(away.x * 1.8, 1.0, away.z * 1.8));
                    t.hurt(source, damage * 0.5f);
                    burst(level, ParticleTypes.CLOUD, t, 40);
                }
            }
            case WITHER -> status(level, targets, MobEffects.WITHER, 100, 1, ParticleTypes.SOUL);
            case DARKNESS -> {
                status(level, targets, MobEffects.DARKNESS, 160, 0, ParticleTypes.SCULK_SOUL);
                status(level, targets, MobEffects.BLINDNESS, 40, 0, ParticleTypes.SQUID_INK);
            }
            case POISON -> status(level, targets, MobEffects.POISON, 120, 1, ParticleTypes.ITEM_SLIME);
            case CURSE -> {
                status(level, targets, MobEffects.WEAKNESS, 120, 0, ParticleTypes.WITCH);
                status(level, targets, MobEffects.MOVEMENT_SLOWDOWN, 120, 1, ParticleTypes.WITCH);
            }
            case CHARM -> status(level, targets, MobEffects.CONFUSION, 140, 0, ParticleTypes.HEART);
            case FREEZE -> {
                for (LivingEntity t : targets) t.setTicksFrozen(t.getTicksRequiredToFreeze() + 160);
                status(level, targets, MobEffects.MOVEMENT_SLOWDOWN, 80, 3, ParticleTypes.SNOWFLAKE);
            }
            case DRAIN -> {
                for (LivingEntity t : targets) {
                    if (t.hurt(source, damage * 0.6f)) caster.heal(damage * (caster instanceof Player ? 0.25f : 1.5f));
                    burst(level, ParticleTypes.DAMAGE_INDICATOR, t, 15);
                }
            }
            case FIRE -> {
                for (LivingEntity t : targets) {
                    t.setSecondsOnFire(7);
                    burst(level, ParticleTypes.FLAME, t, 40);
                }
            }
            case SOLAR -> {
                for (LivingEntity t : targets) {
                    t.setSecondsOnFire(5);
                    t.hurt(source, damage * 0.7f);
                    for (int y = 0; y < 8; y++) {
                        level.sendParticles(ParticleTypes.END_ROD, t.getX(), t.getY() + y, t.getZ(), 6, 0.2, 0.3, 0.2, 0.01);
                    }
                }
            }
            case SANDSTORM -> {
                status(level, targets, MobEffects.BLINDNESS, 80, 0, ParticleTypes.CAMPFIRE_COSY_SMOKE);
                for (LivingEntity t : targets) t.hurt(source, damage * 0.5f);
            }
            case FIREBALL -> {
                for (LivingEntity t : targets) {
                    for (int i = -1; i <= 1; i++) {
                        Vec3 dir = t.getEyePosition().subtract(caster.getEyePosition()).normalize();
                        SmallFireball ball = new SmallFireball(level, caster, dir.x + i * 0.12, dir.y, dir.z - i * 0.12);
                        ball.setPos(caster.getX() + dir.x * 2, caster.getEyeY() - 0.3, caster.getZ() + dir.z * 2);
                        level.addFreshEntity(ball);
                    }
                }
            }
            case FANGS -> {
                float yaw = (float) Math.atan2(aim.z, aim.x);
                for (int i = 2; i < 14; i++) {
                    level.addFreshEntity(new EvokerFangs(level, caster.getX() + Math.cos(yaw) * i, caster.getY(),
                            caster.getZ() + Math.sin(yaw) * i, yaw, i, caster));
                }
            }
            case LEAP -> push(caster, new Vec3(aim.x * 1.3, 0.8, aim.z * 1.3));
            case CHARGE -> push(caster, new Vec3(aim.x * 2.2, 0.2, aim.z * 2.2));
            case TELEPORT -> {
                burst(level, ParticleTypes.PORTAL, caster, 50);
                if (first != null) {
                    caster.randomTeleport(first.getX() + caster.getRandom().nextInt(5) - 2, first.getY(),
                            first.getZ() + caster.getRandom().nextInt(5) - 2, true);
                }
            }
            case ILLUSION -> {
                burst(level, ParticleTypes.LARGE_SMOKE, caster, 60);
                caster.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 60, 0));
                status(level, targets, MobEffects.CONFUSION, 100, 0, ParticleTypes.WITCH);
            }
            case SUMMON -> { } // solo el jefe invoca (ver GodBoss)
        }
    }

    public static void bolt(ServerLevel level, LivingEntity at) {
        LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(level);
        if (bolt == null) return;
        bolt.moveTo(at.position());
        bolt.setVisualOnly(true);
        level.addFreshEntity(bolt);
    }

    private static void shoot(AbstractArrow projectile, LivingEntity target, double spread, float speed) {
        double dx = target.getX() - projectile.getX() + spread;
        double dz = target.getZ() - projectile.getZ() - spread;
        double dy = target.getY(0.33) - projectile.getY() + Math.sqrt(dx * dx + dz * dz) * 0.18;
        projectile.shoot(dx, dy, dz, speed, 4);
    }

    private static void push(LivingEntity entity, Vec3 motion) {
        entity.setDeltaMovement(motion);
        entity.hurtMarked = true;
    }

    private static void burst(ServerLevel level, ParticleOptions type, LivingEntity at, int count) {
        level.sendParticles(type, at.getX(), at.getY() + at.getBbHeight() / 2, at.getZ(), count, 0.7, 0.9, 0.7, 0.05);
    }

    private static void status(ServerLevel level, List<? extends LivingEntity> targets, MobEffect effect,
                               int ticks, int amplifier, ParticleOptions particle) {
        for (LivingEntity t : targets) {
            t.addEffect(new MobEffectInstance(effect, ticks, amplifier));
            burst(level, particle, t, 25);
        }
    }
}
