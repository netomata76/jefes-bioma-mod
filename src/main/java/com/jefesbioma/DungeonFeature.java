package com.jefesbioma;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;

public class DungeonFeature extends Feature<NoneFeatureConfiguration> {
    private static final int R = 8;
    private static final int HEIGHT = 8;
    private static final Map<String, Block[]> PALETTES = new HashMap<>();

    static {
        PALETTES.put("plains", new Block[] { Blocks.STONE_BRICKS, Blocks.STONE_BRICKS, Blocks.CHISELED_STONE_BRICKS });
        PALETTES.put("sunflower_plains", new Block[] { Blocks.STONE_BRICKS, Blocks.STONE_BRICKS, Blocks.CHISELED_STONE_BRICKS });
        PALETTES.put("snowy_plains", new Block[] { Blocks.SPRUCE_PLANKS, Blocks.SNOW_BLOCK, Blocks.PACKED_ICE });
        PALETTES.put("ice_spikes", new Block[] { Blocks.PACKED_ICE, Blocks.BLUE_ICE, Blocks.SNOW_BLOCK });
        PALETTES.put("desert", new Block[] { Blocks.CUT_SANDSTONE, Blocks.SANDSTONE, Blocks.CHISELED_SANDSTONE });
        PALETTES.put("swamp", new Block[] { Blocks.MUD_BRICKS, Blocks.MOSSY_COBBLESTONE, Blocks.OAK_LOG });
        PALETTES.put("mangrove_swamp", new Block[] { Blocks.SPRUCE_PLANKS, Blocks.SNOW_BLOCK, Blocks.SPRUCE_LOG });
        PALETTES.put("forest", new Block[] { Blocks.OAK_PLANKS, Blocks.MOSSY_STONE_BRICKS, Blocks.OAK_LOG });
        PALETTES.put("flower_forest", new Block[] { Blocks.OAK_PLANKS, Blocks.MOSSY_STONE_BRICKS, Blocks.OAK_LOG });
        PALETTES.put("birch_forest", new Block[] { Blocks.BIRCH_PLANKS, Blocks.STONE_BRICKS, Blocks.BIRCH_LOG });
        PALETTES.put("dark_forest", new Block[] { Blocks.DARK_OAK_PLANKS, Blocks.DEEPSLATE_BRICKS, Blocks.DARK_OAK_LOG });
        PALETTES.put("old_growth_birch_forest", new Block[] { Blocks.BIRCH_PLANKS, Blocks.STONE_BRICKS, Blocks.BIRCH_LOG });
        PALETTES.put("old_growth_pine_taiga", new Block[] { Blocks.SPRUCE_PLANKS, Blocks.MOSSY_STONE_BRICKS, Blocks.SPRUCE_LOG });
        PALETTES.put("old_growth_spruce_taiga", new Block[] { Blocks.SPRUCE_PLANKS, Blocks.MOSSY_STONE_BRICKS, Blocks.SPRUCE_LOG });
        PALETTES.put("taiga", new Block[] { Blocks.SPRUCE_PLANKS, Blocks.MOSSY_STONE_BRICKS, Blocks.SPRUCE_LOG });
        PALETTES.put("snowy_taiga", new Block[] { Blocks.SPRUCE_PLANKS, Blocks.SNOW_BLOCK, Blocks.PACKED_ICE });
        PALETTES.put("savanna", new Block[] { Blocks.ACACIA_PLANKS, Blocks.ORANGE_TERRACOTTA, Blocks.ACACIA_LOG });
        PALETTES.put("savanna_plateau", new Block[] { Blocks.ACACIA_PLANKS, Blocks.ORANGE_TERRACOTTA, Blocks.ACACIA_LOG });
        PALETTES.put("windswept_hills", new Block[] { Blocks.COBBLESTONE, Blocks.STONE_BRICKS, Blocks.COBBLED_DEEPSLATE });
        PALETTES.put("windswept_gravelly_hills", new Block[] { Blocks.COBBLESTONE, Blocks.STONE_BRICKS, Blocks.COBBLED_DEEPSLATE });
        PALETTES.put("windswept_forest", new Block[] { Blocks.OAK_PLANKS, Blocks.MOSSY_STONE_BRICKS, Blocks.OAK_LOG });
        PALETTES.put("windswept_savanna", new Block[] { Blocks.ACACIA_PLANKS, Blocks.ORANGE_TERRACOTTA, Blocks.ACACIA_LOG });
        PALETTES.put("jungle", new Block[] { Blocks.MOSSY_STONE_BRICKS, Blocks.MOSSY_COBBLESTONE, Blocks.JUNGLE_LOG });
        PALETTES.put("sparse_jungle", new Block[] { Blocks.MOSSY_STONE_BRICKS, Blocks.MOSSY_COBBLESTONE, Blocks.JUNGLE_LOG });
        PALETTES.put("bamboo_jungle", new Block[] { Blocks.BAMBOO_MOSAIC, Blocks.BAMBOO_PLANKS, Blocks.BAMBOO_BLOCK });
        PALETTES.put("badlands", new Block[] { Blocks.TERRACOTTA, Blocks.RED_TERRACOTTA, Blocks.CUT_RED_SANDSTONE });
        PALETTES.put("eroded_badlands", new Block[] { Blocks.TERRACOTTA, Blocks.RED_TERRACOTTA, Blocks.CUT_RED_SANDSTONE });
        PALETTES.put("wooded_badlands", new Block[] { Blocks.TERRACOTTA, Blocks.RED_TERRACOTTA, Blocks.CUT_RED_SANDSTONE });
        PALETTES.put("meadow", new Block[] { Blocks.STONE_BRICKS, Blocks.STONE_BRICKS, Blocks.CHISELED_STONE_BRICKS });
        PALETTES.put("cherry_grove", new Block[] { Blocks.SPRUCE_PLANKS, Blocks.SNOW_BLOCK, Blocks.SPRUCE_LOG });
        PALETTES.put("grove", new Block[] { Blocks.SPRUCE_PLANKS, Blocks.SNOW_BLOCK, Blocks.SPRUCE_LOG });
        PALETTES.put("snowy_slopes", new Block[] { Blocks.SPRUCE_PLANKS, Blocks.SNOW_BLOCK, Blocks.PACKED_ICE });
        PALETTES.put("frozen_peaks", new Block[] { Blocks.PACKED_ICE, Blocks.BLUE_ICE, Blocks.SNOW_BLOCK });
        PALETTES.put("jagged_peaks", new Block[] { Blocks.POLISHED_DIORITE, Blocks.STONE_BRICKS, Blocks.PACKED_ICE });
        PALETTES.put("stony_peaks", new Block[] { Blocks.POLISHED_ANDESITE, Blocks.STONE_BRICKS, Blocks.CHISELED_STONE_BRICKS });
        PALETTES.put("river", new Block[] { Blocks.PRISMARINE_BRICKS, Blocks.PRISMARINE, Blocks.MOSSY_COBBLESTONE });
        PALETTES.put("frozen_river", new Block[] { Blocks.PACKED_ICE, Blocks.BLUE_ICE, Blocks.SNOW_BLOCK });
        PALETTES.put("beach", new Block[] { Blocks.SMOOTH_SANDSTONE, Blocks.OAK_PLANKS, Blocks.OAK_LOG });
        PALETTES.put("snowy_beach", new Block[] { Blocks.SPRUCE_PLANKS, Blocks.SNOW_BLOCK, Blocks.PACKED_ICE });
        PALETTES.put("stony_shore", new Block[] { Blocks.POLISHED_ANDESITE, Blocks.STONE_BRICKS, Blocks.CHISELED_STONE_BRICKS });
        PALETTES.put("warm_ocean", new Block[] { Blocks.PRISMARINE_BRICKS, Blocks.DARK_PRISMARINE, Blocks.SEA_LANTERN });
        PALETTES.put("lukewarm_ocean", new Block[] { Blocks.PRISMARINE_BRICKS, Blocks.DARK_PRISMARINE, Blocks.SEA_LANTERN });
        PALETTES.put("deep_lukewarm_ocean", new Block[] { Blocks.PRISMARINE_BRICKS, Blocks.DARK_PRISMARINE, Blocks.SEA_LANTERN });
        PALETTES.put("ocean", new Block[] { Blocks.PRISMARINE_BRICKS, Blocks.DARK_PRISMARINE, Blocks.SEA_LANTERN });
        PALETTES.put("deep_ocean", new Block[] { Blocks.PRISMARINE_BRICKS, Blocks.DARK_PRISMARINE, Blocks.SEA_LANTERN });
        PALETTES.put("cold_ocean", new Block[] { Blocks.PRISMARINE_BRICKS, Blocks.DARK_PRISMARINE, Blocks.SEA_LANTERN });
        PALETTES.put("deep_cold_ocean", new Block[] { Blocks.PRISMARINE_BRICKS, Blocks.DARK_PRISMARINE, Blocks.SEA_LANTERN });
        PALETTES.put("frozen_ocean", new Block[] { Blocks.PACKED_ICE, Blocks.BLUE_ICE, Blocks.SNOW_BLOCK });
        PALETTES.put("deep_frozen_ocean", new Block[] { Blocks.PACKED_ICE, Blocks.BLUE_ICE, Blocks.SNOW_BLOCK });
        PALETTES.put("mushroom_fields", new Block[] { Blocks.MYCELIUM, Blocks.MUSHROOM_STEM, Blocks.RED_MUSHROOM_BLOCK });
        PALETTES.put("dripstone_caves", new Block[] { Blocks.POLISHED_ANDESITE, Blocks.DRIPSTONE_BLOCK, Blocks.CALCITE });
        PALETTES.put("lush_caves", new Block[] { Blocks.MOSS_BLOCK, Blocks.MOSSY_STONE_BRICKS, Blocks.OAK_LOG });
        PALETTES.put("deep_dark", new Block[] { Blocks.DEEPSLATE_TILES, Blocks.DEEPSLATE_BRICKS, Blocks.SCULK });
        PALETTES.put("nether_wastes", new Block[] { Blocks.NETHER_BRICKS, Blocks.RED_NETHER_BRICKS, Blocks.MAGMA_BLOCK });
        PALETTES.put("warped_forest", new Block[] { Blocks.POLISHED_BLACKSTONE, Blocks.WARPED_PLANKS, Blocks.WARPED_STEM });
        PALETTES.put("crimson_forest", new Block[] { Blocks.POLISHED_BLACKSTONE, Blocks.CRIMSON_PLANKS, Blocks.CRIMSON_STEM });
        PALETTES.put("soul_sand_valley", new Block[] { Blocks.SOUL_SOIL, Blocks.POLISHED_BLACKSTONE_BRICKS, Blocks.BONE_BLOCK });
        PALETTES.put("basalt_deltas", new Block[] { Blocks.BLACKSTONE, Blocks.POLISHED_BASALT, Blocks.MAGMA_BLOCK });
        PALETTES.put("the_end", new Block[] { Blocks.END_STONE_BRICKS, Blocks.PURPUR_BLOCK, Blocks.PURPUR_PILLAR });
        PALETTES.put("end_highlands", new Block[] { Blocks.END_STONE_BRICKS, Blocks.PURPUR_BLOCK, Blocks.PURPUR_PILLAR });
        PALETTES.put("end_midlands", new Block[] { Blocks.END_STONE_BRICKS, Blocks.PURPUR_BLOCK, Blocks.PURPUR_PILLAR });
        PALETTES.put("small_end_islands", new Block[] { Blocks.END_STONE_BRICKS, Blocks.PURPUR_BLOCK, Blocks.PURPUR_PILLAR });
        PALETTES.put("end_barrens", new Block[] { Blocks.END_STONE_BRICKS, Blocks.PURPUR_BLOCK, Blocks.PURPUR_PILLAR });
        PALETTES.put("the_void", new Block[] { Blocks.OBSIDIAN, Blocks.BLACK_CONCRETE, Blocks.CRYING_OBSIDIAN });
    }

    public DungeonFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        // En el vacío (entre islas del End) no se genera.
        if (origin.getY() < level.getMinBuildHeight() + 5) return false;
        return build(level, origin.below(), context.random());
    }

    /** Construye la mazmorra con el suelo centrado en {@code center}; la puerta mira al sur. */
    public static boolean build(WorldGenLevel level, BlockPos center, RandomSource random) {
        String biome = level.getBiome(center.above()).unwrapKey()
                .filter(key -> key.location().getNamespace().equals("minecraft"))
                .map(key -> key.location().getPath()).orElse(null);
        Block[] palette = biome == null ? null : PALETTES.get(biome);
        if (palette == null) return false;

        BlockState floor = palette[0].defaultBlockState();
        BlockState wall = palette[1].defaultBlockState();
        BlockState accent = palette[2].defaultBlockState();

        for (int x = -R; x <= R; x++) {
            for (int z = -R; z <= R; z++) {
                boolean edge = Math.abs(x) == R || Math.abs(z) == R;
                boolean corner = Math.abs(x) == R && Math.abs(z) == R;
                for (int y = 0; y <= HEIGHT; y++) {
                    BlockState state;
                    if (y == 0) state = (Math.abs(x) == 4 && Math.abs(z) == 4) ? accent : floor;
                    else if (y == HEIGHT) state = wall;
                    else if (z == R && Math.abs(x) <= 1 && y <= 3) state = Blocks.AIR.defaultBlockState();
                    else if (edge) state = corner || y == 4 ? accent : wall;
                    else state = Blocks.AIR.defaultBlockState();
                    level.setBlock(center.offset(x, y, z), state, 2);
                }
                // almenas
                if (edge && (x + z) % 2 == 0) level.setBlock(center.offset(x, HEIGHT + 1, z), accent, 2);
            }
        }

        for (int x : new int[] { -5, 5 }) {
            for (int z : new int[] { -5, 5 }) {
                level.setBlock(center.offset(x, HEIGHT - 1, z), Blocks.SEA_LANTERN.defaultBlockState(), 2);
            }
        }

        for (int x : new int[] { -6, 6 }) {
            BlockPos chest = center.offset(x, 1, -6);
            level.setBlock(chest, Blocks.CHEST.defaultBlockState(), 2);
            RandomizableContainerBlockEntity.setLootTable(level, random, chest, BuiltInLootTables.SIMPLE_DUNGEON);
        }

        level.setBlock(center, JefesBioma.CORE.get().defaultBlockState(), 2);
        if (level.getBlockEntity(center) instanceof DungeonCoreBlockEntity core) core.setBiome(biome);
        return true;
    }
}
