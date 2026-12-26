package com.dioses;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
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
public class AltarBlockEntity extends BlockEntity {
    private String god = "zeus";
    private int wave = 0;
    private UUID boss;
    private final List<UUID> minions = new ArrayList<>();

    public AltarBlockEntity(BlockPos pos, BlockState state) {
        super(Dioses.ALTAR_ENTITY.get(), pos, state);
    }

    public void setGod(String id) {
        this.god = id;
        setChanged();
    }

    public static void tick(Level level, BlockPos pos, BlockState state, AltarBlockEntity core) {
        if (!(level instanceof ServerLevel server) || server.getGameTime() % 20 != 0) return;
        if (server.getDifficulty() == Difficulty.PEACEFUL) return;
        int r = TempleFeature.R;
        Player player = server.players().stream()
                .filter(p -> !p.isSpectator() && p.isAlive()
                        && Math.abs(p.getX() - pos.getX() - 0.5) < r
                        && Math.abs(p.getZ() - pos.getZ() - 0.5) < r
                        && p.getY() >= pos.getY() + 0.5 && p.getY() < pos.getY() + TempleFeature.HEIGHT)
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

        God deity = Gods.byId(core.god);
        if (core.boss != null) {
            Entity entity = server.getEntity(core.boss);
            if (entity == null || !entity.isAlive()) core.complete(server, pos, deity, player);
            return;
        }
        if (core.wave < 2) {
            core.wave++;
            core.spawnWave(server, pos, deity, player);
        } else {
            core.spawnBoss(server, pos, deity, player);
        }
        core.setChanged();
    }

    private void complete(ServerLevel level, BlockPos pos, God deity, Player player) {
        for (int x = -2; x <= 2; x += 2) {
            BlockPos chest = pos.offset(x, 2, -TempleFeature.R + 2);
            level.setBlock(chest, Blocks.CHEST.defaultBlockState(), 3);
            RandomizableContainerBlockEntity.setLootTable(level, level.getRandom(), chest,
                    new ResourceLocation(Dioses.MODID, "chests/temple"));
        }
        level.playSound(null, pos, SoundEvents.PLAYER_LEVELUP, SoundSource.BLOCKS, 1.0f, 1.0f);
        player.displayClientMessage(Component.translatable("message.dioses.victory", name(deity)), false);
        level.setBlock(pos, deity.accent().defaultBlockState(), 3);
    }

    private static Component name(God deity) {
        return Component.translatable("entity.dioses." + deity.id());
    }

    private void attack(Mob mob, Player player) {
        if (player.isCreative()) return;
        mob.setTarget(player);
        if (mob instanceof NeutralMob neutral) {
            neutral.setPersistentAngerTarget(player.getUUID());
            neutral.startPersistentAngerTimer();
        }
    }

    private void spawnWave(ServerLevel level, BlockPos pos, God deity, Player player) {
        int count = 4 + wave * 2;
        for (int i = 0; i < count; i++) {
            double angle = Math.PI * 2 * i / count;
            BlockPos at = pos.offset((int) Math.round(Math.cos(angle) * 5), 1, (int) Math.round(Math.sin(angle) * 5));
            Mob mob = deity.minion().get().spawn(level, at, MobSpawnType.MOB_SUMMONED);
            if (mob == null) continue;
            strengthen(mob, wave == 2 && i == 0);
            mob.setPersistenceRequired();
            attack(mob, player);
            minions.add(mob.getUUID());
        }
        level.playSound(null, pos, SoundEvents.EVOKER_PREPARE_SUMMON, SoundSource.HOSTILE, 1.0f, 1.0f);
        player.displayClientMessage(Component.translatable("message.dioses.wave", wave, name(deity)), true);
    }

    private void strengthen(Mob mob, boolean elite) {
        AttributeInstance health = mob.getAttribute(Attributes.MAX_HEALTH);
        if (health != null) {
            health.setBaseValue(health.getBaseValue() * (elite ? 4.0 : 1.5));
            mob.setHealth(mob.getMaxHealth());
        }
        mob.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, -1, elite ? 2 : 0));
        mob.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, -1, 0));
        if (elite) {
            mob.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.DIAMOND_HELMET));
            mob.setItemSlot(EquipmentSlot.CHEST, new ItemStack(Items.DIAMOND_CHESTPLATE));
            mob.setCustomName(Component.translatable("entity.dioses.elite"));
            mob.setGlowingTag(true);
        }
    }

    private void spawnBoss(ServerLevel level, BlockPos pos, God deity, Player player) {
        GodBoss entity = Dioses.BOSSES.get(deity.id()).get().create(level);
        if (entity == null) return;
        entity.moveTo(pos.getX() + 0.5, pos.getY() + 2, pos.getZ() - TempleFeature.R + 3.5, 0, 0);
        level.addFreshEntity(entity);
        boss = entity.getUUID();
        Powers.bolt(level, entity);
        level.playSound(null, pos, SoundEvents.WITHER_SPAWN, SoundSource.HOSTILE, 1.0f, 1.0f);
        player.displayClientMessage(Component.translatable("message.dioses.god", entity.getDisplayName()), false);
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putString("God", god);
        tag.putInt("Wave", wave);
        if (boss != null) tag.putUUID("Boss", boss);
        ListTag list = new ListTag();
        minions.forEach(id -> list.add(NbtUtils.createUUID(id)));
        tag.put("Minions", list);
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        god = tag.getString("God");
        wave = tag.getInt("Wave");
        boss = tag.hasUUID("Boss") ? tag.getUUID("Boss") : null;
        minions.clear();
        for (Tag id : tag.getList("Minions", Tag.TAG_INT_ARRAY)) minions.add(NbtUtils.loadUUID(id));
    }
}
