package com.jefesbioma;

import java.util.HashMap;
import java.util.Map;

/** Tipo de criatura y tamaño de cada jefe. */
public final class BossForms {
    public record Form(float width, float height) { }

    public static final float SCALE = 0.85F;
    public static final Map<String, Form> FORMS = new HashMap<>();
    private static final Map<String, String> BIOMES = new HashMap<>();

    static {
        FORMS.put("TREANT", new Form(0.6694F, 2.125F));
        FORMS.put("MUMMY", new Form(0.8181F, 1.8062F));
        FORMS.put("CRYSTAL", new Form(0.9669F, 1.8594F));
        FORMS.put("DEMON", new Form(0.6694F, 2.125F));
        FORMS.put("DRAGON", new Form(0.9669F, 1.5938F));
        FORMS.put("KRAKEN", new Form(1.0413F, 1.8062F));
        FORMS.put("SERPENT", new Form(0.6694F, 2.2312F));
        FORMS.put("SPIDER", new Form(1.1156F, 1.1687F));
        FORMS.put("WOLF", new Form(0.7437F, 1.4875F));
        FORMS.put("SCARECROW", new Form(0.7437F, 2.125F));
        BIOMES.put("plains", "SCARECROW");
        BIOMES.put("sunflower_plains", "SCARECROW");
        BIOMES.put("snowy_plains", "SCARECROW");
        BIOMES.put("ice_spikes", "CRYSTAL");
        BIOMES.put("desert", "MUMMY");
        BIOMES.put("swamp", "SPIDER");
        BIOMES.put("mangrove_swamp", "TREANT");
        BIOMES.put("forest", "TREANT");
        BIOMES.put("flower_forest", "TREANT");
        BIOMES.put("birch_forest", "TREANT");
        BIOMES.put("dark_forest", "TREANT");
        BIOMES.put("old_growth_birch_forest", "TREANT");
        BIOMES.put("old_growth_pine_taiga", "WOLF");
        BIOMES.put("old_growth_spruce_taiga", "TREANT");
        BIOMES.put("taiga", "WOLF");
        BIOMES.put("snowy_taiga", "WOLF");
        BIOMES.put("savanna", "WOLF");
        BIOMES.put("savanna_plateau", "MUMMY");
        BIOMES.put("windswept_hills", "CRYSTAL");
        BIOMES.put("windswept_gravelly_hills", "CRYSTAL");
        BIOMES.put("windswept_forest", "TREANT");
        BIOMES.put("windswept_savanna", "SCARECROW");
        BIOMES.put("jungle", "SERPENT");
        BIOMES.put("sparse_jungle", "SERPENT");
        BIOMES.put("bamboo_jungle", "SERPENT");
        BIOMES.put("badlands", "MUMMY");
        BIOMES.put("eroded_badlands", "MUMMY");
        BIOMES.put("wooded_badlands", "MUMMY");
        BIOMES.put("meadow", "SCARECROW");
        BIOMES.put("cherry_grove", "TREANT");
        BIOMES.put("grove", "WOLF");
        BIOMES.put("snowy_slopes", "CRYSTAL");
        BIOMES.put("frozen_peaks", "CRYSTAL");
        BIOMES.put("jagged_peaks", "CRYSTAL");
        BIOMES.put("stony_peaks", "CRYSTAL");
        BIOMES.put("river", "SERPENT");
        BIOMES.put("frozen_river", "SERPENT");
        BIOMES.put("beach", "MUMMY");
        BIOMES.put("snowy_beach", "WOLF");
        BIOMES.put("stony_shore", "CRYSTAL");
        BIOMES.put("warm_ocean", "KRAKEN");
        BIOMES.put("lukewarm_ocean", "KRAKEN");
        BIOMES.put("deep_lukewarm_ocean", "KRAKEN");
        BIOMES.put("ocean", "KRAKEN");
        BIOMES.put("deep_ocean", "KRAKEN");
        BIOMES.put("cold_ocean", "KRAKEN");
        BIOMES.put("deep_cold_ocean", "KRAKEN");
        BIOMES.put("frozen_ocean", "CRYSTAL");
        BIOMES.put("deep_frozen_ocean", "KRAKEN");
        BIOMES.put("mushroom_fields", "SPIDER");
        BIOMES.put("dripstone_caves", "MUMMY");
        BIOMES.put("lush_caves", "TREANT");
        BIOMES.put("deep_dark", "CRYSTAL");
        BIOMES.put("nether_wastes", "DEMON");
        BIOMES.put("warped_forest", "TREANT");
        BIOMES.put("crimson_forest", "DEMON");
        BIOMES.put("soul_sand_valley", "MUMMY");
        BIOMES.put("basalt_deltas", "DEMON");
        BIOMES.put("the_end", "DRAGON");
        BIOMES.put("end_highlands", "DRAGON");
        BIOMES.put("end_midlands", "DRAGON");
        BIOMES.put("small_end_islands", "DRAGON");
        BIOMES.put("end_barrens", "DRAGON");
        BIOMES.put("the_void", "DEMON");
    }

    public static String of(String biome) {
        return BIOMES.get(biome);
    }
}
