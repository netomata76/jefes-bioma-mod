package com.jefesbioma.client;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** Piezas 3D de cada jefe según su bioma. */
public final class BossShapes {
    public static final String[] NAMES = { "HORNS", "ANTLERS", "LEAVES", "FLOWER", "ICE", "PHARAOH", "WITCH", "MUSHROOM", "ROCK", "BEAST", "MANE", "TENTACLES", "FINS", "WINGS", "CROWN", "SHELL", "CONICAL", "HAT", "SPIKES", "HALO" };
    public static final Map<String, String> THEMES = new HashMap<>();

    static {
        THEMES.put("plains", "HORNS");
        THEMES.put("sunflower_plains", "FLOWER");
        THEMES.put("snowy_plains", "ICE");
        THEMES.put("ice_spikes", "ICE");
        THEMES.put("desert", "PHARAOH");
        THEMES.put("swamp", "WITCH");
        THEMES.put("mangrove_swamp", "LEAVES");
        THEMES.put("forest", "ANTLERS");
        THEMES.put("flower_forest", "FLOWER");
        THEMES.put("birch_forest", "ANTLERS");
        THEMES.put("dark_forest", "CROWN");
        THEMES.put("old_growth_birch_forest", "LEAVES");
        THEMES.put("old_growth_pine_taiga", "BEAST");
        THEMES.put("old_growth_spruce_taiga", "LEAVES");
        THEMES.put("taiga", "BEAST");
        THEMES.put("snowy_taiga", "BEAST");
        THEMES.put("savanna", "MANE");
        THEMES.put("savanna_plateau", "HORNS");
        THEMES.put("windswept_hills", "HALO");
        THEMES.put("windswept_gravelly_hills", "ROCK");
        THEMES.put("windswept_forest", "LEAVES");
        THEMES.put("windswept_savanna", "WINGS");
        THEMES.put("jungle", "BEAST");
        THEMES.put("sparse_jungle", "BEAST");
        THEMES.put("bamboo_jungle", "CONICAL");
        THEMES.put("badlands", "HORNS");
        THEMES.put("eroded_badlands", "ROCK");
        THEMES.put("wooded_badlands", "HAT");
        THEMES.put("meadow", "HALO");
        THEMES.put("cherry_grove", "CONICAL");
        THEMES.put("grove", "HORNS");
        THEMES.put("snowy_slopes", "ROCK");
        THEMES.put("frozen_peaks", "WINGS");
        THEMES.put("jagged_peaks", "SPIKES");
        THEMES.put("stony_peaks", "CROWN");
        THEMES.put("river", "FINS");
        THEMES.put("frozen_river", "FINS");
        THEMES.put("beach", "HAT");
        THEMES.put("snowy_beach", "HORNS");
        THEMES.put("stony_shore", "SHELL");
        THEMES.put("warm_ocean", "FINS");
        THEMES.put("lukewarm_ocean", "CROWN");
        THEMES.put("deep_lukewarm_ocean", "FINS");
        THEMES.put("ocean", "CROWN");
        THEMES.put("deep_ocean", "TENTACLES");
        THEMES.put("cold_ocean", "FINS");
        THEMES.put("deep_cold_ocean", "SPIKES");
        THEMES.put("frozen_ocean", "CROWN");
        THEMES.put("deep_frozen_ocean", "TENTACLES");
        THEMES.put("mushroom_fields", "MUSHROOM");
        THEMES.put("dripstone_caves", "SPIKES");
        THEMES.put("lush_caves", "LEAVES");
        THEMES.put("deep_dark", "ANTLERS");
        THEMES.put("nether_wastes", "HORNS");
        THEMES.put("warped_forest", "MUSHROOM");
        THEMES.put("crimson_forest", "HORNS");
        THEMES.put("soul_sand_valley", "HAT");
        THEMES.put("basalt_deltas", "ROCK");
        THEMES.put("the_end", "WINGS");
        THEMES.put("end_highlands", "HALO");
        THEMES.put("end_midlands", "SHELL");
        THEMES.put("small_end_islands", "SPIKES");
        THEMES.put("end_barrens", "TENTACLES");
        THEMES.put("the_void", "CROWN");
    }

    public static LayerDefinition create(String shape) {
        MeshDefinition mesh = HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F);
        PartDefinition root = mesh.getRoot();
        switch (shape) {
            case "HORNS" -> horns(root);
            case "ANTLERS" -> antlers(root);
            case "LEAVES" -> leaves(root);
            case "FLOWER" -> flower(root);
            case "ICE" -> ice(root);
            case "PHARAOH" -> pharaoh(root);
            case "WITCH" -> witch(root);
            case "MUSHROOM" -> mushroom(root);
            case "ROCK" -> rock(root);
            case "BEAST" -> beast(root);
            case "MANE" -> mane(root);
            case "TENTACLES" -> tentacles(root);
            case "FINS" -> fins(root);
            case "WINGS" -> wings(root);
            case "CROWN" -> crown(root);
            case "SHELL" -> shell(root);
            case "CONICAL" -> conical(root);
            case "HAT" -> hat(root);
            case "SPIKES" -> spikes(root);
            case "HALO" -> halo(root);
            default -> { }
        }
        return LayerDefinition.create(mesh, 64, 128);
    }

    private static void horns(PartDefinition root) {
        root.getChild("head").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 64).addBox(4.0F, -9.0F, -1.0F, 4.0F, 2.0F, 2.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(0, 64).addBox(-8.0F, -9.0F, -1.0F, 4.0F, 2.0F, 2.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(32, 64).addBox(6.0F, -13.0F, -1.0F, 2.0F, 4.0F, 2.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(32, 64).addBox(-8.0F, -13.0F, -1.0F, 2.0F, 4.0F, 2.0F), PartPose.ZERO);
    }

    private static void antlers(PartDefinition root) {
        root.getChild("head").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 64).addBox(0.0F, -7.0F, -1.0F, 1.0F, 7.0F, 1.0F), PartPose.offsetAndRotation(2.0F, -8.0F, 0.0F, 0.0F, 0.0F, 0.1745F));
        root.getChild("head").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(0, 64).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 7.0F, 1.0F), PartPose.offsetAndRotation(-2.0F, -8.0F, 0.0F, 0.0F, 0.0F, -0.1745F));
        root.getChild("head").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(0, 64).addBox(0.0F, -0.5F, -1.0F, 5.0F, 1.0F, 1.0F), PartPose.offsetAndRotation(3.0F, -12.5F, 0.0F, 0.0F, 0.0F, -0.2618F));
        root.getChild("head").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(0, 64).addBox(-5.0F, -0.5F, -1.0F, 5.0F, 1.0F, 1.0F), PartPose.offsetAndRotation(-3.0F, -12.5F, 0.0F, 0.0F, 0.0F, 0.2618F));
        root.getChild("head").addOrReplaceChild("deco4", CubeListBuilder.create().texOffs(32, 64).addBox(6.0F, -17.0F, -1.0F, 1.0F, 4.0F, 1.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco5", CubeListBuilder.create().texOffs(32, 64).addBox(-7.0F, -17.0F, -1.0F, 1.0F, 4.0F, 1.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco6", CubeListBuilder.create().texOffs(32, 64).addBox(0.0F, -0.5F, -1.0F, 3.0F, 1.0F, 1.0F), PartPose.offsetAndRotation(3.0F, -15.5F, 0.0F, 0.0F, 0.0F, 0.3491F));
        root.getChild("head").addOrReplaceChild("deco7", CubeListBuilder.create().texOffs(32, 64).addBox(-3.0F, -0.5F, -1.0F, 3.0F, 1.0F, 1.0F), PartPose.offsetAndRotation(-3.0F, -15.5F, 0.0F, 0.0F, 0.0F, -0.3491F));
    }

    private static void leaves(PartDefinition root) {
        root.getChild("head").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 96).addBox(-5.0F, -11.0F, -5.0F, 10.0F, 4.0F, 10.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(0, 64).addBox(-3.0F, -13.0F, -3.0F, 6.0F, 2.0F, 6.0F), PartPose.ZERO);
        root.getChild("right_arm").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(0, 64).addBox(-4.0F, -4.0F, -3.0F, 6.0F, 4.0F, 6.0F), PartPose.ZERO);
        root.getChild("left_arm").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(0, 64).addBox(-2.0F, -4.0F, -3.0F, 6.0F, 4.0F, 6.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco4", CubeListBuilder.create().texOffs(32, 64).addBox(-6.0F, -8.0F, -2.0F, 2.0F, 5.0F, 4.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco5", CubeListBuilder.create().texOffs(32, 64).addBox(4.0F, -8.0F, -2.0F, 2.0F, 5.0F, 4.0F), PartPose.ZERO);
    }

    private static void flower(PartDefinition root) {
        root.getChild("head").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 64).addBox(-2.0F, -16.0F, 1.0F, 4.0F, 4.0F, 1.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(0, 64).addBox(-2.0F, -4.0F, 1.0F, 4.0F, 4.0F, 1.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(0, 64).addBox(5.0F, -11.0F, 1.0F, 4.0F, 4.0F, 1.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(0, 64).addBox(-9.0F, -11.0F, 1.0F, 4.0F, 4.0F, 1.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco4", CubeListBuilder.create().texOffs(0, 64).addBox(5.0F, -6.0F, 1.0F, 4.0F, 4.0F, 1.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco5", CubeListBuilder.create().texOffs(0, 64).addBox(-9.0F, -6.0F, 1.0F, 4.0F, 4.0F, 1.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco6", CubeListBuilder.create().texOffs(32, 64).addBox(-6.0F, -13.0F, 2.0F, 12.0F, 12.0F, 1.0F), PartPose.ZERO);
        root.getChild("right_arm").addOrReplaceChild("deco7", CubeListBuilder.create().texOffs(0, 64).addBox(-3.0F, -3.0F, -3.0F, 4.0F, 2.0F, 6.0F), PartPose.ZERO);
        root.getChild("left_arm").addOrReplaceChild("deco8", CubeListBuilder.create().texOffs(0, 64).addBox(-1.0F, -3.0F, -3.0F, 4.0F, 2.0F, 6.0F), PartPose.ZERO);
    }

    private static void ice(PartDefinition root) {
        root.getChild("head").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 64).addBox(-1.0F, -15.0F, -1.0F, 2.0F, 7.0F, 2.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(32, 64).addBox(0.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F), PartPose.offsetAndRotation(2.0F, -8.0F, 0.0F, 0.0F, 0.0F, 0.3142F));
        root.getChild("head").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(32, 64).addBox(-2.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F), PartPose.offsetAndRotation(-2.0F, -8.0F, 0.0F, 0.0F, 0.0F, -0.3142F));
        root.getChild("head").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(0, 64).addBox(0.0F, -4.0F, -1.0F, 2.0F, 4.0F, 2.0F), PartPose.offsetAndRotation(4.0F, -7.0F, 0.0F, 0.0F, 0.0F, 0.6109F));
        root.getChild("head").addOrReplaceChild("deco4", CubeListBuilder.create().texOffs(0, 64).addBox(-2.0F, -4.0F, -1.0F, 2.0F, 4.0F, 2.0F), PartPose.offsetAndRotation(-4.0F, -7.0F, 0.0F, 0.0F, 0.0F, -0.6109F));
        root.getChild("right_arm").addOrReplaceChild("deco5", CubeListBuilder.create().texOffs(0, 64).addBox(-4.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F), PartPose.ZERO);
        root.getChild("left_arm").addOrReplaceChild("deco6", CubeListBuilder.create().texOffs(0, 64).addBox(2.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F), PartPose.ZERO);
        root.getChild("right_arm").addOrReplaceChild("deco7", CubeListBuilder.create().texOffs(32, 64).addBox(-1.0F, -5.0F, 0.0F, 2.0F, 4.0F, 2.0F), PartPose.ZERO);
        root.getChild("left_arm").addOrReplaceChild("deco8", CubeListBuilder.create().texOffs(32, 64).addBox(-1.0F, -5.0F, 0.0F, 2.0F, 4.0F, 2.0F), PartPose.ZERO);
    }

    private static void pharaoh(PartDefinition root) {
        root.getChild("head").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 96).addBox(-5.0F, -10.0F, -4.0F, 10.0F, 3.0F, 9.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(0, 64).addBox(4.0F, -7.0F, -3.0F, 3.0F, 10.0F, 4.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(0, 64).addBox(-7.0F, -7.0F, -3.0F, 3.0F, 10.0F, 4.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(32, 64).addBox(4.0F, -5.0F, -4.0F, 3.0F, 1.0F, 1.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco4", CubeListBuilder.create().texOffs(32, 64).addBox(-7.0F, -5.0F, -4.0F, 3.0F, 1.0F, 1.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco5", CubeListBuilder.create().texOffs(32, 64).addBox(4.0F, -2.0F, -4.0F, 3.0F, 1.0F, 1.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco6", CubeListBuilder.create().texOffs(32, 64).addBox(-7.0F, -2.0F, -4.0F, 3.0F, 1.0F, 1.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco7", CubeListBuilder.create().texOffs(32, 64).addBox(-1.0F, -13.0F, -5.0F, 2.0F, 4.0F, 2.0F), PartPose.ZERO);
        root.getChild("body").addOrReplaceChild("deco8", CubeListBuilder.create().texOffs(32, 64).addBox(-5.0F, 0.0F, -3.0F, 10.0F, 3.0F, 1.0F), PartPose.ZERO);
    }

    private static void witch(PartDefinition root) {
        root.getChild("head").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 96).addBox(-7.0F, -9.0F, -7.0F, 14.0F, 1.0F, 14.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(0, 64).addBox(-4.0F, -13.0F, -4.0F, 8.0F, 4.0F, 8.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(32, 64).addBox(-3.0F, -9.5F, -4.2F, 6.0F, 1.0F, 1.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(0, 64).addBox(0.0F, -2.0F, -2.0F, 5.0F, 4.0F, 5.0F), PartPose.offsetAndRotation(-2.0F, -15.0F, 0.0F, 0.0F, 0.0F, 0.1745F));
        root.getChild("head").addOrReplaceChild("deco4", CubeListBuilder.create().texOffs(0, 64).addBox(0.0F, -1.5F, -1.0F, 3.0F, 3.0F, 3.0F), PartPose.offsetAndRotation(0.0F, -18.5F, 0.0F, 0.0F, 0.0F, 0.4887F));
    }

    private static void mushroom(PartDefinition root) {
        root.getChild("head").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 96).addBox(-7.0F, -12.0F, -7.0F, 14.0F, 4.0F, 14.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(0, 96).addBox(-5.0F, -15.0F, -5.0F, 10.0F, 3.0F, 10.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(32, 64).addBox(2.0F, -16.0F, -3.0F, 3.0F, 1.0F, 3.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(32, 64).addBox(-5.0F, -16.0F, -3.0F, 3.0F, 1.0F, 3.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco4", CubeListBuilder.create().texOffs(32, 64).addBox(4.0F, -12.0F, -7.2F, 2.0F, 2.0F, 1.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco5", CubeListBuilder.create().texOffs(32, 64).addBox(-6.0F, -12.0F, -7.2F, 2.0F, 2.0F, 1.0F), PartPose.ZERO);
        root.getChild("right_arm").addOrReplaceChild("deco6", CubeListBuilder.create().texOffs(0, 64).addBox(-4.0F, -4.0F, -3.0F, 5.0F, 2.0F, 6.0F), PartPose.ZERO);
        root.getChild("left_arm").addOrReplaceChild("deco7", CubeListBuilder.create().texOffs(0, 64).addBox(-1.0F, -4.0F, -3.0F, 5.0F, 2.0F, 6.0F), PartPose.ZERO);
        root.getChild("right_arm").addOrReplaceChild("deco8", CubeListBuilder.create().texOffs(32, 64).addBox(-2.0F, -6.0F, -1.0F, 2.0F, 2.0F, 2.0F), PartPose.ZERO);
        root.getChild("left_arm").addOrReplaceChild("deco9", CubeListBuilder.create().texOffs(32, 64).addBox(0.0F, -6.0F, -1.0F, 2.0F, 2.0F, 2.0F), PartPose.ZERO);
    }

    private static void rock(PartDefinition root) {
        root.getChild("right_arm").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 64).addBox(-6.0F, -6.0F, -4.0F, 8.0F, 7.0F, 8.0F), PartPose.ZERO);
        root.getChild("left_arm").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(0, 64).addBox(-2.0F, -6.0F, -4.0F, 8.0F, 7.0F, 8.0F), PartPose.ZERO);
        root.getChild("right_arm").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(32, 64).addBox(-4.0F, -9.0F, -2.0F, 3.0F, 3.0F, 4.0F), PartPose.ZERO);
        root.getChild("left_arm").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(32, 64).addBox(1.0F, -9.0F, -2.0F, 3.0F, 3.0F, 4.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco4", CubeListBuilder.create().texOffs(0, 64).addBox(-3.0F, -11.0F, -3.0F, 6.0F, 3.0F, 6.0F), PartPose.ZERO);
        root.getChild("body").addOrReplaceChild("deco5", CubeListBuilder.create().texOffs(32, 64).addBox(-5.0F, 1.0F, -3.0F, 10.0F, 5.0F, 1.0F), PartPose.ZERO);
    }

    private static void beast(PartDefinition root) {
        root.getChild("head").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 64).addBox(2.0F, -11.0F, -2.0F, 3.0F, 3.0F, 2.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(0, 64).addBox(-5.0F, -11.0F, -2.0F, 3.0F, 3.0F, 2.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(32, 64).addBox(-2.0F, -3.0F, -6.0F, 4.0F, 3.0F, 2.0F), PartPose.ZERO);
        root.getChild("body").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(0, 64).addBox(-1.0F, 9.0F, 2.0F, 2.0F, 2.0F, 7.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco4", CubeListBuilder.create().texOffs(0, 64).addBox(-5.0F, -5.0F, -3.0F, 1.0F, 5.0F, 5.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco5", CubeListBuilder.create().texOffs(0, 64).addBox(4.0F, -5.0F, -3.0F, 1.0F, 5.0F, 5.0F), PartPose.ZERO);
    }

    private static void mane(PartDefinition root) {
        root.getChild("head").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 96).addBox(-6.0F, -11.0F, -1.0F, 12.0F, 13.0F, 3.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(32, 64).addBox(3.0F, -11.0F, -2.0F, 3.0F, 3.0F, 2.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(32, 64).addBox(-6.0F, -11.0F, -2.0F, 3.0F, 3.0F, 2.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(32, 64).addBox(-2.0F, -3.0F, -6.0F, 4.0F, 3.0F, 2.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco4", CubeListBuilder.create().texOffs(0, 64).addBox(-5.0F, -10.0F, -4.0F, 10.0F, 2.0F, 3.0F), PartPose.ZERO);
        root.getChild("body").addOrReplaceChild("deco5", CubeListBuilder.create().texOffs(0, 64).addBox(-1.0F, 9.0F, 2.0F, 2.0F, 2.0F, 7.0F), PartPose.ZERO);
    }

    private static void tentacles(PartDefinition root) {
        root.getChild("body").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 64).addBox(0.0F, -1.0F, 2.0F, 12.0F, 2.0F, 2.0F), PartPose.offsetAndRotation(3.0F, 2.0F, 0.0F, 0.0F, 0.0F, -0.4363F));
        root.getChild("body").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(0, 64).addBox(-12.0F, -1.0F, 2.0F, 12.0F, 2.0F, 2.0F), PartPose.offsetAndRotation(-3.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.4363F));
        root.getChild("body").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(32, 64).addBox(0.0F, -1.0F, 2.0F, 12.0F, 2.0F, 2.0F), PartPose.offsetAndRotation(3.0F, 7.0F, 0.0F, 0.0F, 0.0F, 0.0873F));
        root.getChild("body").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(32, 64).addBox(-12.0F, -1.0F, 2.0F, 12.0F, 2.0F, 2.0F), PartPose.offsetAndRotation(-3.0F, 7.0F, 0.0F, 0.0F, 0.0F, -0.0873F));
        root.getChild("body").addOrReplaceChild("deco4", CubeListBuilder.create().texOffs(0, 64).addBox(0.0F, -1.0F, 2.0F, 10.0F, 2.0F, 2.0F), PartPose.offsetAndRotation(3.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.6109F));
        root.getChild("body").addOrReplaceChild("deco5", CubeListBuilder.create().texOffs(0, 64).addBox(-10.0F, -1.0F, 2.0F, 10.0F, 2.0F, 2.0F), PartPose.offsetAndRotation(-3.0F, 11.0F, 0.0F, 0.0F, 0.0F, -0.6109F));
        root.getChild("head").addOrReplaceChild("deco6", CubeListBuilder.create().texOffs(0, 96).addBox(-5.0F, -13.0F, -4.0F, 10.0F, 5.0F, 8.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco7", CubeListBuilder.create().texOffs(32, 64).addBox(2.0F, 0.0F, -5.0F, 1.0F, 5.0F, 1.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco8", CubeListBuilder.create().texOffs(32, 64).addBox(-3.0F, 0.0F, -5.0F, 1.0F, 5.0F, 1.0F), PartPose.ZERO);
    }

    private static void fins(PartDefinition root) {
        root.getChild("head").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 64).addBox(-0.5F, -15.0F, -3.0F, 1.0F, 7.0F, 8.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(32, 64).addBox(0.0F, -6.0F, 0.0F, 4.0F, 6.0F, 1.0F), PartPose.offsetAndRotation(4.0F, -2.0F, 0.0F, 0.0F, 0.0F, -0.3491F));
        root.getChild("head").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(32, 64).addBox(-4.0F, -6.0F, 0.0F, 4.0F, 6.0F, 1.0F), PartPose.offsetAndRotation(-4.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.3491F));
        root.getChild("body").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(0, 64).addBox(-0.5F, 1.0F, 2.0F, 1.0F, 10.0F, 5.0F), PartPose.ZERO);
        root.getChild("right_arm").addOrReplaceChild("deco4", CubeListBuilder.create().texOffs(32, 64).addBox(-5.0F, 1.0F, -0.5F, 2.0F, 6.0F, 1.0F), PartPose.ZERO);
        root.getChild("left_arm").addOrReplaceChild("deco5", CubeListBuilder.create().texOffs(32, 64).addBox(3.0F, 1.0F, -0.5F, 2.0F, 6.0F, 1.0F), PartPose.ZERO);
    }

    private static void wings(PartDefinition root) {
        root.getChild("body").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 64).addBox(0.0F, -2.0F, 3.0F, 12.0F, 4.0F, 1.0F), PartPose.offsetAndRotation(4.0F, -3.0F, 0.0F, 0.0F, 0.0F, -0.4363F));
        root.getChild("body").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(0, 64).addBox(-12.0F, -2.0F, 3.0F, 12.0F, 4.0F, 1.0F), PartPose.offsetAndRotation(-4.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.4363F));
        root.getChild("body").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(32, 64).addBox(0.0F, -3.0F, 3.0F, 10.0F, 6.0F, 1.0F), PartPose.offsetAndRotation(5.0F, 2.0F, 0.0F, 0.0F, 0.0F, -0.1745F));
        root.getChild("body").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(32, 64).addBox(-10.0F, -3.0F, 3.0F, 10.0F, 6.0F, 1.0F), PartPose.offsetAndRotation(-5.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.1745F));
        root.getChild("head").addOrReplaceChild("deco4", CubeListBuilder.create().texOffs(0, 64).addBox(0.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F), PartPose.offsetAndRotation(2.0F, -7.0F, 0.0F, 0.0F, 0.0F, 0.384F));
        root.getChild("head").addOrReplaceChild("deco5", CubeListBuilder.create().texOffs(0, 64).addBox(-2.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F), PartPose.offsetAndRotation(-2.0F, -7.0F, 0.0F, 0.0F, 0.0F, -0.384F));
        root.getChild("body").addOrReplaceChild("deco6", CubeListBuilder.create().texOffs(0, 64).addBox(-1.0F, 9.0F, 2.0F, 2.0F, 2.0F, 8.0F), PartPose.ZERO);
    }

    private static void crown(PartDefinition root) {
        root.getChild("head").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 96).addBox(-4.5F, -10.0F, -4.5F, 9.0F, 2.0F, 9.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(0, 64).addBox(3.0F, -13.0F, -4.6F, 2.0F, 3.0F, 1.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(0, 64).addBox(-5.0F, -13.0F, -4.6F, 2.0F, 3.0F, 1.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(32, 64).addBox(-1.0F, -14.0F, -4.6F, 2.0F, 4.0F, 1.0F), PartPose.ZERO);
        root.getChild("body").addOrReplaceChild("deco4", CubeListBuilder.create().texOffs(32, 64).addBox(-6.0F, 0.0F, 2.0F, 12.0F, 18.0F, 1.0F), PartPose.ZERO);
        root.getChild("right_arm").addOrReplaceChild("deco5", CubeListBuilder.create().texOffs(0, 64).addBox(-4.0F, -4.0F, -3.0F, 6.0F, 3.0F, 6.0F), PartPose.ZERO);
        root.getChild("left_arm").addOrReplaceChild("deco6", CubeListBuilder.create().texOffs(0, 64).addBox(-2.0F, -4.0F, -3.0F, 6.0F, 3.0F, 6.0F), PartPose.ZERO);
    }

    private static void shell(PartDefinition root) {
        root.getChild("body").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 96).addBox(-7.0F, -2.0F, 2.0F, 14.0F, 13.0F, 5.0F), PartPose.ZERO);
        root.getChild("body").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(32, 64).addBox(-4.0F, 1.0F, 7.0F, 8.0F, 7.0F, 2.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(0, 64).addBox(0.0F, -4.0F, -4.0F, 1.0F, 4.0F, 1.0F), PartPose.offsetAndRotation(2.0F, -8.0F, 0.0F, 0.0F, 0.0F, 0.2094F));
        root.getChild("head").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(0, 64).addBox(-1.0F, -4.0F, -4.0F, 1.0F, 4.0F, 1.0F), PartPose.offsetAndRotation(-2.0F, -8.0F, 0.0F, 0.0F, 0.0F, -0.2094F));
        root.getChild("head").addOrReplaceChild("deco4", CubeListBuilder.create().texOffs(32, 64).addBox(2.0F, -14.0F, -4.5F, 2.0F, 2.0F, 2.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco5", CubeListBuilder.create().texOffs(32, 64).addBox(-4.0F, -14.0F, -4.5F, 2.0F, 2.0F, 2.0F), PartPose.ZERO);
        root.getChild("right_arm").addOrReplaceChild("deco6", CubeListBuilder.create().texOffs(0, 64).addBox(-7.0F, 4.0F, -3.0F, 5.0F, 6.0F, 6.0F), PartPose.ZERO);
        root.getChild("left_arm").addOrReplaceChild("deco7", CubeListBuilder.create().texOffs(0, 64).addBox(2.0F, 4.0F, -3.0F, 5.0F, 6.0F, 6.0F), PartPose.ZERO);
    }

    private static void conical(PartDefinition root) {
        root.getChild("head").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 96).addBox(-8.0F, -9.0F, -8.0F, 16.0F, 1.0F, 16.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(0, 96).addBox(-5.0F, -11.0F, -5.0F, 10.0F, 2.0F, 10.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(32, 64).addBox(-2.0F, -13.0F, -2.0F, 4.0F, 2.0F, 4.0F), PartPose.ZERO);
        root.getChild("body").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(32, 64).addBox(3.0F, -6.0F, 2.0F, 2.0F, 16.0F, 2.0F), PartPose.ZERO);
        root.getChild("body").addOrReplaceChild("deco4", CubeListBuilder.create().texOffs(0, 64).addBox(-5.0F, -4.0F, 3.0F, 2.0F, 14.0F, 2.0F), PartPose.ZERO);
    }

    private static void hat(PartDefinition root) {
        root.getChild("head").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 96).addBox(-7.0F, -9.0F, -7.0F, 14.0F, 1.0F, 14.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(0, 64).addBox(-4.0F, -13.0F, -4.0F, 8.0F, 4.0F, 8.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(32, 64).addBox(-4.2F, -10.0F, -4.2F, 8.0F, 1.0F, 1.0F), PartPose.ZERO);
        root.getChild("body").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(32, 64).addBox(-5.0F, 0.0F, -2.6F, 10.0F, 2.0F, 1.0F), PartPose.ZERO);
        root.getChild("body").addOrReplaceChild("deco4", CubeListBuilder.create().texOffs(0, 64).addBox(-6.0F, 1.0F, 2.0F, 12.0F, 16.0F, 1.0F), PartPose.ZERO);
    }

    private static void spikes(PartDefinition root) {
        root.getChild("head").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 64).addBox(-1.0F, -14.0F, -1.0F, 2.0F, 6.0F, 2.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(32, 64).addBox(2.0F, -12.0F, 0.0F, 2.0F, 4.0F, 2.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(32, 64).addBox(-4.0F, -12.0F, 0.0F, 2.0F, 4.0F, 2.0F), PartPose.ZERO);
        root.getChild("right_arm").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(0, 64).addBox(-4.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F), PartPose.ZERO);
        root.getChild("left_arm").addOrReplaceChild("deco4", CubeListBuilder.create().texOffs(0, 64).addBox(2.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F), PartPose.ZERO);
        root.getChild("right_arm").addOrReplaceChild("deco5", CubeListBuilder.create().texOffs(32, 64).addBox(-1.0F, -5.0F, 1.0F, 2.0F, 5.0F, 2.0F), PartPose.ZERO);
        root.getChild("left_arm").addOrReplaceChild("deco6", CubeListBuilder.create().texOffs(32, 64).addBox(-1.0F, -5.0F, 1.0F, 2.0F, 5.0F, 2.0F), PartPose.ZERO);
        root.getChild("body").addOrReplaceChild("deco7", CubeListBuilder.create().texOffs(0, 64).addBox(2.0F, -6.0F, 2.0F, 2.0F, 2.0F, 6.0F), PartPose.ZERO);
        root.getChild("body").addOrReplaceChild("deco8", CubeListBuilder.create().texOffs(0, 64).addBox(-4.0F, -6.0F, 2.0F, 2.0F, 2.0F, 6.0F), PartPose.ZERO);
    }

    private static void halo(PartDefinition root) {
        root.getChild("head").addOrReplaceChild("deco0", CubeListBuilder.create().texOffs(0, 64).addBox(-5.0F, -15.0F, -1.0F, 10.0F, 1.0F, 2.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco1", CubeListBuilder.create().texOffs(0, 64).addBox(-5.0F, -12.0F, -1.0F, 10.0F, 1.0F, 2.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco2", CubeListBuilder.create().texOffs(0, 64).addBox(4.0F, -14.0F, -1.0F, 1.0F, 2.0F, 2.0F), PartPose.ZERO);
        root.getChild("head").addOrReplaceChild("deco3", CubeListBuilder.create().texOffs(0, 64).addBox(-5.0F, -14.0F, -1.0F, 1.0F, 2.0F, 2.0F), PartPose.ZERO);
        root.getChild("body").addOrReplaceChild("deco4", CubeListBuilder.create().texOffs(32, 64).addBox(0.0F, -1.5F, 3.0F, 9.0F, 3.0F, 1.0F), PartPose.offsetAndRotation(4.0F, 1.5F, 0.0F, 0.0F, 0.0F, -0.6109F));
        root.getChild("body").addOrReplaceChild("deco5", CubeListBuilder.create().texOffs(32, 64).addBox(-9.0F, -1.5F, 3.0F, 9.0F, 3.0F, 1.0F), PartPose.offsetAndRotation(-4.0F, 1.5F, 0.0F, 0.0F, 0.0F, 0.6109F));
        root.getChild("body").addOrReplaceChild("deco6", CubeListBuilder.create().texOffs(32, 64).addBox(0.0F, -2.0F, 3.0F, 8.0F, 4.0F, 1.0F), PartPose.offsetAndRotation(4.0F, 5.0F, 0.0F, 0.0F, 0.0F, -0.2094F));
        root.getChild("body").addOrReplaceChild("deco7", CubeListBuilder.create().texOffs(32, 64).addBox(-8.0F, -2.0F, 3.0F, 8.0F, 4.0F, 1.0F), PartPose.offsetAndRotation(-4.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.2094F));
    }
}
