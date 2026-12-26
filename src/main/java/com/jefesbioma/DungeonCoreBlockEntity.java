package com.jefesbioma;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/** Dos oleadas de secuaces y después el jefe. */
public class DungeonCoreBlockEntity extends BlockEntity {
    private String biome = "plains";
    private int wave = 0;
    private int number = 1;
    private UUID boss;
    private final List<UUID> minions = new ArrayList<>();

    public DungeonCoreBlockEntity(BlockPos pos, BlockState state) {
        super(JefesBioma.CORE_ENTITY.get(), pos, state);
    }

    public void setUp(String biome, int number) {
        this.biome = biome;
        this.number = number;
        setChanged();
    }

    public static void tick(Level level, BlockPos pos, BlockState state, DungeonCoreBlockEntity core) {
        if (!(level instanceof ServerLevel server) || server.getGameTime() % 20 != 0) return;
        if (server.getDifficulty() == Difficulty.PEACEFUL) return;
        int r = DungeonFeature.R;
        Player player = server.players().stream()
                .filter(p -> !p.isSpectator() && p.isAlive()
                        && Math.abs(p.getX() - pos.getX() - 0.5) < r
                        && Math.abs(p.getZ() - pos.getZ() - 0.5) < r
                        && p.getY() >= pos.getY() + 0.5 && p.getY() < pos.getY() + DungeonFeature.FLOOR)
                .findFirst().orElse(null);
        if (player == null) return;

        for (UUID id : core.minions) {
            Entity minion = server.getEntity(id);
            if (minion != null && minion.isAlive()) {
                if (minion instanceof Mob mob && mob.getTarget() == null) core.attack(mob, player);
                return;
            }
        }
        core.minions.clear();

        if (core.boss != null) {
            Entity entity = server.getEntity(core.boss);
            if (entity == null || !entity.isAlive()) core.complete(server, pos, player);
            return;
        }

        BossDef def = BossDefs.ALL.stream().filter(d -> d.id().equals(core.biome)).findFirst().orElse(BossDefs.ALL.get(0));
        int waves = core.number == 3 ? 1 : 2;
        if (core.wave < waves) {
            core.wave++;
            core.spawnWave(server, pos, def, player);
        } else if (core.number == 3) {
            core.spawnBoss(server, pos, def, player);
        } else {
            core.complete(server, pos, player);
        }
        core.setChanged();
    }

    private void complete(ServerLevel level, BlockPos pos, Player player) {
        if (number < 3) DungeonFeature.openGate(level, pos, number);
        DungeonFeature.reward(level, pos, number, level.getRandom());
        level.playSound(null, pos, SoundEvents.PLAYER_LEVELUP, SoundSource.BLOCKS, 1.0f, 1.0f);
        player.displayClientMessage(Component.translatable(
                number < 3 ? "message.jefesbioma.floor" : "message.jefesbioma.victory"), false);
        level.removeBlock(pos, false);
    }

    private void attack(Mob mob, Player player) {
        if (player.isCreative()) return;
        mob.setTarget(player);
        if (mob instanceof NeutralMob neutral) {
            neutral.setPersistentAngerTarget(player.getUUID());
            neutral.startPersistentAngerTimer();
        }
    }

    private void spawnWave(ServerLevel level, BlockPos pos, BossDef def, Player player) {
        int count = 4 + number * 2 + wave * 2;
        int elites = number - 1;
        for (int i = 0; i < count; i++) {
            double angle = Math.PI * 2 * i / count;
            BlockPos at = pos.offset((int) Math.round(Math.cos(angle) * 6), 1, (int) Math.round(Math.sin(angle) * 6));
            Mob mob = def.minion().get().spawn(level, at, MobSpawnType.MOB_SUMMONED);
            if (mob == null) continue;
            strengthen(mob, i < elites);
            mob.setPersistenceRequired();
            attack(mob, player);
            minions.add(mob.getUUID());
        }
        level.playSound(null, pos, SoundEvents.EVOKER_PREPARE_SUMMON, SoundSource.HOSTILE, 1.0f, 1.0f);
        player.displayClientMessage(Component.translatable("message.jefesbioma.wave", number, wave), true);
    }

    private void strengthen(Mob mob, boolean elite) {
        AttributeInstance health = mob.getAttribute(Attributes.MAX_HEALTH);
        if (health != null) {
            health.setBaseValue(health.getBaseValue() * (1.0 + 0.5 * number) * (elite ? 2.5 : 1.0));
            mob.setHealth(mob.getMaxHealth());
        }
        mob.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, -1, elite ? number : number - 1));
        mob.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, -1, 0));
        if (elite) {
            mob.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.DIAMOND_HELMET));
            mob.setItemSlot(EquipmentSlot.CHEST, new ItemStack(Items.DIAMOND_CHESTPLATE));
            mob.setCustomName(Component.translatable("entity.jefesbioma.elite"));
            mob.setGlowingTag(true);
        }
    }

    private void spawnBoss(ServerLevel level, BlockPos pos, BossDef def, Player player) {
        BiomeBoss entity = JefesBioma.BOSSES.get(def.id()).get().create(level);
        if (entity == null) return;
        entity.moveTo(pos.getX() + 0.5, pos.getY() + 1, pos.getZ() - 5.5, 0, 0);
        level.addFreshEntity(entity);
        boss = entity.getUUID();
        level.playSound(null, pos, SoundEvents.WITHER_SPAWN, SoundSource.HOSTILE, 1.0f, 1.0f);
        player.displayClientMessage(Component.translatable("message.jefesbioma.guard", entity.getDisplayName()), false);
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putString("Biome", biome);
        tag.putInt("Wave", wave);
        tag.putInt("Floor", number);
        if (boss != null) tag.putUUID("Boss", boss);
        ListTag list = new ListTag();
        minions.forEach(id -> list.add(NbtUtils.createUUID(id)));
        tag.put("Minions", list);
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        biome = tag.getString("Biome");
        wave = tag.getInt("Wave");
        number = Math.max(1, tag.getInt("Floor"));
        boss = tag.hasUUID("Boss") ? tag.getUUID("Boss") : null;
        minions.clear();
        for (Tag id : tag.getList("Minions", Tag.TAG_INT_ARRAY)) minions.add(NbtUtils.loadUUID(id));
    }
}
