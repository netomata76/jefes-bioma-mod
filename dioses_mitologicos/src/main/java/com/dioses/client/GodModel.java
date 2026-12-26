package com.dioses.client;

import com.dioses.GodBoss;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;

/** Un modelo por dios. */
public class GodModel extends HierarchicalModel<GodBoss> implements ArmedModel {
    public record Anim(String path, String type, float phase, float amount) { }

    public record Rig(String hand, float x, float y, float z, Anim[] anims) { }

    private final ModelPart root;
    private final Rig rig;
    private final List<ModelPart> animated = new ArrayList<>();

    public GodModel(ModelPart root, String form) {
        this.root = root;
        this.rig = rig(form);
        for (Anim anim : rig.anims()) animated.add(find(anim.path()));
    }

    private ModelPart find(String path) {
        ModelPart part = root;
        for (String name : path.split("/")) part = part.getChild(name);
        return part;
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(GodBoss boss, float limbSwing, float limbAmount, float age, float headYaw, float headPitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = Math.min(limbAmount, 1.0f);
        float attack = Mth.sin(attackTime * Mth.PI);
        for (int i = 0; i < animated.size(); i++) {
            Anim a = rig.anims()[i];
            ModelPart part = animated.get(i);
            float wave = Mth.sin(age * 0.08f + a.phase()) * a.amount();
            switch (a.type()) {
                case "walk" -> part.xRot += Mth.cos(limbSwing * 0.66f + a.phase()) * a.amount() * walk;
                case "attack" -> part.xRot -= attack * a.amount();
                case "idlex" -> part.xRot += wave;
                case "idley" -> part.yRot += wave;
                case "idlez" -> part.zRot += wave;
                case "head" -> {
                    part.yRot += headYaw * Mth.DEG_TO_RAD * a.amount() * 0.7f;
                    part.xRot += headPitch * Mth.DEG_TO_RAD * a.amount() * 0.5f;
                }
                default -> { }
            }
        }
    }

    @Override
    public void translateToHand(HumanoidArm arm, PoseStack pose) {
        ModelPart part = root;
        for (String name : rig.hand().split("/")) {
            part = part.getChild(name);
            part.translateAndRotate(pose);
        }
        pose.translate(rig.x() / 16.0f, (rig.y() - 10.0f) / 16.0f, rig.z() / 16.0f);
    }

    private static Rig rig(String form) {
        return switch (form) {
            case "zeus" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("torso/cape", "idlex", 0.0F, 0.07F),
                    new Anim("torso/cape", "walk", 0.0F, 0.25F) });
            case "poseidon" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F) });
            case "hades" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("torso/cape", "idlex", 0.0F, 0.07F),
                    new Anim("torso/cape", "walk", 0.0F, 0.25F),
                    new Anim("torso/flame_r", "idlez", 0.0F, 0.25F),
                    new Anim("torso/flame_l", "idlez", 0.0F, -0.25F) });
            case "odin" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("torso/cape", "idlex", 0.0F, 0.07F),
                    new Anim("torso/cape", "walk", 0.0F, 0.25F),
                    new Anim("torso/raven_r", "idlex", 0.0F, 0.2F),
                    new Anim("torso/raven_l", "idlex", 0.0F, 0.2F) });
            case "thor" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("torso/cape", "idlex", 0.0F, 0.07F),
                    new Anim("torso/cape", "walk", 0.0F, 0.25F) });
            case "loki" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("torso/cape", "idlex", 0.0F, 0.07F),
                    new Anim("torso/cape", "walk", 0.0F, 0.25F) });
            case "ra" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F) });
            case "anubis" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F) });
            case "set" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F) });
            case "quetzalcoatl" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("torso/wing_r", "idley", 0.0F, 0.3F),
                    new Anim("torso/wing_r", "idlez", 1.0F, 0.1F),
                    new Anim("torso/wing_l", "idley", 0.0F, -0.3F),
                    new Anim("torso/wing_l", "idlez", 1.0F, -0.1F) });
            case "tezcatlipoca" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("torso/cape", "idlex", 0.0F, 0.07F),
                    new Anim("torso/cape", "walk", 0.0F, 0.25F) });
            case "huitzilopochtli" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("torso/wing_r", "idley", 0.0F, 0.3F),
                    new Anim("torso/wing_r", "idlez", 1.0F, 0.1F),
                    new Anim("torso/wing_l", "idley", 0.0F, -0.3F),
                    new Anim("torso/wing_l", "idlez", 1.0F, -0.1F) });
            case "chaac" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F) });
            case "ahpuch" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F) });
            case "itzamna" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("torso/cape", "idlex", 0.0F, 0.07F),
                    new Anim("torso/cape", "walk", 0.0F, 0.25F) });
            case "marduk" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("torso/wing_r", "idley", 0.0F, 0.3F),
                    new Anim("torso/wing_r", "idlez", 1.0F, 0.1F),
                    new Anim("torso/wing_l", "idley", 0.0F, -0.3F),
                    new Anim("torso/wing_l", "idlez", 1.0F, -0.1F) });
            case "ishtar" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("torso/wing_r", "idley", 0.0F, 0.3F),
                    new Anim("torso/wing_r", "idlez", 1.0F, 0.1F),
                    new Anim("torso/wing_l", "idley", 0.0F, -0.3F),
                    new Anim("torso/wing_l", "idlez", 1.0F, -0.1F) });
            case "nergal" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("torso/cape", "idlex", 0.0F, 0.07F),
                    new Anim("torso/cape", "walk", 0.0F, 0.25F) });
            case "morrigan" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("torso/wing_r", "idley", 0.0F, 0.3F),
                    new Anim("torso/wing_r", "idlez", 1.0F, 0.1F),
                    new Anim("torso/wing_l", "idley", 0.0F, -0.3F),
                    new Anim("torso/wing_l", "idlez", 1.0F, -0.1F),
                    new Anim("torso/raven_r", "idlex", 0.0F, 0.2F),
                    new Anim("torso/raven_l", "idlex", 0.0F, 0.2F) });
            case "cernunnos" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F) });
            case "lugh" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("torso/cape", "idlex", 0.0F, 0.07F),
                    new Anim("torso/cape", "walk", 0.0F, 0.25F) });
            case "inti" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F) });
            case "illapa" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("torso/cape", "idlex", 0.0F, 0.07F),
                    new Anim("torso/cape", "walk", 0.0F, 0.25F) });
            case "supay" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("torso/cape", "idlex", 0.0F, 0.07F),
                    new Anim("torso/cape", "walk", 0.0F, 0.25F),
                    new Anim("tail", "idley", 0.0F, 0.4F) });
            case "perun" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("torso/cape", "idlex", 0.0F, 0.07F),
                    new Anim("torso/cape", "walk", 0.0F, 0.25F) });
            case "veles" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("tail", "idley", 0.0F, 0.4F) });
            case "morana" -> new Rig("torso/arm_r", 0.0F, 13.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.015F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("torso/cape", "idlex", 0.0F, 0.07F),
                    new Anim("torso/cape", "walk", 0.0F, 0.25F) });
            default -> throw new IllegalArgumentException(form);
        };
    }

    public static LayerDefinition create(String form) {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        switch (form) {
            case "zeus" -> zeus(root);
            case "poseidon" -> poseidon(root);
            case "hades" -> hades(root);
            case "odin" -> odin(root);
            case "thor" -> thor(root);
            case "loki" -> loki(root);
            case "ra" -> ra(root);
            case "anubis" -> anubis(root);
            case "set" -> set(root);
            case "quetzalcoatl" -> quetzalcoatl(root);
            case "tezcatlipoca" -> tezcatlipoca(root);
            case "huitzilopochtli" -> huitzilopochtli(root);
            case "chaac" -> chaac(root);
            case "ahpuch" -> ahpuch(root);
            case "itzamna" -> itzamna(root);
            case "marduk" -> marduk(root);
            case "ishtar" -> ishtar(root);
            case "nergal" -> nergal(root);
            case "morrigan" -> morrigan(root);
            case "cernunnos" -> cernunnos(root);
            case "lugh" -> lugh(root);
            case "inti" -> inti(root);
            case "illapa" -> illapa(root);
            case "supay" -> supay(root);
            case "perun" -> perun(root);
            case "veles" -> veles(root);
            case "morana" -> morana(root);
            default -> throw new IllegalArgumentException(form);
        }
        int height = switch (form) {
            case "zeus" -> 64;
            case "poseidon" -> 64;
            case "hades" -> 64;
            case "odin" -> 64;
            case "thor" -> 64;
            case "loki" -> 64;
            case "ra" -> 64;
            case "anubis" -> 64;
            case "set" -> 64;
            case "quetzalcoatl" -> 64;
            case "tezcatlipoca" -> 64;
            case "huitzilopochtli" -> 64;
            case "chaac" -> 64;
            case "ahpuch" -> 64;
            case "itzamna" -> 64;
            case "marduk" -> 64;
            case "ishtar" -> 64;
            case "nergal" -> 64;
            case "morrigan" -> 64;
            case "cernunnos" -> 64;
            case "lugh" -> 64;
            case "inti" -> 64;
            case "illapa" -> 64;
            case "supay" -> 64;
            case "perun" -> 64;
            case "veles" -> 64;
            case "morana" -> 64;
            default -> 256;
        };
        return LayerDefinition.create(mesh, 256, height);
    }

    private static void zeus(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(76, 29).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(180, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(72, 41).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(118, 29).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(82, 41).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(148, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(56, 51).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(62, 51).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(46, 51).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(122, 41).addBox(-4.0F, -3.0F, -5.0F, 8.0F, 6.0F, 2.0F)
                .texOffs(218, 41).addBox(-3.0F, 3.0F, -5.0F, 6.0F, 3.0F, 2.0F)
                .texOffs(190, 29).addBox(-4.5F, -8.5F, -3.0F, 9.0F, 2.0F, 8.0F)
                .texOffs(154, 29).addBox(-4.5F, -8.0F, -4.8F, 9.0F, 1.0F, 9.0F)
                .texOffs(142, 41).addBox(-5.0F, -10.0F, -3.0F, 1.0F, 2.0F, 6.0F)
                .texOffs(156, 41).addBox(4.0F, -10.0F, -3.0F, 1.0F, 2.0F, 6.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(0, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(24, 41).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(48, 41).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(128, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(52, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(194, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(0, 51).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(218, 0).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(224, 29).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(0, 41).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(28, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(170, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(234, 41).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_cape = p_torso.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 28.0F, 1.0F)
                .texOffs(16, 51).addBox(-7.0F, 26.0F, -0.2F, 14.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -12.0F, 4.2F, 0.14F, 0.0F, 0.0F));
    }

    private static void poseidon(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(48, 20).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(150, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(68, 32).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(126, 20).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(78, 32).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(26, 42).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(32, 42).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(16, 42).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(118, 32).addBox(-4.0F, -3.0F, -5.0F, 8.0F, 6.0F, 2.0F)
                .texOffs(194, 32).addBox(-3.0F, 3.0F, -5.0F, 6.0F, 3.0F, 2.0F)
                .texOffs(162, 20).addBox(-4.5F, -8.5F, -3.0F, 9.0F, 2.0F, 8.0F)
                .texOffs(90, 20).addBox(-4.5F, -10.0F, -4.5F, 9.0F, 2.0F, 9.0F)
                .texOffs(210, 32).addBox(-4.5F, -13.0F, -4.5F, 2.0F, 3.0F, 2.0F)
                .texOffs(186, 32).addBox(-1.0F, -14.0F, -4.7F, 2.0F, 4.0F, 2.0F)
                .texOffs(218, 32).addBox(2.5F, -13.0F, -4.5F, 2.0F, 3.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(216, 0).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(0, 32).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(24, 32).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(24, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(162, 32).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(0, 42).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(188, 0).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(196, 20).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(220, 20).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(0, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(138, 32).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(226, 32).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_fin_r = p_arm_r.addOrReplaceChild("fin_r", CubeListBuilder.create()
                .texOffs(58, 32).addBox(-4.0F, -4.0F, -0.5F, 4.0F, 9.0F, 1.0F),
                PartPose.offsetAndRotation(-2.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.2F));
        PartDefinition p_fin_l = p_arm_l.addOrReplaceChild("fin_l", CubeListBuilder.create()
                .texOffs(48, 32).addBox(0.0F, -4.0F, -0.5F, 4.0F, 9.0F, 1.0F),
                PartPose.offsetAndRotation(2.0F, 6.0F, 0.0F, 0.0F, 0.0F, -0.2F));
    }

    private static void hades(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(76, 29).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(180, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(72, 41).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(154, 29).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(82, 41).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(148, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(112, 51).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(118, 51).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(102, 51).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(122, 41).addBox(-4.0F, -3.0F, -5.0F, 8.0F, 6.0F, 2.0F)
                .texOffs(0, 51).addBox(-3.0F, 3.0F, -5.0F, 6.0F, 3.0F, 2.0F)
                .texOffs(190, 29).addBox(-4.5F, -8.5F, -3.0F, 9.0F, 2.0F, 8.0F)
                .texOffs(118, 29).addBox(-4.5F, -10.0F, -4.5F, 9.0F, 2.0F, 9.0F)
                .texOffs(16, 51).addBox(-4.5F, -13.0F, -4.5F, 2.0F, 3.0F, 2.0F)
                .texOffs(222, 41).addBox(-1.0F, -14.0F, -4.7F, 2.0F, 4.0F, 2.0F)
                .texOffs(24, 51).addBox(2.5F, -13.0F, -4.5F, 2.0F, 3.0F, 2.0F)
                .texOffs(230, 41).addBox(-3.0F, -16.0F, -2.0F, 2.0F, 4.0F, 2.0F)
                .texOffs(166, 41).addBox(1.0F, -18.0F, 0.0F, 2.0F, 6.0F, 2.0F)
                .texOffs(238, 41).addBox(-1.0F, -15.0F, 2.0F, 2.0F, 4.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(0, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(24, 41).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(48, 41).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(128, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(52, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(198, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(48, 51).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(218, 0).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(224, 29).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(0, 41).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(28, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(174, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(32, 51).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_cape = p_torso.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 28.0F, 1.0F)
                .texOffs(72, 51).addBox(-7.0F, 26.0F, -0.2F, 14.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -12.0F, 4.2F, 0.14F, 0.0F, 0.0F));
        PartDefinition p_flame_r = p_torso.addOrReplaceChild("flame_r", CubeListBuilder.create()
                .texOffs(154, 41).addBox(-1.5F, -5.0F, -1.5F, 3.0F, 5.0F, 3.0F)
                .texOffs(68, 51).addBox(-0.5F, -8.0F, -0.5F, 1.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(-9.0F, -16.0F, 1.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_flame_l = p_torso.addOrReplaceChild("flame_l", CubeListBuilder.create()
                .texOffs(142, 41).addBox(-1.5F, -5.0F, -1.5F, 3.0F, 5.0F, 3.0F)
                .texOffs(64, 51).addBox(-0.5F, -8.0F, -0.5F, 1.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(9.0F, -16.0F, 1.0F, 0.0F, 0.0F, 0.0F));
    }

    private static void odin(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(174, 29).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(0, 29).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(130, 42).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(216, 29).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(140, 42).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(148, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(180, 52).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(186, 52).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(170, 52).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(180, 42).addBox(-4.0F, -3.0F, -5.0F, 8.0F, 6.0F, 2.0F)
                .texOffs(72, 52).addBox(-3.0F, 3.0F, -5.0F, 6.0F, 3.0F, 2.0F)
                .texOffs(0, 42).addBox(-4.5F, -8.5F, -3.0F, 9.0F, 2.0F, 8.0F)
                .texOffs(180, 0).addBox(-7.0F, -9.0F, -7.0F, 14.0F, 1.0F, 14.0F)
                .texOffs(38, 29).addBox(-4.0F, -13.0F, -4.0F, 8.0F, 4.0F, 8.0F)
                .texOffs(120, 52).addBox(0.8F, -6.0F, -4.9F, 3.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(98, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(82, 42).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(106, 42).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(128, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(150, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(24, 52).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(104, 52).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(70, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(34, 42).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(58, 42).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(126, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(0, 52).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(88, 52).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_cape = p_torso.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 28.0F, 1.0F)
                .texOffs(128, 52).addBox(-7.0F, 26.0F, -0.2F, 14.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -12.0F, 4.2F, 0.14F, 0.0F, 0.0F));
        PartDefinition p_raven_r = p_torso.addOrReplaceChild("raven_r", CubeListBuilder.create()
                .texOffs(218, 42).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 3.0F, 5.0F)
                .texOffs(60, 52).addBox(-1.5F, -5.0F, -3.0F, 3.0F, 3.0F, 3.0F)
                .texOffs(164, 52).addBox(-0.5F, -4.0F, -5.0F, 1.0F, 1.0F, 2.0F)
                .texOffs(196, 52).addBox(-1.0F, -4.5F, -3.4F, 1.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(-9.0F, -17.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_raven_l = p_torso.addOrReplaceChild("raven_l", CubeListBuilder.create()
                .texOffs(200, 42).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 3.0F, 5.0F)
                .texOffs(48, 52).addBox(-1.5F, -5.0F, -3.0F, 3.0F, 3.0F, 3.0F)
                .texOffs(158, 52).addBox(-0.5F, -4.0F, -5.0F, 1.0F, 1.0F, 2.0F)
                .texOffs(192, 52).addBox(0.0F, -4.5F, -3.4F, 1.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(9.0F, -17.0F, 0.0F, 0.0F, 0.0F, 0.0F));
    }

    private static void thor(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(104, 29).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(180, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(96, 41).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(146, 29).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(106, 41).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(148, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(56, 51).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(62, 51).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(46, 51).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(146, 41).addBox(-4.0F, -3.0F, -5.0F, 8.0F, 6.0F, 2.0F)
                .texOffs(214, 41).addBox(-3.0F, 3.0F, -5.0F, 6.0F, 3.0F, 2.0F)
                .texOffs(202, 29).addBox(-4.5F, -8.5F, -3.0F, 9.0F, 2.0F, 8.0F)
                .texOffs(218, 0).addBox(-4.5F, -10.0F, -4.5F, 9.0F, 3.0F, 9.0F)
                .texOffs(182, 29).addBox(-7.0F, -15.0F, -1.0F, 2.0F, 8.0F, 3.0F)
                .texOffs(192, 29).addBox(5.0F, -15.0F, -1.0F, 2.0F, 8.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(28, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(48, 41).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(72, 41).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(128, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(80, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(190, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(0, 51).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(0, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(0, 41).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(24, 41).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(56, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(166, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(230, 41).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_cape = p_torso.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 28.0F, 1.0F)
                .texOffs(16, 51).addBox(-7.0F, 26.0F, -0.2F, 14.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -12.0F, 4.2F, 0.14F, 0.0F, 0.0F));
    }

    private static void loki(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(76, 29).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(180, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(48, 41).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(154, 29).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(58, 41).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(148, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(10, 51).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(16, 51).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(0, 51).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(118, 29).addBox(-4.5F, -10.0F, -4.5F, 9.0F, 2.0F, 9.0F)
                .texOffs(130, 41).addBox(-5.0F, -15.0F, -3.0F, 2.0F, 6.0F, 2.0F)
                .texOffs(138, 41).addBox(3.0F, -15.0F, -3.0F, 2.0F, 6.0F, 2.0F)
                .texOffs(98, 41).addBox(-5.0F, -17.0F, -1.0F, 2.0F, 3.0F, 6.0F)
                .texOffs(114, 41).addBox(3.0F, -17.0F, -1.0F, 2.0F, 3.0F, 6.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(0, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(0, 41).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(24, 41).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(128, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(52, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(170, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(210, 41).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(218, 0).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(190, 29).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(214, 29).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(28, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(146, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(194, 41).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_cape = p_torso.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 28.0F, 1.0F)
                .texOffs(226, 41).addBox(-7.0F, 26.0F, -0.2F, 14.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -12.0F, 4.2F, 0.14F, 0.0F, 0.0F));
    }

    private static void ra(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(166, 20).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(174, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(96, 32).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(208, 20).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(106, 32).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(142, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(16, 42).addBox(-3.0F, -6.0F, -4.6F, 2.0F, 2.0F, 1.0F)
                .texOffs(22, 42).addBox(1.0F, -6.0F, -4.6F, 2.0F, 2.0F, 1.0F)
                .texOffs(220, 32).addBox(-1.5F, -4.0F, -8.0F, 3.0F, 2.0F, 4.0F)
                .texOffs(28, 42).addBox(-1.0F, -2.0F, -8.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(94, 20).addBox(-5.0F, -21.0F, -1.0F, 10.0F, 10.0F, 2.0F)
                .texOffs(146, 32).addBox(-6.0F, -19.0F, -0.5F, 12.0F, 6.0F, 1.0F)
                .texOffs(0, 20).addBox(-5.0F, -9.5F, -3.5F, 10.0F, 3.0F, 9.0F)
                .texOffs(118, 0).addBox(-6.0F, -8.0F, 0.0F, 2.0F, 13.0F, 4.0F)
                .texOffs(130, 0).addBox(4.0F, -8.0F, 0.0F, 2.0F, 13.0F, 4.0F)
                .texOffs(212, 0).addBox(-5.0F, -8.0F, 3.0F, 10.0F, 11.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(66, 20).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(48, 32).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(72, 32).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(142, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(196, 32).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(0, 42).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(38, 20).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(0, 32).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(24, 32).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(118, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(172, 32).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(234, 32).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
    }

    private static void anubis(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(142, 20).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(172, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(72, 32).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(184, 20).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(82, 32).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(142, 0).addBox(-4.0F, -8.0F, -3.0F, 8.0F, 8.0F, 7.0F)
                .texOffs(122, 32).addBox(-2.0F, -4.0F, -9.0F, 4.0F, 3.0F, 6.0F)
                .texOffs(238, 32).addBox(-3.0F, -6.0F, -3.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(244, 32).addBox(1.0F, -6.0F, -3.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(142, 32).addBox(-4.0F, -15.0F, -1.0F, 2.0F, 7.0F, 2.0F)
                .texOffs(150, 32).addBox(2.0F, -15.0F, -1.0F, 2.0F, 7.0F, 2.0F)
                .texOffs(250, 32).addBox(-1.0F, -4.0F, -9.5F, 2.0F, 1.0F, 1.0F)
                .texOffs(0, 20).addBox(-5.0F, -9.5F, -3.5F, 10.0F, 3.0F, 9.0F)
                .texOffs(118, 0).addBox(-6.0F, -8.0F, 0.0F, 2.0F, 13.0F, 4.0F)
                .texOffs(130, 0).addBox(4.0F, -8.0F, 0.0F, 2.0F, 13.0F, 4.0F)
                .texOffs(210, 0).addBox(-5.0F, -8.0F, 3.0F, 10.0F, 11.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(66, 20).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(24, 32).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(48, 32).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(118, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(182, 32).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(222, 32).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(38, 20).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(220, 20).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(0, 32).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(94, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(158, 32).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(206, 32).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
    }

    private static void set(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(142, 20).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(172, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(72, 32).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(184, 20).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(82, 32).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(142, 0).addBox(-4.0F, -8.0F, -3.0F, 8.0F, 8.0F, 7.0F)
                .texOffs(142, 32).addBox(-2.0F, -4.0F, -8.0F, 4.0F, 3.0F, 5.0F)
                .texOffs(208, 32).addBox(-2.0F, -2.0F, -11.0F, 4.0F, 3.0F, 3.0F)
                .texOffs(0, 42).addBox(-3.0F, -6.0F, -3.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(6, 42).addBox(1.0F, -6.0F, -3.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(122, 32).addBox(-4.0F, -15.0F, -1.0F, 3.0F, 7.0F, 2.0F)
                .texOffs(132, 32).addBox(1.0F, -15.0F, -1.0F, 3.0F, 7.0F, 2.0F)
                .texOffs(0, 20).addBox(-5.0F, -9.5F, -3.5F, 10.0F, 3.0F, 9.0F)
                .texOffs(118, 0).addBox(-6.0F, -8.0F, 0.0F, 2.0F, 13.0F, 4.0F)
                .texOffs(130, 0).addBox(4.0F, -8.0F, 0.0F, 2.0F, 13.0F, 4.0F)
                .texOffs(210, 0).addBox(-5.0F, -8.0F, 3.0F, 10.0F, 11.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(66, 20).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(24, 32).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(48, 32).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(118, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(184, 32).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(238, 32).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(38, 20).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(220, 20).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(0, 32).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(94, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(160, 32).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(222, 32).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
    }

    private static void quetzalcoatl(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(96, 20).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(190, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(24, 32).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(138, 20).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(64, 32).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(138, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(116, 42).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(122, 42).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(106, 42).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(38, 42).addBox(-6.0F, -11.0F, 1.0F, 12.0F, 3.0F, 2.0F)
                .texOffs(34, 32).addBox(-6.0F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(40, 32).addBox(-3.5F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(46, 32).addBox(-1.0F, -20.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(52, 32).addBox(1.5F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(58, 32).addBox(4.0F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(104, 32).addBox(-5.0F, -11.0F, -6.0F, 10.0F, 3.0F, 6.0F)
                .texOffs(98, 42).addBox(-4.0F, -8.5F, -6.0F, 1.0F, 2.0F, 1.0F)
                .texOffs(102, 42).addBox(3.0F, -8.5F, -6.0F, 1.0F, 2.0F, 1.0F)
                .texOffs(128, 42).addBox(-4.0F, -12.0F, -6.2F, 2.0F, 1.0F, 1.0F)
                .texOffs(134, 42).addBox(2.0F, -12.0F, -6.2F, 2.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(0, 20).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(222, 20).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(0, 32).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(52, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(184, 32).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(82, 42).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(228, 0).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(174, 20).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(198, 20).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(28, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(160, 32).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(66, 42).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_wing_r = p_torso.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(0, 42).addBox(-17.0F, -3.0F, 0.0F, 17.0F, 3.0F, 2.0F)
                .texOffs(128, 0).addBox(-17.0F, 0.0F, 0.5F, 4.0F, 17.0F, 1.0F)
                .texOffs(180, 0).addBox(-13.0F, 0.0F, 0.5F, 4.0F, 14.0F, 1.0F)
                .texOffs(86, 20).addBox(-9.0F, 0.0F, 0.5F, 4.0F, 11.0F, 1.0F)
                .texOffs(148, 32).addBox(-5.0F, 0.0F, 0.5F, 5.0F, 8.0F, 1.0F),
                PartPose.offsetAndRotation(-4.0F, -10.0F, 4.0F, 0.0F, 0.4F, 0.45F));
        PartDefinition p_wing_l = p_torso.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(208, 32).addBox(0.0F, -3.0F, 0.0F, 17.0F, 3.0F, 2.0F)
                .texOffs(118, 0).addBox(13.0F, 0.0F, 0.5F, 4.0F, 17.0F, 1.0F)
                .texOffs(170, 0).addBox(9.0F, 0.0F, 0.5F, 4.0F, 14.0F, 1.0F)
                .texOffs(76, 20).addBox(5.0F, 0.0F, 0.5F, 4.0F, 11.0F, 1.0F)
                .texOffs(136, 32).addBox(0.0F, 0.0F, 0.5F, 5.0F, 8.0F, 1.0F),
                PartPose.offsetAndRotation(4.0F, -10.0F, 4.0F, 0.0F, -0.4F, -0.45F));
    }

    private static void tezcatlipoca(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(104, 29).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(218, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(24, 41).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(146, 29).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(64, 41).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F)
                .texOffs(152, 41).addBox(-3.0F, -9.0F, -4.5F, 6.0F, 6.0F, 1.0F)
                .texOffs(194, 41).addBox(-2.0F, -8.0F, -5.0F, 4.0F, 4.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(148, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(48, 51).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(54, 51).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(38, 51).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(180, 0).addBox(-5.0F, -11.0F, -5.0F, 10.0F, 4.0F, 9.0F)
                .texOffs(236, 41).addBox(-5.0F, -13.0F, -2.0F, 3.0F, 2.0F, 2.0F)
                .texOffs(246, 41).addBox(2.0F, -13.0F, -2.0F, 3.0F, 2.0F, 2.0F)
                .texOffs(30, 51).addBox(-3.0F, -8.0F, -5.5F, 1.0F, 2.0F, 1.0F)
                .texOffs(34, 51).addBox(2.0F, -8.0F, -5.5F, 1.0F, 2.0F, 1.0F)
                .texOffs(60, 51).addBox(-2.0F, -10.0F, -5.3F, 1.0F, 1.0F, 1.0F)
                .texOffs(64, 51).addBox(1.0F, -10.0F, -5.3F, 1.0F, 1.0F, 1.0F)
                .texOffs(166, 41).addBox(-6.0F, -11.0F, 1.0F, 12.0F, 3.0F, 2.0F)
                .texOffs(34, 41).addBox(-6.0F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(40, 41).addBox(-3.5F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(46, 41).addBox(-1.0F, -20.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(52, 41).addBox(1.5F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(58, 41).addBox(4.0F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(28, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(230, 29).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(0, 41).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(128, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(80, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(128, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(220, 41).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(0, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(182, 29).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(206, 29).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(56, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(104, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(204, 41).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_cape = p_torso.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 28.0F, 1.0F)
                .texOffs(0, 51).addBox(-7.0F, 26.0F, -0.2F, 14.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -12.0F, 4.2F, 0.14F, 0.0F, 0.0F));
    }

    private static void huitzilopochtli(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(96, 20).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(190, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(24, 32).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(138, 20).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(64, 32).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(138, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(98, 42).addBox(-3.0F, -6.0F, -4.6F, 2.0F, 2.0F, 1.0F)
                .texOffs(104, 42).addBox(1.0F, -6.0F, -4.6F, 2.0F, 2.0F, 1.0F)
                .texOffs(104, 32).addBox(-0.5F, -4.0F, -12.0F, 1.0F, 1.0F, 8.0F)
                .texOffs(38, 42).addBox(-6.0F, -11.0F, 1.0F, 12.0F, 3.0F, 2.0F)
                .texOffs(34, 32).addBox(-6.0F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(40, 32).addBox(-3.5F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(46, 32).addBox(-1.0F, -20.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(52, 32).addBox(1.5F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(58, 32).addBox(4.0F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(0, 20).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(222, 20).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(0, 32).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(52, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(170, 32).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(82, 42).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(228, 0).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(174, 20).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(198, 20).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(28, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(146, 32).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(66, 42).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_wing_r = p_torso.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(0, 42).addBox(-17.0F, -3.0F, 0.0F, 17.0F, 3.0F, 2.0F)
                .texOffs(128, 0).addBox(-17.0F, 0.0F, 0.5F, 4.0F, 17.0F, 1.0F)
                .texOffs(180, 0).addBox(-13.0F, 0.0F, 0.5F, 4.0F, 14.0F, 1.0F)
                .texOffs(86, 20).addBox(-9.0F, 0.0F, 0.5F, 4.0F, 11.0F, 1.0F)
                .texOffs(134, 32).addBox(-5.0F, 0.0F, 0.5F, 5.0F, 8.0F, 1.0F),
                PartPose.offsetAndRotation(-4.0F, -10.0F, 4.0F, 0.0F, 0.4F, 0.45F));
        PartDefinition p_wing_l = p_torso.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(194, 32).addBox(0.0F, -3.0F, 0.0F, 17.0F, 3.0F, 2.0F)
                .texOffs(118, 0).addBox(13.0F, 0.0F, 0.5F, 4.0F, 17.0F, 1.0F)
                .texOffs(170, 0).addBox(9.0F, 0.0F, 0.5F, 4.0F, 14.0F, 1.0F)
                .texOffs(76, 20).addBox(5.0F, 0.0F, 0.5F, 4.0F, 11.0F, 1.0F)
                .texOffs(122, 32).addBox(0.0F, 0.0F, 0.5F, 5.0F, 8.0F, 1.0F),
                PartPose.offsetAndRotation(4.0F, -10.0F, 4.0F, 0.0F, -0.4F, -0.45F));
    }

    private static void chaac(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(48, 20).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(150, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(222, 20).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(90, 20).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(6, 32).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(196, 32).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(202, 32).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(186, 32).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(118, 32).addBox(-6.0F, -11.0F, 1.0F, 12.0F, 3.0F, 2.0F)
                .texOffs(232, 20).addBox(-6.0F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(238, 20).addBox(-3.5F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(244, 20).addBox(-1.0F, -20.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(250, 20).addBox(1.5F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(0, 32).addBox(4.0F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(46, 32).addBox(-1.5F, -5.0F, -9.0F, 3.0F, 3.0F, 5.0F)
                .texOffs(110, 32).addBox(-1.0F, -3.0F, -11.0F, 2.0F, 4.0F, 2.0F)
                .texOffs(178, 32).addBox(-3.0F, -1.0F, -5.0F, 1.0F, 3.0F, 1.0F)
                .texOffs(182, 32).addBox(2.0F, -1.0F, -5.0F, 1.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(216, 0).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(174, 20).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(198, 20).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(24, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(86, 32).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(162, 32).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(188, 0).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(126, 20).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(150, 20).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(0, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(62, 32).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(146, 32).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
    }

    private static void ahpuch(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(80, 0).addBox(-6.0F, -13.0F, -1.0F, 12.0F, 13.0F, 4.0F)
                .texOffs(144, 0).addBox(-1.0F, -13.0F, -3.0F, 2.0F, 13.0F, 2.0F)
                .texOffs(106, 32).addBox(-5.0F, -12.0F, -3.0F, 10.0F, 1.0F, 2.0F)
                .texOffs(130, 32).addBox(-5.0F, -9.0F, -3.0F, 10.0F, 1.0F, 2.0F)
                .texOffs(154, 32).addBox(-5.0F, -6.0F, -3.0F, 10.0F, 1.0F, 2.0F)
                .texOffs(48, 20).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(152, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(186, 20).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 7.0F, 8.0F)
                .texOffs(178, 32).addBox(-3.0F, -6.0F, -4.5F, 2.0F, 2.0F, 1.0F)
                .texOffs(184, 32).addBox(1.0F, -6.0F, -4.5F, 2.0F, 2.0F, 1.0F)
                .texOffs(190, 32).addBox(-2.5F, -5.5F, -4.8F, 1.0F, 1.0F, 1.0F)
                .texOffs(194, 32).addBox(1.5F, -5.5F, -4.8F, 1.0F, 1.0F, 1.0F)
                .texOffs(198, 32).addBox(-0.5F, -3.0F, -4.5F, 1.0F, 1.0F, 1.0F)
                .texOffs(24, 32).addBox(-3.0F, -1.0F, -4.0F, 6.0F, 2.0F, 5.0F)
                .texOffs(46, 32).addBox(-6.0F, -11.0F, 1.0F, 12.0F, 3.0F, 2.0F)
                .texOffs(196, 20).addBox(-6.0F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(202, 20).addBox(-3.5F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(208, 20).addBox(-1.0F, -20.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(214, 20).addBox(1.5F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(220, 20).addBox(4.0F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(20, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(218, 0).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(138, 20).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(162, 20).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(60, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(24, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(0, 32).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(90, 32).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(190, 0).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(90, 20).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(114, 20).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(40, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(0, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(226, 20).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(74, 32).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
    }

    private static void itzamna(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(76, 29).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(180, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(48, 41).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(118, 29).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(88, 41).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(148, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(96, 51).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(102, 51).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(86, 51).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(160, 41).addBox(-4.0F, -3.0F, -5.0F, 8.0F, 6.0F, 2.0F)
                .texOffs(0, 51).addBox(-3.0F, 3.0F, -5.0F, 6.0F, 3.0F, 2.0F)
                .texOffs(154, 29).addBox(-4.5F, -8.5F, -3.0F, 9.0F, 2.0F, 8.0F)
                .texOffs(228, 41).addBox(-6.0F, -11.0F, 1.0F, 12.0F, 3.0F, 2.0F)
                .texOffs(58, 41).addBox(-6.0F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(64, 41).addBox(-3.5F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(70, 41).addBox(-1.0F, -20.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(76, 41).addBox(1.5F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(82, 41).addBox(4.0F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(128, 41).addBox(-5.0F, -11.0F, -6.0F, 10.0F, 3.0F, 6.0F)
                .texOffs(78, 51).addBox(-4.0F, -8.5F, -6.0F, 1.0F, 2.0F, 1.0F)
                .texOffs(82, 51).addBox(3.0F, -8.5F, -6.0F, 1.0F, 2.0F, 1.0F)
                .texOffs(108, 51).addBox(-4.0F, -12.0F, -6.2F, 2.0F, 1.0F, 1.0F)
                .texOffs(114, 51).addBox(2.0F, -12.0F, -6.2F, 2.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(0, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(0, 41).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(24, 41).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(128, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(52, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(204, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(32, 51).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(218, 0).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(188, 29).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(212, 29).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(28, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(180, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(16, 51).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_cape = p_torso.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 28.0F, 1.0F)
                .texOffs(48, 51).addBox(-7.0F, 26.0F, -0.2F, 14.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -12.0F, 4.2F, 0.14F, 0.0F, 0.0F));
    }

    private static void marduk(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(198, 20).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(0, 20).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(180, 33).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(0, 33).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(190, 33).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(172, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(172, 44).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(178, 44).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(162, 44).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(64, 33).addBox(-4.0F, -2.0F, -5.0F, 8.0F, 9.0F, 2.0F)
                .texOffs(138, 0).addBox(-4.5F, -8.0F, -3.0F, 9.0F, 9.0F, 8.0F)
                .texOffs(38, 20).addBox(-4.5F, -11.0F, -4.5F, 9.0F, 3.0F, 9.0F)
                .texOffs(36, 33).addBox(-3.5F, -15.0F, -3.5F, 7.0F, 4.0F, 7.0F)
                .texOffs(156, 44).addBox(-1.0F, -10.0F, -5.0F, 2.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(102, 20).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(132, 33).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(156, 33).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(154, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(24, 44).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(140, 44).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(74, 20).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(84, 33).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(108, 33).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(130, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(0, 44).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(124, 44).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_wing_r = p_torso.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(86, 44).addBox(-17.0F, -3.0F, 0.0F, 17.0F, 3.0F, 2.0F)
                .texOffs(128, 0).addBox(-17.0F, 0.0F, 0.5F, 4.0F, 17.0F, 1.0F)
                .texOffs(214, 0).addBox(-13.0F, 0.0F, 0.5F, 4.0F, 14.0F, 1.0F)
                .texOffs(188, 20).addBox(-9.0F, 0.0F, 0.5F, 4.0F, 11.0F, 1.0F)
                .texOffs(242, 33).addBox(-5.0F, 0.0F, 0.5F, 5.0F, 8.0F, 1.0F),
                PartPose.offsetAndRotation(-4.0F, -10.0F, 4.0F, 0.0F, 0.4F, 0.45F));
        PartDefinition p_wing_l = p_torso.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(48, 44).addBox(0.0F, -3.0F, 0.0F, 17.0F, 3.0F, 2.0F)
                .texOffs(118, 0).addBox(13.0F, 0.0F, 0.5F, 4.0F, 17.0F, 1.0F)
                .texOffs(204, 0).addBox(9.0F, 0.0F, 0.5F, 4.0F, 14.0F, 1.0F)
                .texOffs(178, 20).addBox(5.0F, 0.0F, 0.5F, 4.0F, 11.0F, 1.0F)
                .texOffs(230, 33).addBox(0.0F, 0.0F, 0.5F, 5.0F, 8.0F, 1.0F),
                PartPose.offsetAndRotation(4.0F, -10.0F, 4.0F, 0.0F, -0.4F, -0.45F));
    }

    private static void ishtar(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(198, 20).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(0, 20).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(196, 33).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(36, 33).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(206, 33).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(168, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(216, 44).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(222, 44).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(206, 44).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(0, 33).addBox(-4.5F, -8.8F, -3.5F, 9.0F, 2.0F, 9.0F)
                .texOffs(78, 0).addBox(-5.0F, -8.0F, 0.0F, 10.0F, 14.0F, 5.0F)
                .texOffs(38, 20).addBox(-4.5F, -11.0F, -4.5F, 9.0F, 3.0F, 9.0F)
                .texOffs(72, 33).addBox(-3.5F, -15.0F, -3.5F, 7.0F, 4.0F, 7.0F)
                .texOffs(200, 44).addBox(-1.0F, -10.0F, -5.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(72, 44).addBox(-1.0F, -19.0F, -1.0F, 2.0F, 6.0F, 1.0F)
                .texOffs(186, 44).addBox(-3.0F, -17.0F, -1.0F, 6.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(102, 20).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(148, 33).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(172, 33).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(128, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(154, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(48, 44).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(170, 44).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(74, 20).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(100, 33).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(124, 33).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(130, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(24, 44).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(154, 44).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_wing_r = p_torso.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(116, 44).addBox(-17.0F, -3.0F, 0.0F, 17.0F, 3.0F, 2.0F)
                .texOffs(158, 0).addBox(-17.0F, 0.0F, 0.5F, 4.0F, 17.0F, 1.0F)
                .texOffs(210, 0).addBox(-13.0F, 0.0F, 0.5F, 4.0F, 14.0F, 1.0F)
                .texOffs(188, 20).addBox(-9.0F, 0.0F, 0.5F, 4.0F, 11.0F, 1.0F)
                .texOffs(12, 44).addBox(-5.0F, 0.0F, 0.5F, 5.0F, 8.0F, 1.0F),
                PartPose.offsetAndRotation(-4.0F, -10.0F, 4.0F, 0.0F, 0.4F, 0.45F));
        PartDefinition p_wing_l = p_torso.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(78, 44).addBox(0.0F, -3.0F, 0.0F, 17.0F, 3.0F, 2.0F)
                .texOffs(148, 0).addBox(13.0F, 0.0F, 0.5F, 4.0F, 17.0F, 1.0F)
                .texOffs(200, 0).addBox(9.0F, 0.0F, 0.5F, 4.0F, 14.0F, 1.0F)
                .texOffs(178, 20).addBox(5.0F, 0.0F, 0.5F, 4.0F, 11.0F, 1.0F)
                .texOffs(0, 44).addBox(0.0F, 0.0F, 0.5F, 5.0F, 8.0F, 1.0F),
                PartPose.offsetAndRotation(4.0F, -10.0F, 4.0F, 0.0F, -0.4F, -0.45F));
    }

    private static void nergal(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(104, 29).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(212, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(24, 41).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(146, 29).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(34, 41).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(148, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(180, 0).addBox(-6.0F, -10.0F, -2.0F, 12.0F, 12.0F, 4.0F)
                .texOffs(122, 41).addBox(-2.0F, -4.0F, -7.0F, 4.0F, 3.0F, 3.0F)
                .texOffs(206, 41).addBox(-3.0F, -6.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(212, 41).addBox(1.0F, -6.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(198, 41).addBox(-2.0F, -1.0F, -6.5F, 1.0F, 2.0F, 1.0F)
                .texOffs(202, 41).addBox(1.0F, -1.0F, -6.5F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(28, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(230, 29).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(0, 41).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(128, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(80, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(98, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(152, 41).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(0, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(182, 29).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(206, 29).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(56, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(74, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(136, 41).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_cape = p_torso.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 28.0F, 1.0F)
                .texOffs(168, 41).addBox(-7.0F, 26.0F, -0.2F, 14.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -12.0F, 4.2F, 0.14F, 0.0F, 0.0F));
    }

    private static void morrigan(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(162, 20).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(0, 20).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(168, 33).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(36, 33).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(178, 33).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(168, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(10, 52).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(16, 52).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(0, 52).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(204, 20).addBox(-4.5F, -8.8F, -3.5F, 9.0F, 2.0F, 9.0F)
                .texOffs(78, 0).addBox(-5.0F, -8.0F, 0.0F, 10.0F, 14.0F, 5.0F)
                .texOffs(0, 33).addBox(-4.5F, -10.0F, -4.5F, 9.0F, 2.0F, 9.0F)
                .texOffs(192, 44).addBox(-4.5F, -13.0F, -4.5F, 2.0F, 3.0F, 2.0F)
                .texOffs(108, 44).addBox(-1.0F, -14.0F, -4.7F, 2.0F, 4.0F, 2.0F)
                .texOffs(200, 44).addBox(2.5F, -13.0F, -4.5F, 2.0F, 3.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(66, 20).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(120, 33).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(144, 33).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(128, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(118, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(60, 44).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(224, 44).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(38, 20).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(72, 33).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(96, 33).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(94, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(36, 44).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(208, 44).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_wing_r = p_torso.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(154, 44).addBox(-17.0F, -3.0F, 0.0F, 17.0F, 3.0F, 2.0F)
                .texOffs(158, 0).addBox(-17.0F, 0.0F, 0.5F, 4.0F, 17.0F, 1.0F)
                .texOffs(210, 0).addBox(-13.0F, 0.0F, 0.5F, 4.0F, 14.0F, 1.0F)
                .texOffs(152, 20).addBox(-9.0F, 0.0F, 0.5F, 4.0F, 11.0F, 1.0F)
                .texOffs(230, 33).addBox(-5.0F, 0.0F, 0.5F, 5.0F, 8.0F, 1.0F),
                PartPose.offsetAndRotation(-4.0F, -10.0F, 4.0F, 0.0F, 0.4F, 0.45F));
        PartDefinition p_wing_l = p_torso.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(116, 44).addBox(0.0F, -3.0F, 0.0F, 17.0F, 3.0F, 2.0F)
                .texOffs(148, 0).addBox(13.0F, 0.0F, 0.5F, 4.0F, 17.0F, 1.0F)
                .texOffs(200, 0).addBox(9.0F, 0.0F, 0.5F, 4.0F, 14.0F, 1.0F)
                .texOffs(142, 20).addBox(5.0F, 0.0F, 0.5F, 4.0F, 11.0F, 1.0F)
                .texOffs(218, 33).addBox(0.0F, 0.0F, 0.5F, 5.0F, 8.0F, 1.0F),
                PartPose.offsetAndRotation(4.0F, -10.0F, 4.0F, 0.0F, -0.4F, -0.45F));
        PartDefinition p_raven_r = p_torso.addOrReplaceChild("raven_r", CubeListBuilder.create()
                .texOffs(18, 44).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 3.0F, 5.0F)
                .texOffs(96, 44).addBox(-1.5F, -5.0F, -3.0F, 3.0F, 3.0F, 3.0F)
                .texOffs(246, 44).addBox(-0.5F, -4.0F, -5.0F, 1.0F, 1.0F, 2.0F)
                .texOffs(26, 52).addBox(-1.0F, -4.5F, -3.4F, 1.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(-9.0F, -17.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_raven_l = p_torso.addOrReplaceChild("raven_l", CubeListBuilder.create()
                .texOffs(0, 44).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 3.0F, 5.0F)
                .texOffs(84, 44).addBox(-1.5F, -5.0F, -3.0F, 3.0F, 3.0F, 3.0F)
                .texOffs(240, 44).addBox(-0.5F, -4.0F, -5.0F, 1.0F, 1.0F, 2.0F)
                .texOffs(22, 52).addBox(0.0F, -4.5F, -3.4F, 1.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(9.0F, -17.0F, 0.0F, 0.0F, 0.0F, 0.0F));
    }

    private static void cernunnos(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(48, 20).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(150, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(0, 32).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(90, 20).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(18, 32).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(240, 32).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(246, 32).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(214, 32).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(58, 32).addBox(-4.0F, -3.0F, -5.0F, 8.0F, 6.0F, 2.0F)
                .texOffs(134, 32).addBox(-3.0F, 3.0F, -5.0F, 6.0F, 3.0F, 2.0F)
                .texOffs(126, 20).addBox(-4.5F, -8.5F, -3.0F, 9.0F, 2.0F, 8.0F)
                .texOffs(10, 32).addBox(-4.0F, -17.0F, -1.0F, 1.0F, 9.0F, 1.0F)
                .texOffs(190, 32).addBox(-9.0F, -13.0F, -1.0F, 5.0F, 1.0F, 1.0F)
                .texOffs(126, 32).addBox(-9.0F, -18.0F, -1.0F, 1.0F, 5.0F, 1.0F)
                .texOffs(224, 32).addBox(-7.0F, -16.0F, -1.0F, 3.0F, 1.0F, 1.0F)
                .texOffs(150, 32).addBox(-7.0F, -20.0F, -1.0F, 1.0F, 4.0F, 1.0F)
                .texOffs(14, 32).addBox(3.0F, -17.0F, -1.0F, 1.0F, 9.0F, 1.0F)
                .texOffs(202, 32).addBox(4.0F, -13.0F, -1.0F, 5.0F, 1.0F, 1.0F)
                .texOffs(130, 32).addBox(8.0F, -18.0F, -1.0F, 1.0F, 5.0F, 1.0F)
                .texOffs(232, 32).addBox(4.0F, -16.0F, -1.0F, 3.0F, 1.0F, 1.0F)
                .texOffs(154, 32).addBox(6.0F, -20.0F, -1.0F, 1.0F, 4.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(216, 0).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(208, 20).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(232, 20).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(24, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(102, 32).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(174, 32).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(188, 0).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(160, 20).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(184, 20).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(0, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(78, 32).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(158, 32).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
    }

    private static void lugh(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(128, 29).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(210, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(96, 41).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(206, 29).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(106, 41).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(178, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(40, 51).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(46, 51).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(30, 51).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(170, 29).addBox(-4.5F, -8.8F, -3.5F, 9.0F, 2.0F, 9.0F)
                .texOffs(108, 0).addBox(-5.0F, -8.0F, 0.0F, 10.0F, 14.0F, 5.0F)
                .texOffs(56, 29).addBox(-5.0F, -21.0F, -1.0F, 10.0F, 10.0F, 2.0F)
                .texOffs(146, 41).addBox(-6.0F, -19.0F, -0.5F, 12.0F, 6.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(28, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(48, 41).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(72, 41).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(158, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(104, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(196, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(236, 41).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(0, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(0, 41).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(24, 41).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(138, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(80, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(172, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(220, 41).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_cape = p_torso.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 28.0F, 1.0F)
                .texOffs(0, 51).addBox(-7.0F, 26.0F, -0.2F, 14.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -12.0F, 4.2F, 0.14F, 0.0F, 0.0F));
    }

    private static void inti(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(76, 20).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(184, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(0, 32).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(118, 20).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(40, 32).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(152, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(10, 42).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(16, 42).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(0, 42).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(118, 0).addBox(-8.0F, -12.0F, 1.0F, 16.0F, 16.0F, 1.0F)
                .texOffs(128, 32).addBox(-2.0F, -17.0F, 1.0F, 4.0F, 5.0F, 1.0F)
                .texOffs(190, 32).addBox(-2.0F, 4.0F, 1.0F, 4.0F, 4.0F, 1.0F)
                .texOffs(166, 32).addBox(-13.0F, -6.0F, 1.0F, 5.0F, 4.0F, 1.0F)
                .texOffs(178, 32).addBox(8.0F, -6.0F, 1.0F, 5.0F, 4.0F, 1.0F)
                .texOffs(200, 32).addBox(-11.0F, -15.0F, 1.5F, 4.0F, 4.0F, 1.0F)
                .texOffs(210, 32).addBox(7.0F, -15.0F, 1.5F, 4.0F, 4.0F, 1.0F)
                .texOffs(138, 32).addBox(-6.0F, -11.0F, 1.0F, 12.0F, 3.0F, 2.0F)
                .texOffs(10, 32).addBox(-6.0F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(16, 32).addBox(-3.5F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(22, 32).addBox(-1.0F, -20.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(28, 32).addBox(1.5F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(34, 32).addBox(4.0F, -18.0F, 2.0F, 2.0F, 9.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(0, 20).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(202, 20).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(226, 20).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(52, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(104, 32).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(236, 32).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(222, 0).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(154, 20).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(178, 20).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(28, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(80, 32).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(220, 32).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
    }

    private static void illapa(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(104, 29).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(180, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(72, 41).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(146, 29).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(82, 41).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(148, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(16, 51).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(22, 51).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(6, 51).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(218, 0).addBox(-4.5F, -11.0F, -4.5F, 9.0F, 3.0F, 9.0F)
                .texOffs(182, 29).addBox(-3.5F, -15.0F, -3.5F, 7.0F, 4.0F, 7.0F)
                .texOffs(0, 51).addBox(-1.0F, -10.0F, -5.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(170, 41).addBox(-1.0F, -20.0F, -1.0F, 2.0F, 5.0F, 1.0F)
                .texOffs(244, 41).addBox(-3.0F, -16.0F, -1.0F, 4.0F, 2.0F, 1.0F)
                .texOffs(176, 41).addBox(1.0F, -23.0F, -1.0F, 2.0F, 5.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(28, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(24, 41).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(48, 41).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(128, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(80, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(146, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(198, 41).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(0, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(210, 29).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(0, 41).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(56, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(122, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(182, 41).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_cape = p_torso.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 28.0F, 1.0F)
                .texOffs(214, 41).addBox(-7.0F, 26.0F, -0.2F, 14.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -12.0F, 4.2F, 0.14F, 0.0F, 0.0F));
    }

    private static void supay(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(104, 29).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(208, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(24, 41).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(146, 29).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(34, 41).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(148, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(248, 41).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(0, 51).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(238, 41).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(152, 41).addBox(-7.0F, -9.0F, -2.0F, 3.0F, 3.0F, 3.0F)
                .texOffs(164, 41).addBox(4.0F, -9.0F, -2.0F, 3.0F, 3.0F, 3.0F)
                .texOffs(74, 41).addBox(-8.0F, -15.0F, -2.0F, 2.0F, 7.0F, 2.0F)
                .texOffs(82, 41).addBox(6.0F, -15.0F, -2.0F, 2.0F, 7.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(28, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(230, 29).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(0, 41).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(128, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(80, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(114, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(192, 41).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(0, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(182, 29).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(206, 29).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(56, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(90, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(176, 41).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_cape = p_torso.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 28.0F, 1.0F)
                .texOffs(208, 41).addBox(-7.0F, 26.0F, -0.2F, 14.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -12.0F, 4.2F, 0.14F, 0.0F, 0.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(180, 0).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 12.0F)
                .texOffs(138, 41).addBox(-2.0F, -2.0F, 11.0F, 4.0F, 4.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 11.0F, 3.0F, -0.6F, 0.0F, 0.0F));
    }

    private static void perun(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(104, 29).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(180, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(96, 41).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(146, 29).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(106, 41).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(148, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(56, 51).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(62, 51).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(46, 51).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(146, 41).addBox(-4.0F, -3.0F, -5.0F, 8.0F, 6.0F, 2.0F)
                .texOffs(214, 41).addBox(-3.0F, 3.0F, -5.0F, 6.0F, 3.0F, 2.0F)
                .texOffs(202, 29).addBox(-4.5F, -8.5F, -3.0F, 9.0F, 2.0F, 8.0F)
                .texOffs(218, 0).addBox(-4.5F, -10.0F, -4.5F, 9.0F, 3.0F, 9.0F)
                .texOffs(182, 29).addBox(-7.0F, -15.0F, -1.0F, 2.0F, 8.0F, 3.0F)
                .texOffs(192, 29).addBox(5.0F, -15.0F, -1.0F, 2.0F, 8.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(28, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(48, 41).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(72, 41).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(128, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(80, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(190, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(0, 51).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(0, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(0, 41).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(24, 41).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(56, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(166, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(230, 41).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_cape = p_torso.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 28.0F, 1.0F)
                .texOffs(16, 51).addBox(-7.0F, 26.0F, -0.2F, 14.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -12.0F, 4.2F, 0.14F, 0.0F, 0.0F));
    }

    private static void veles(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(142, 20).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(0, 20).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(96, 33).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(184, 20).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(106, 33).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F)
                .texOffs(150, 0).addBox(-9.0F, -15.0F, -4.0F, 18.0F, 5.0F, 10.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(70, 43).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(76, 43).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(60, 43).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(162, 33).addBox(-4.0F, -3.0F, -5.0F, 8.0F, 6.0F, 2.0F)
                .texOffs(12, 43).addBox(-3.0F, 3.0F, -5.0F, 6.0F, 3.0F, 2.0F)
                .texOffs(220, 20).addBox(-4.5F, -8.5F, -3.0F, 9.0F, 2.0F, 8.0F)
                .texOffs(244, 33).addBox(-7.0F, -9.0F, -2.0F, 3.0F, 3.0F, 3.0F)
                .texOffs(0, 43).addBox(4.0F, -9.0F, -2.0F, 3.0F, 3.0F, 3.0F)
                .texOffs(146, 33).addBox(-8.0F, -15.0F, -2.0F, 2.0F, 7.0F, 2.0F)
                .texOffs(154, 33).addBox(6.0F, -15.0F, -2.0F, 2.0F, 7.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(66, 20).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(48, 33).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(72, 33).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(118, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(206, 33).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(44, 43).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(38, 20).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(0, 33).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(24, 33).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(94, 20).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(182, 33).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(28, 43).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(206, 0).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 12.0F)
                .texOffs(230, 33).addBox(-2.0F, -2.0F, 11.0F, 4.0F, 4.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 11.0F, 3.0F, -0.6F, 0.0F, 0.0F));
    }

    private static void morana(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-6.0F, -13.0F, -3.0F, 12.0F, 13.0F, 7.0F)
                .texOffs(104, 29).addBox(-6.5F, -1.0F, -3.5F, 13.0F, 3.0F, 8.0F)
                .texOffs(210, 0).addBox(-6.0F, 2.0F, -3.2F, 12.0F, 6.0F, 7.0F)
                .texOffs(96, 41).addBox(-2.0F, 2.0F, -4.0F, 4.0F, 9.0F, 1.0F)
                .texOffs(218, 29).addBox(-5.0F, -13.5F, -3.5F, 10.0F, 3.0F, 8.0F)
                .texOffs(106, 41).addBox(-6.5F, -7.0F, -3.4F, 13.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(178, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(40, 51).addBox(-3.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(46, 51).addBox(1.0F, -5.0F, -4.6F, 2.0F, 1.0F, 1.0F)
                .texOffs(30, 51).addBox(-2.0F, -2.0F, -4.3F, 4.0F, 1.0F, 1.0F)
                .texOffs(146, 29).addBox(-4.5F, -8.8F, -3.5F, 9.0F, 2.0F, 9.0F)
                .texOffs(108, 0).addBox(-5.0F, -8.0F, 0.0F, 10.0F, 14.0F, 5.0F)
                .texOffs(182, 29).addBox(-4.5F, -10.0F, -4.5F, 9.0F, 2.0F, 9.0F)
                .texOffs(202, 41).addBox(-4.0F, -15.0F, -3.0F, 2.0F, 5.0F, 2.0F)
                .texOffs(146, 41).addBox(-1.0F, -17.0F, -3.0F, 2.0F, 7.0F, 2.0F)
                .texOffs(210, 41).addBox(2.0F, -15.0F, -3.0F, 2.0F, 5.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(28, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(48, 41).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(72, 41).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(-8.5F, -11.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(158, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(80, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(178, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(234, 41).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 15.0F, 5.0F)
                .texOffs(0, 29).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 5.0F, 7.0F)
                .texOffs(0, 41).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(24, 41).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(8.5F, -11.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(138, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 13.0F, 5.0F)
                .texOffs(56, 29).addBox(-3.0F, 8.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(154, 41).addBox(-3.0F, 8.0F, -3.2F, 6.0F, 1.0F, 6.0F)
                .texOffs(218, 41).addBox(-3.0F, 12.0F, -4.5F, 6.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_cape = p_torso.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 28.0F, 1.0F)
                .texOffs(0, 51).addBox(-7.0F, 26.0F, -0.2F, 14.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -12.0F, 4.2F, 0.14F, 0.0F, 0.0F));
    }
}
