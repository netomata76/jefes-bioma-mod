package com.jefesbioma;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.phys.Vec3;

public class SummonTotemItem extends Item {
    public SummonTotemItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!(level instanceof ServerLevel server)) return InteractionResultHolder.success(stack);

        if (server.getDifficulty() == Difficulty.PEACEFUL) return fail(player, stack, "peaceful");

        ResourceKey<Biome> biome = server.getBiome(player.blockPosition()).unwrapKey().orElse(null);
        if (biome == null || !biome.location().getNamespace().equals("minecraft")
                || !JefesBioma.BOSSES.containsKey(biome.location().getPath())) {
            return fail(player, stack, "unknown");
        }
        if (!server.getEntitiesOfClass(BiomeBoss.class, player.getBoundingBox().inflate(64)).isEmpty()) {
            return fail(player, stack, "active");
        }

        BiomeBoss boss = JefesBioma.BOSSES.get(biome.location().getPath()).get().create(server);
        if (boss == null) return InteractionResultHolder.fail(stack);

        Vec3 look = player.getLookAngle();
        Vec3 flat = new Vec3(look.x, 0, look.z).normalize().scale(6);
        boss.moveTo(player.getX() + flat.x, player.getY() + 0.5, player.getZ() + flat.z, player.getYRot() + 180, 0);
        if (!server.noCollision(boss)) boss.moveTo(player.getX(), player.getY(), player.getZ(), player.getYRot(), 0);
        server.addFreshEntity(boss);

        server.playSound(null, player.blockPosition(), SoundEvents.WITHER_SPAWN, SoundSource.HOSTILE, 1.0f, 1.0f);
        player.displayClientMessage(Component.translatable("message.jefesbioma.summoned", boss.getDisplayName()), false);
        player.getCooldowns().addCooldown(this, 200);
        if (!player.getAbilities().instabuild) stack.shrink(1);
        return InteractionResultHolder.consume(stack);
    }

    private InteractionResultHolder<ItemStack> fail(Player player, ItemStack stack, String reason) {
        player.displayClientMessage(Component.translatable("message.jefesbioma." + reason), true);
        return InteractionResultHolder.fail(stack);
    }
}
