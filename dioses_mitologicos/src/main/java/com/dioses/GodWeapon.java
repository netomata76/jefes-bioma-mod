package com.dioses;

import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

public class GodWeapon extends SwordItem {
    private final God god;

    public GodWeapon(God god) {
        super(Tiers.NETHERITE, 3, -2.6f, new Properties().rarity(Rarity.EPIC).fireResistant());
        this.god = god;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level instanceof ServerLevel server) {
            List<LivingEntity> targets = server.getEntitiesOfClass(LivingEntity.class,
                    player.getBoundingBox().inflate(12),
                    e -> e != player && e instanceof Enemy && e.isAlive() && player.hasLineOfSight(e));
            targets.sort((a, b) -> Float.compare(a.distanceTo(player), b.distanceTo(player)));
            if (targets.size() > 6) targets = targets.subList(0, 6);
            Powers.cast(god.powers().get(0), player, targets, server, 12.0f);
            player.getCooldowns().addCooldown(this, 100);
            stack.hurtAndBreak(2, player, p -> p.broadcastBreakEvent(hand));
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> lines, TooltipFlag flag) {
        lines.add(Component.translatable("tooltip.dioses.power"));
    }
}
