package com.dioses;

import com.dioses.God.Roof;
import java.util.List;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Blocks;

/** Aquí se cambia la vida, el daño, los poderes o el templo de cada dios. */
public final class Gods {
    public static final List<God> ALL = List.of(
        new God("zeus", 800, 18, 2.1f, 0xf2f2ea, 0xe8b923, () -> EntityType.VINDICATOR,
                Blocks.SMOOTH_QUARTZ, Blocks.QUARTZ_BRICKS, Blocks.QUARTZ_PILLAR, Roof.GABLE, Power.LIGHTNING, Power.SHOCKWAVE, Power.LEVITATE, Power.HEAL),
        new God("poseidon", 780, 17, 2.1f, 0x146c8c, 0xe8c547, () -> EntityType.DROWNED,
                Blocks.PRISMARINE_BRICKS, Blocks.DARK_PRISMARINE, Blocks.SEA_LANTERN, Roof.GABLE, Power.TRIDENTS, Power.TIDE, Power.SHOCKWAVE, Power.SUMMON),
        new God("hades", 850, 18, 2.0f, 0x1c1c26, 0x6b4fa0, () -> EntityType.WITHER_SKELETON,
                Blocks.BLACKSTONE, Blocks.POLISHED_BLACKSTONE_BRICKS, Blocks.CRYING_OBSIDIAN, Roof.GABLE, Power.WITHER, Power.DARKNESS, Power.SUMMON, Power.DRAIN),
        new God("odin", 850, 18, 2.1f, 0x2f3b57, 0xc9a227, () -> EntityType.VEX,
                Blocks.SPRUCE_PLANKS, Blocks.DARK_OAK_PLANKS, Blocks.STRIPPED_SPRUCE_LOG, Roof.GABLE, Power.VOLLEY, Power.TELEPORT, Power.SUMMON, Power.CURSE),
        new God("thor", 820, 19, 2.1f, 0x3b4252, 0xc0c6cf, () -> EntityType.VINDICATOR,
                Blocks.SPRUCE_PLANKS, Blocks.DARK_OAK_PLANKS, Blocks.STRIPPED_SPRUCE_LOG, Roof.GABLE, Power.SHOCKWAVE, Power.LIGHTNING, Power.LEAP, Power.CHARGE),
        new God("loki", 720, 16, 1.8f, 0x1f4d2b, 0xd4af37, () -> EntityType.VEX,
                Blocks.SPRUCE_PLANKS, Blocks.DARK_OAK_PLANKS, Blocks.STRIPPED_SPRUCE_LOG, Roof.GABLE, Power.ILLUSION, Power.TELEPORT, Power.POISON, Power.VOLLEY),
        new God("ra", 820, 18, 2.1f, 0xf3e6c4, 0xe8b923, () -> EntityType.HUSK,
                Blocks.CUT_SANDSTONE, Blocks.SANDSTONE, Blocks.CHISELED_SANDSTONE, Roof.PYRAMID, Power.SOLAR, Power.FIREBALL, Power.HEAL, Power.LEVITATE),
        new God("anubis", 780, 17, 2.0f, 0xe8d9a8, 0xd4af37, () -> EntityType.HUSK,
                Blocks.CUT_SANDSTONE, Blocks.SANDSTONE, Blocks.CHISELED_SANDSTONE, Roof.PYRAMID, Power.CURSE, Power.DRAIN, Power.SUMMON, Power.CHARGE),
        new God("set", 800, 18, 2.0f, 0x3b2a1e, 0xd4af37, () -> EntityType.HUSK,
                Blocks.CUT_SANDSTONE, Blocks.SANDSTONE, Blocks.CHISELED_SANDSTONE, Roof.PYRAMID, Power.SANDSTORM, Power.CHARGE, Power.FANGS, Power.DARKNESS),
        new God("quetzalcoatl", 800, 17, 2.1f, 0x1fa37a, 0xe8c547, () -> EntityType.ZOMBIE,
                Blocks.MOSSY_STONE_BRICKS, Blocks.STONE_BRICKS, Blocks.CHISELED_STONE_BRICKS, Roof.STEPS, Power.WIND, Power.VOLLEY, Power.LEVITATE, Power.HEAL),
        new God("tezcatlipoca", 840, 19, 2.0f, 0x14141c, 0xb0832f, () -> EntityType.HUSK,
                Blocks.POLISHED_BLACKSTONE, Blocks.BLACKSTONE, Blocks.OBSIDIAN, Roof.STEPS, Power.DARKNESS, Power.TELEPORT, Power.CHARGE, Power.ILLUSION),
        new God("huitzilopochtli", 820, 20, 2.0f, 0x1565c0, 0xe8b923, () -> EntityType.ZOMBIE,
                Blocks.MOSSY_STONE_BRICKS, Blocks.STONE_BRICKS, Blocks.CHISELED_STONE_BRICKS, Roof.STEPS, Power.FIREBALL, Power.LEAP, Power.CHARGE, Power.SOLAR),
        new God("chaac", 780, 17, 2.0f, 0xb08d57, 0xe8c547, () -> EntityType.DROWNED,
                Blocks.MOSSY_COBBLESTONE, Blocks.MOSSY_STONE_BRICKS, Blocks.POLISHED_ANDESITE, Roof.STEPS, Power.LIGHTNING, Power.TIDE, Power.SHOCKWAVE, Power.FREEZE),
        new God("ahpuch", 800, 18, 1.9f, 0x2a2320, 0x8a9a3a, () -> EntityType.SKELETON,
                Blocks.MOSSY_COBBLESTONE, Blocks.MOSSY_STONE_BRICKS, Blocks.POLISHED_ANDESITE, Roof.STEPS, Power.WITHER, Power.DRAIN, Power.SUMMON, Power.POISON),
        new God("itzamna", 760, 16, 2.0f, 0x6a1b9a, 0xe8c547, () -> EntityType.ZOMBIE,
                Blocks.MOSSY_COBBLESTONE, Blocks.MOSSY_STONE_BRICKS, Blocks.POLISHED_ANDESITE, Roof.STEPS, Power.SOLAR, Power.HEAL, Power.FANGS, Power.CURSE),
        new God("marduk", 880, 19, 2.2f, 0x7a1f2b, 0xe8b923, () -> EntityType.HUSK,
                Blocks.SMOOTH_RED_SANDSTONE, Blocks.BRICKS, Blocks.LAPIS_BLOCK, Roof.STEPS, Power.WIND, Power.FIREBALL, Power.SHOCKWAVE, Power.PULL),
        new God("ishtar", 760, 17, 1.9f, 0x8e24aa, 0xffd54f, () -> EntityType.HUSK,
                Blocks.SMOOTH_RED_SANDSTONE, Blocks.BRICKS, Blocks.LAPIS_BLOCK, Roof.STEPS, Power.VOLLEY, Power.CHARM, Power.SOLAR, Power.HEAL),
        new God("nergal", 840, 19, 2.1f, 0x3a1010, 0xb0832f, () -> EntityType.HUSK,
                Blocks.SMOOTH_RED_SANDSTONE, Blocks.BRICKS, Blocks.LAPIS_BLOCK, Roof.STEPS, Power.FIRE, Power.WITHER, Power.CHARGE, Power.SUMMON),
        new God("morrigan", 750, 17, 1.9f, 0x14141a, 0x7a1f3d, () -> EntityType.VEX,
                Blocks.MOSS_BLOCK, Blocks.MOSSY_COBBLESTONE, Blocks.CHISELED_STONE_BRICKS, Roof.FLAT, Power.DARKNESS, Power.VOLLEY, Power.SUMMON, Power.CURSE),
        new God("cernunnos", 820, 18, 2.1f, 0x3f5d2a, 0xd4af37, () -> EntityType.SPIDER,
                Blocks.MOSS_BLOCK, Blocks.MOSSY_COBBLESTONE, Blocks.CHISELED_STONE_BRICKS, Roof.FLAT, Power.FANGS, Power.HEAL, Power.CHARGE, Power.SUMMON),
        new God("lugh", 770, 18, 2.0f, 0x1e6b45, 0xffd54f, () -> EntityType.SKELETON,
                Blocks.MOSS_BLOCK, Blocks.MOSSY_COBBLESTONE, Blocks.CHISELED_STONE_BRICKS, Roof.FLAT, Power.VOLLEY, Power.SOLAR, Power.LEAP, Power.TELEPORT),
        new God("inti", 820, 17, 2.1f, 0xb71c1c, 0xffca28, () -> EntityType.HUSK,
                Blocks.POLISHED_ANDESITE, Blocks.STONE_BRICKS, Blocks.GOLD_BLOCK, Roof.GABLE, Power.SOLAR, Power.FIREBALL, Power.HEAL, Power.LEVITATE),
        new God("illapa", 780, 18, 2.0f, 0x455a9a, 0xcfd8dc, () -> EntityType.STRAY,
                Blocks.POLISHED_ANDESITE, Blocks.STONE_BRICKS, Blocks.GOLD_BLOCK, Roof.GABLE, Power.LIGHTNING, Power.VOLLEY, Power.FREEZE, Power.LEAP),
        new God("supay", 820, 19, 2.0f, 0x1f1414, 0xd4a017, () -> EntityType.ZOMBIFIED_PIGLIN,
                Blocks.BLACKSTONE, Blocks.NETHER_BRICKS, Blocks.MAGMA_BLOCK, Roof.GABLE, Power.FIRE, Power.DRAIN, Power.SUMMON, Power.DARKNESS),
        new God("perun", 820, 19, 2.1f, 0x8a1c1c, 0xb0bec5, () -> EntityType.VINDICATOR,
                Blocks.DARK_OAK_PLANKS, Blocks.SPRUCE_PLANKS, Blocks.STRIPPED_DARK_OAK_LOG, Roof.GABLE, Power.LIGHTNING, Power.SHOCKWAVE, Power.CHARGE, Power.WIND),
        new God("veles", 800, 17, 2.0f, 0x3e2f20, 0xa1887f, () -> EntityType.SPIDER,
                Blocks.DARK_OAK_PLANKS, Blocks.SPRUCE_PLANKS, Blocks.STRIPPED_DARK_OAK_LOG, Roof.GABLE, Power.FANGS, Power.POISON, Power.TIDE, Power.ILLUSION),
        new God("morana", 760, 17, 1.9f, 0x1a3a5c, 0xa7d8ff, () -> EntityType.STRAY,
                Blocks.PACKED_ICE, Blocks.BLUE_ICE, Blocks.SNOW_BLOCK, Roof.GABLE, Power.FREEZE, Power.CURSE, Power.VOLLEY, Power.DRAIN));

    public static God byId(String id) {
        return ALL.stream().filter(g -> g.id().equals(id)).findFirst().orElse(ALL.get(0));
    }
}
