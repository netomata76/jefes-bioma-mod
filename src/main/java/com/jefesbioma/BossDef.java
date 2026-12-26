package com.jefesbioma;

import java.util.List;
import java.util.function.Supplier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;

public record BossDef(String id, double health, double damage, float scale, int color, int color2,
                      boolean aquatic, boolean fireproof,
                      Supplier<EntityType<? extends Mob>> minion, Supplier<Item> loot, List<Ability> abilities) {
    public BossDef(String id, double health, double damage, float scale, int color, int color2,
                   boolean aquatic, boolean fireproof,
                   Supplier<EntityType<? extends Mob>> minion, Supplier<Item> loot, Ability... abilities) {
        this(id, health, damage, scale, color, color2, aquatic, fireproof, minion, loot, List.of(abilities));
    }
}
