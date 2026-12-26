package com.dioses;

import java.util.List;
import java.util.function.Supplier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.block.Block;

public record God(String id, double health, double damage, float scale, int color, int color2,
                  Supplier<EntityType<? extends Mob>> minion, Block floor, Block wall, Block accent,
                  Roof roof, List<Power> powers) {
    public enum Roof { FLAT, GABLE, PYRAMID, STEPS }

    public God(String id, double health, double damage, float scale, int color, int color2,
               Supplier<EntityType<? extends Mob>> minion, Block floor, Block wall, Block accent,
               Roof roof, Power... powers) {
        this(id, health, damage, scale, color, color2, minion, floor, wall, accent, roof, List.of(powers));
    }
}
