package com.dioses;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;

/** Alza el templo de un dios al norte de donde se usa. */
public class RelicItem extends Item {
    private final God god;

    public RelicItem(God god, Properties properties) {
        super(properties);
        this.god = god;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (!(context.getLevel() instanceof ServerLevel level)) return InteractionResult.SUCCESS;
        BlockPos center = context.getClickedPos().north(TempleFeature.R + 4);
        if (!TempleFeature.build(level, center, god, level.getRandom())) return InteractionResult.FAIL;
        if (context.getPlayer() != null) {
            context.getPlayer().displayClientMessage(Component.translatable("message.dioses.built"), true);
            if (!context.getPlayer().getAbilities().instabuild) context.getItemInHand().shrink(1);
        }
        return InteractionResult.CONSUME;
    }
}
