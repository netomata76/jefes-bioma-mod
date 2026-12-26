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
import net.minecraft.world.entity.Entity;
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
    private final List<UUID> minions = new ArrayList<>();

    public DungeonCoreBlockEntity(BlockPos pos, BlockState state) {
        super(JefesBioma.CORE_ENTITY.get(), pos, state);
    }

    public void setBiome(String biome) {
        this.biome = biome;
        setChanged();
    }

    public static void tick(Level level, BlockPos pos, BlockState state, DungeonCoreBlockEntity core) {
        if (!(level instanceof ServerLevel server) || server.getGameTime() % 20 != 0) return;
        if (server.getDifficulty() == Difficulty.PEACEFUL) return;
        Player player = server.getNearestPlayer(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 7.5, false);
        if (player == null || player.isSpectator()) return;

        for (UUID id : core.minions) {
            Entity minion = server.getEntity(id);
            if (minion != null && minion.isAlive()) {
                if (minion instanceof Mob mob && mob.getTarget() == null) core.attack(mob, player);
                return;
            }
        }
        core.minions.clear();

        BossDef def = BossDefs.ALL.stream().filter(d -> d.id().equals(core.biome)).findFirst().orElse(BossDefs.ALL.get(0));
        if (core.wave < 2) {
            core.wave++;
            core.spawnWave(server, pos, def, player);
        } else {
            core.spawnBoss(server, pos, def, player);
        }
        core.setChanged();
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
        int count = 3 + wave * 2;
        for (int i = 0; i < count; i++) {
            double angle = Math.PI * 2 * i / count;
            BlockPos at = pos.offset((int) Math.round(Math.cos(angle) * 4), 1, (int) Math.round(Math.sin(angle) * 4));
            Mob mob = def.minion().get().spawn(level, at, MobSpawnType.MOB_SUMMONED);
            if (mob == null) continue;
            mob.setPersistenceRequired();
            attack(mob, player);
            minions.add(mob.getUUID());
        }
        level.playSound(null, pos, SoundEvents.EVOKER_PREPARE_SUMMON, SoundSource.HOSTILE, 1.0f, 1.0f);
        player.displayClientMessage(Component.translatable("message.jefesbioma.wave", wave), true);
    }

    private void spawnBoss(ServerLevel level, BlockPos pos, BossDef def, Player player) {
        BiomeBoss boss = JefesBioma.BOSSES.get(def.id()).get().create(level);
        if (boss == null) return;
        boss.moveTo(pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, 0, 0);
        level.addFreshEntity(boss);
        level.playSound(null, pos, SoundEvents.WITHER_SPAWN, SoundSource.HOSTILE, 1.0f, 1.0f);
        player.displayClientMessage(Component.translatable("message.jefesbioma.guard", boss.getDisplayName()), false);
        level.removeBlock(pos, false);
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putString("Biome", biome);
        tag.putInt("Wave", wave);
        ListTag list = new ListTag();
        minions.forEach(id -> list.add(NbtUtils.createUUID(id)));
        tag.put("Minions", list);
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        biome = tag.getString("Biome");
        wave = tag.getInt("Wave");
        minions.clear();
        for (Tag id : tag.getList("Minions", Tag.TAG_INT_ARRAY)) minions.add(NbtUtils.loadUUID(id));
    }
}
