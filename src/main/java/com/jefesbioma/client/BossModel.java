package com.jefesbioma.client;

import com.jefesbioma.BiomeBoss;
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

/** Modelos de las diez criaturas. */
public class BossModel extends HierarchicalModel<BiomeBoss> implements ArmedModel {
    public record Anim(String path, String type, float phase, float amount) { }

    public record Rig(String hand, float x, float y, float z, Anim[] anims) { }

    private final ModelPart root;
    private final Rig rig;
    private final List<ModelPart> animated = new ArrayList<>();

    public BossModel(ModelPart root, String form) {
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
    public void setupAnim(BiomeBoss boss, float limbSwing, float limbAmount, float age, float headYaw, float headPitch) {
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
            case "TREANT" -> new Rig("torso/arm_r", -2.0F, 17.0F, 0.0F, new Anim[] {
                    new Anim("torso", "idlez", 0.0F, 0.03F),
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F) });
            case "MUMMY" -> new Rig("torso/arm_r", -3.0F, 17.0F, -1.0F, new Anim[] {
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.5F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.6F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.03F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.5F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.6F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.03F),
                    new Anim("leg_r", "walk", 0.0F, 0.8F),
                    new Anim("leg_l", "walk", 3.1416F, 0.8F) });
            case "CRYSTAL" -> new Rig("torso/arm_r", -4.0F, 19.0F, 0.0F, new Anim[] {
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.5F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.6F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.03F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.5F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.6F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.03F),
                    new Anim("leg_r", "walk", 0.0F, 0.8F),
                    new Anim("leg_l", "walk", 3.1416F, 0.8F) });
            case "DEMON" -> new Rig("torso/arm_r", -2.0F, 16.0F, 0.0F, new Anim[] {
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.05F),
                    new Anim("torso/wing_r", "idley", 0.0F, 0.3F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.8F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.05F),
                    new Anim("torso/wing_l", "idley", 0.0F, -0.3F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F),
                    new Anim("tail", "idley", 0.0F, 0.3F),
                    new Anim("tail/tailtip", "idley", 1.0F, 0.35F) });
            case "DRAGON" -> new Rig("neck/neck2/head", 0.0F, 11.0F, -9.0F, new Anim[] {
                    new Anim("body/neck", "idlex", 0.0F, 0.08F),
                    new Anim("body/neck/neck2", "idlex", 1.0F, 0.08F),
                    new Anim("body/neck/neck2/head", "head", 0.0F, 0.6F),
                    new Anim("body/neck/neck2/head/jaw", "idlex", 2.0F, 0.12F),
                    new Anim("body/neck/neck2/head/jaw", "attack", 0.0F, -0.5F),
                    new Anim("body/wing_r", "idlez", 0.0F, 0.28F),
                    new Anim("body/wing_r/wingtip_r", "idlez", 1.0F, 0.22F),
                    new Anim("body/leg_r", "walk", 0.0F, 0.7F),
                    new Anim("body/hind_r", "walk", 3.1416F, 0.7F),
                    new Anim("body/wing_l", "idlez", 0.0F, -0.28F),
                    new Anim("body/wing_l/wingtip_l", "idlez", 1.0F, -0.22F),
                    new Anim("body/leg_l", "walk", 3.1416F, 0.7F),
                    new Anim("body/hind_l", "walk", 6.2832F, 0.7F),
                    new Anim("body/tail", "idley", 0.0F, 0.2F),
                    new Anim("body/tail/tail2", "idley", 0.8F, 0.25F),
                    new Anim("body/tail/tail2/tail3", "idley", 1.6F, 0.3F) });
            case "KRAKEN" -> new Rig("t0/t0b/t0c", 0.0F, 9.0F, 0.0F, new Anim[] {
                    new Anim("mantle", "idlez", 0.0F, 0.04F),
                    new Anim("mantle", "head", 0.0F, 0.3F),
                    new Anim("t0", "idlex", 0.0F, 0.14F),
                    new Anim("t0", "walk", 0.0F, 0.3F),
                    new Anim("t0/t0b", "idlex", 1.5F, 0.22F),
                    new Anim("t0/t0b/t0c", "idlex", 3.0F, 0.3F),
                    new Anim("t1", "idlex", 0.9F, 0.14F),
                    new Anim("t1", "walk", 3.1416F, 0.3F),
                    new Anim("t1", "attack", 0.0F, -0.9F),
                    new Anim("t1/t1b", "idlex", 2.4F, 0.22F),
                    new Anim("t1/t1b/t1c", "idlex", 3.9F, 0.3F),
                    new Anim("t2", "idlex", 1.8F, 0.14F),
                    new Anim("t2", "walk", 6.2832F, 0.3F),
                    new Anim("t2/t2b", "idlex", 3.3F, 0.22F),
                    new Anim("t2/t2b/t2c", "idlex", 4.8F, 0.3F),
                    new Anim("t3", "idlex", 2.7F, 0.14F),
                    new Anim("t3", "walk", 9.4248F, 0.3F),
                    new Anim("t3/t3b", "idlex", 4.2F, 0.22F),
                    new Anim("t3/t3b/t3c", "idlex", 5.7F, 0.3F),
                    new Anim("t4", "idlex", 3.6F, 0.14F),
                    new Anim("t4", "walk", 12.5664F, 0.3F),
                    new Anim("t4/t4b", "idlex", 5.1F, 0.22F),
                    new Anim("t4/t4b/t4c", "idlex", 6.6F, 0.3F),
                    new Anim("t5", "idlex", 4.5F, 0.14F),
                    new Anim("t5", "walk", 15.708F, 0.3F),
                    new Anim("t5/t5b", "idlex", 6.0F, 0.22F),
                    new Anim("t5/t5b/t5c", "idlex", 7.5F, 0.3F),
                    new Anim("t6", "idlex", 5.4F, 0.14F),
                    new Anim("t6", "walk", 18.8496F, 0.3F),
                    new Anim("t6", "attack", 0.0F, -0.9F),
                    new Anim("t6/t6b", "idlex", 6.9F, 0.22F),
                    new Anim("t6/t6b/t6c", "idlex", 8.4F, 0.3F),
                    new Anim("t7", "idlex", 6.3F, 0.14F),
                    new Anim("t7", "walk", 21.9911F, 0.3F),
                    new Anim("t7/t7b", "idlex", 7.8F, 0.22F),
                    new Anim("t7/t7b/t7c", "idlex", 9.3F, 0.3F) });
            case "SERPENT" -> new Rig("s0/s1/s2/s3/s4/s5/head", 0.0F, 9.0F, -9.0F, new Anim[] {
                    new Anim("s0", "idlez", 0.0F, 0.07F),
                    new Anim("s0", "idlex", 0.0F, 0.03F),
                    new Anim("s0/s1", "idlez", 0.8F, 0.07F),
                    new Anim("s0/s1", "idlex", 0.6F, 0.03F),
                    new Anim("s0/s1/s2", "idlez", 1.6F, 0.07F),
                    new Anim("s0/s1/s2", "idlex", 1.2F, 0.03F),
                    new Anim("s0/s1/s2/s3", "idlez", 2.4F, 0.07F),
                    new Anim("s0/s1/s2/s3", "idlex", 1.8F, 0.03F),
                    new Anim("s0/s1/s2/s3/s4", "idlez", 3.2F, 0.07F),
                    new Anim("s0/s1/s2/s3/s4", "idlex", 2.4F, 0.03F),
                    new Anim("s0/s1/s2/s3/s4/s5", "idlez", 4.0F, 0.07F),
                    new Anim("s0/s1/s2/s3/s4/s5", "idlex", 3.0F, 0.03F),
                    new Anim("s0/s1/s2/s3/s4/s5/head", "head", 0.0F, 0.7F),
                    new Anim("s0/s1/s2/s3/s4/s5/head", "attack", 0.0F, -0.6F),
                    new Anim("s0/s1/s2/s3/s4/s5/head/jaw", "idlex", 2.0F, 0.15F),
                    new Anim("s0/s1/s2/s3/s4/s5/head/jaw", "attack", 0.0F, 0.4F),
                    new Anim("s0/s1/s2/s3/s4/s5/head/frill_r", "idley", 0.0F, 0.15F),
                    new Anim("s0/s1/s2/s3/s4/s5/head/frill_l", "idley", 0.0F, -0.15F) });
            case "SPIDER" -> new Rig("thorax/head", 0.0F, 8.0F, -9.0F, new Anim[] {
                    new Anim("thorax/abdomen", "idlex", 0.0F, 0.05F),
                    new Anim("thorax/head", "head", 0.0F, 0.6F),
                    new Anim("thorax/head/fang_r", "idlex", 0.0F, 0.1F),
                    new Anim("thorax/head/fang_r", "attack", 0.0F, -0.8F),
                    new Anim("thorax/head/fang_l", "idlex", 0.0F, 0.1F),
                    new Anim("thorax/head/fang_l", "attack", 0.0F, -0.8F),
                    new Anim("thorax/l0_r", "walk", 0.0F, 0.2F),
                    new Anim("thorax/l0_r", "idlez", 0.0F, 0.04F),
                    new Anim("thorax/l0_l", "walk", 3.1416F, 0.2F),
                    new Anim("thorax/l0_l", "idlez", 0.0F, -0.04F),
                    new Anim("thorax/l1_r", "walk", 3.1416F, 0.2F),
                    new Anim("thorax/l1_r", "idlez", 1.0F, 0.04F),
                    new Anim("thorax/l1_l", "walk", 6.2832F, 0.2F),
                    new Anim("thorax/l1_l", "idlez", 1.0F, -0.04F),
                    new Anim("thorax/l2_r", "walk", 6.2832F, 0.2F),
                    new Anim("thorax/l2_r", "idlez", 2.0F, 0.04F),
                    new Anim("thorax/l2_l", "walk", 9.4248F, 0.2F),
                    new Anim("thorax/l2_l", "idlez", 2.0F, -0.04F),
                    new Anim("thorax/l3_r", "walk", 9.4248F, 0.2F),
                    new Anim("thorax/l3_r", "idlez", 3.0F, 0.04F),
                    new Anim("thorax/l3_l", "walk", 12.5664F, 0.2F),
                    new Anim("thorax/l3_l", "idlez", 3.0F, -0.04F) });
            case "WOLF" -> new Rig("chest/head", 0.0F, 10.0F, -11.0F, new Anim[] {
                    new Anim("chest/head", "head", 0.0F, 1.0F),
                    new Anim("chest/head", "attack", 0.0F, 0.5F),
                    new Anim("chest/head/jaw", "idlex", 0.0F, 0.1F),
                    new Anim("chest/leg_r", "walk", 0.0F, 0.8F),
                    new Anim("chest/leg_r", "attack", 0.0F, 0.9F),
                    new Anim("chest/rear/hind_r", "walk", 3.1416F, 0.8F),
                    new Anim("chest/leg_l", "walk", 3.1416F, 0.8F),
                    new Anim("chest/leg_l", "attack", 0.0F, 0.9F),
                    new Anim("chest/rear/hind_l", "walk", 6.2832F, 0.8F),
                    new Anim("chest/rear/tail", "idley", 0.0F, 0.35F) });
            case "SCARECROW" -> new Rig("torso/arm_r", -2.0F, 16.0F, 0.0F, new Anim[] {
                    new Anim("torso/head", "head", 0.0F, 1.0F),
                    new Anim("torso/arm_r", "walk", 0.0F, 0.6F),
                    new Anim("torso/arm_r", "attack", 0.0F, 1.7F),
                    new Anim("torso/arm_r", "idlez", 0.0F, 0.04F),
                    new Anim("leg_r", "walk", 0.0F, 0.9F),
                    new Anim("torso/arm_l", "walk", 3.1416F, 0.6F),
                    new Anim("torso/arm_l", "attack", 0.0F, 1.7F),
                    new Anim("torso/arm_l", "idlez", 0.0F, -0.04F),
                    new Anim("leg_l", "walk", 3.1416F, 0.9F) });
            default -> throw new IllegalArgumentException(form);
        };
    }

    public static LayerDefinition create(String form) {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        switch (form) {
            case "TREANT" -> treant(root);
            case "MUMMY" -> mummy(root);
            case "CRYSTAL" -> crystal(root);
            case "DEMON" -> demon(root);
            case "DRAGON" -> dragon(root);
            case "KRAKEN" -> kraken(root);
            case "SERPENT" -> serpent(root);
            case "SPIDER" -> spider(root);
            case "WOLF" -> wolf(root);
            case "SCARECROW" -> scarecrow(root);
            default -> throw new IllegalArgumentException(form);
        }
        int height = switch (form) {
            case "TREANT" -> 64;
            case "MUMMY" -> 64;
            case "CRYSTAL" -> 64;
            case "DEMON" -> 64;
            case "DRAGON" -> 128;
            case "KRAKEN" -> 64;
            case "SERPENT" -> 64;
            case "SPIDER" -> 64;
            case "WOLF" -> 64;
            case "SCARECROW" -> 64;
            default -> 256;
        };
        return LayerDefinition.create(mesh, 256, height);
    }

    private static void treant(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.0F, -9.0F, -4.0F, 12.0F, 11.0F, 8.0F)
                .texOffs(40, 0).addBox(-8.0F, -15.0F, -5.0F, 16.0F, 7.0F, 10.0F)
                .texOffs(68, 33).addBox(-6.0F, -16.0F, -4.0F, 12.0F, 1.0F, 8.0F)
                .texOffs(164, 33).addBox(-2.0F, -10.0F, -5.0F, 4.0F, 7.0F, 1.0F)
                .texOffs(72, 43).addBox(-1.0F, -9.0F, -5.5F, 2.0F, 4.0F, 1.0F)
                .texOffs(62, 33).addBox(-7.0F, -8.0F, -5.0F, 2.0F, 9.0F, 1.0F)
                .texOffs(174, 33).addBox(4.0F, -9.0F, -5.0F, 2.0F, 7.0F, 1.0F)
                .texOffs(32, 33).addBox(-4.0F, 2.0F, -4.0F, 8.0F, 3.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(200, 0).addBox(-4.0F, -8.0F, -5.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(92, 43).addBox(-3.0F, -5.0F, -6.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(98, 43).addBox(1.0F, -5.0F, -6.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(78, 43).addBox(-3.0F, -2.0F, -6.0F, 6.0F, 3.0F, 1.0F)
                .texOffs(168, 19).addBox(-5.0F, -9.0F, -5.0F, 10.0F, 2.0F, 8.0F),
                PartPose.offsetAndRotation(0.0F, -15.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_horn_r = p_head.addOrReplaceChild("horn_r", CubeListBuilder.create()
                .texOffs(160, 19).addBox(-1.0F, -10.0F, -1.0F, 2.0F, 10.0F, 2.0F)
                .texOffs(128, 33).addBox(-3.0F, -14.0F, -3.0F, 5.0F, 4.0F, 5.0F),
                PartPose.offsetAndRotation(-3.0F, -8.0F, 0.0F, 0.0F, 0.0F, -0.55F));
        PartDefinition p_twig_r = p_horn_r.addOrReplaceChild("twig_r", CubeListBuilder.create()
                .texOffs(156, 33).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F)
                .texOffs(196, 33).addBox(-2.0F, -10.0F, -2.0F, 4.0F, 3.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.0F, 0.0F, -0.8F));
        PartDefinition p_horn_l = p_head.addOrReplaceChild("horn_l", CubeListBuilder.create()
                .texOffs(152, 19).addBox(-1.0F, -10.0F, -1.0F, 2.0F, 10.0F, 2.0F)
                .texOffs(108, 33).addBox(-2.0F, -14.0F, -3.0F, 5.0F, 4.0F, 5.0F),
                PartPose.offsetAndRotation(3.0F, -8.0F, 0.0F, 0.0F, 0.0F, 0.55F));
        PartDefinition p_twig_l = p_horn_l.addOrReplaceChild("twig_l", CubeListBuilder.create()
                .texOffs(148, 33).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F)
                .texOffs(180, 33).addBox(-2.0F, -10.0F, -2.0F, 4.0F, 3.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.0F, 0.0F, 0.8F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(30, 19).addBox(-4.0F, -4.0F, -4.0F, 7.0F, 6.0F, 8.0F)
                .texOffs(76, 19).addBox(-3.0F, 1.0F, -2.0F, 4.0F, 9.0F, 4.0F)
                .texOffs(122, 0).addBox(-5.0F, 9.0F, -4.0F, 7.0F, 9.0F, 8.0F)
                .texOffs(0, 33).addBox(-6.0F, -5.0F, -4.0F, 8.0F, 2.0F, 8.0F)
                .texOffs(56, 43).addBox(-4.0F, 18.0F, -3.0F, 2.0F, 3.0F, 2.0F)
                .texOffs(64, 43).addBox(0.0F, 18.0F, -1.0F, 2.0F, 3.0F, 2.0F)
                .texOffs(216, 33).addBox(-4.0F, 2.0F, -3.0F, 1.0F, 6.0F, 1.0F),
                PartPose.offsetAndRotation(-10.0F, -12.0F, 0.0F, -0.1F, 0.0F, 0.12F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(0, 19).addBox(-3.0F, -4.0F, -4.0F, 7.0F, 6.0F, 8.0F)
                .texOffs(60, 19).addBox(-1.0F, 1.0F, -2.0F, 4.0F, 9.0F, 4.0F)
                .texOffs(92, 0).addBox(-2.0F, 9.0F, -4.0F, 7.0F, 9.0F, 8.0F)
                .texOffs(204, 19).addBox(-2.0F, -5.0F, -4.0F, 8.0F, 2.0F, 8.0F)
                .texOffs(40, 43).addBox(2.0F, 18.0F, -3.0F, 2.0F, 3.0F, 2.0F)
                .texOffs(48, 43).addBox(-2.0F, 18.0F, -1.0F, 2.0F, 3.0F, 2.0F)
                .texOffs(212, 33).addBox(3.0F, 2.0F, -3.0F, 1.0F, 6.0F, 1.0F),
                PartPose.offsetAndRotation(10.0F, -12.0F, 0.0F, -0.1F, 0.0F, -0.12F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(176, 0).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 11.0F, 6.0F)
                .texOffs(122, 19).addBox(-4.0F, 8.0F, -4.0F, 7.0F, 4.0F, 8.0F)
                .texOffs(0, 43).addBox(-5.0F, 10.0F, -7.0F, 3.0F, 2.0F, 4.0F)
                .texOffs(14, 43).addBox(-1.0F, 10.0F, -7.0F, 3.0F, 2.0F, 4.0F)
                .texOffs(34, 43).addBox(-3.0F, 0.0F, -3.5F, 2.0F, 5.0F, 1.0F),
                PartPose.offsetAndRotation(-4.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(152, 0).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 11.0F, 6.0F)
                .texOffs(92, 19).addBox(-3.0F, 8.0F, -4.0F, 7.0F, 4.0F, 8.0F)
                .texOffs(220, 33).addBox(2.0F, 10.0F, -7.0F, 3.0F, 2.0F, 4.0F)
                .texOffs(234, 33).addBox(-2.0F, 10.0F, -7.0F, 3.0F, 2.0F, 4.0F)
                .texOffs(28, 43).addBox(1.0F, 0.0F, -3.5F, 2.0F, 5.0F, 1.0F),
                PartPose.offsetAndRotation(4.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
    }

    private static void mummy(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.0F, -13.0F, -5.0F, 14.0F, 12.0F, 10.0F)
                .texOffs(84, 22).addBox(-8.0F, -15.0F, -4.0F, 16.0F, 4.0F, 9.0F)
                .texOffs(52, 37).addBox(-5.0F, -1.0F, -4.0F, 10.0F, 4.0F, 8.0F)
                .texOffs(32, 22).addBox(-7.5F, -9.0F, -5.5F, 15.0F, 2.0F, 11.0F)
                .texOffs(0, 37).addBox(-7.5F, -4.0F, -5.5F, 15.0F, 1.0F, 11.0F)
                .texOffs(146, 49).addBox(-2.0F, -7.0F, -6.0F, 4.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 14.0F, 0.0F, 0.18F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 22).addBox(-4.0F, -7.0F, -6.0F, 8.0F, 7.0F, 8.0F)
                .texOffs(200, 37).addBox(-4.5F, -6.0F, -6.5F, 9.0F, 2.0F, 9.0F)
                .texOffs(156, 49).addBox(-3.0F, -4.0F, -7.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(162, 49).addBox(1.0F, -4.0F, -7.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(112, 49).addBox(-3.0F, -10.0F, -3.0F, 6.0F, 3.0F, 5.0F)
                .texOffs(134, 49).addBox(-1.0F, -13.0F, -2.0F, 3.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, -4.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(212, 0).addBox(-5.0F, -3.0F, -4.0F, 8.0F, 7.0F, 8.0F)
                .texOffs(178, 37).addBox(-4.0F, 3.0F, -3.0F, 5.0F, 6.0F, 6.0F)
                .texOffs(88, 0).addBox(-8.0F, 8.0F, -5.0F, 10.0F, 11.0F, 10.0F)
                .texOffs(178, 22).addBox(-8.5F, 11.0F, -5.5F, 11.0F, 2.0F, 11.0F)
                .texOffs(86, 49).addBox(-4.5F, 5.0F, -3.5F, 6.0F, 1.0F, 7.0F),
                PartPose.offsetAndRotation(-9.0F, -12.0F, -1.0F, -0.35F, 0.0F, 0.15F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(180, 0).addBox(-3.0F, -3.0F, -4.0F, 8.0F, 7.0F, 8.0F)
                .texOffs(156, 37).addBox(-1.0F, 3.0F, -3.0F, 5.0F, 6.0F, 6.0F)
                .texOffs(48, 0).addBox(-2.0F, 8.0F, -5.0F, 10.0F, 11.0F, 10.0F)
                .texOffs(134, 22).addBox(-2.5F, 11.0F, -5.5F, 11.0F, 2.0F, 11.0F)
                .texOffs(60, 49).addBox(-1.5F, 5.0F, -3.5F, 6.0F, 1.0F, 7.0F),
                PartPose.offsetAndRotation(9.0F, -12.0F, -1.0F, -0.35F, 0.0F, -0.15F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(154, 0).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 9.0F, 7.0F)
                .texOffs(122, 37).addBox(-4.0F, 6.0F, -5.0F, 8.0F, 3.0F, 9.0F)
                .texOffs(30, 49).addBox(-3.5F, 3.0F, -3.5F, 7.0F, 1.0F, 8.0F),
                PartPose.offsetAndRotation(-4.5F, 15.0F, 1.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(128, 0).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 9.0F, 7.0F)
                .texOffs(88, 37).addBox(-4.0F, 6.0F, -5.0F, 8.0F, 3.0F, 9.0F)
                .texOffs(0, 49).addBox(-3.5F, 3.0F, -3.5F, 7.0F, 1.0F, 8.0F),
                PartPose.offsetAndRotation(4.5F, 15.0F, 1.0F, 0.0F, 0.0F, 0.0F));
    }

    private static void crystal(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-9.0F, -15.0F, -6.0F, 18.0F, 11.0F, 12.0F)
                .texOffs(28, 23).addBox(-6.0F, -4.0F, -4.0F, 12.0F, 6.0F, 9.0F)
                .texOffs(0, 40).addBox(-10.0F, -17.0F, -4.0F, 20.0F, 3.0F, 10.0F)
                .texOffs(170, 40).addBox(-1.0F, -13.0F, -7.0F, 2.0F, 8.0F, 1.0F)
                .texOffs(236, 40).addBox(-3.0F, -11.0F, -7.0F, 6.0F, 2.0F, 1.0F)
                .texOffs(228, 40).addBox(-7.0F, -8.0F, -6.5F, 3.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 13.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_spike_r = p_torso.addOrReplaceChild("spike_r", CubeListBuilder.create()
                .texOffs(86, 23).addBox(-2.0F, -11.0F, -2.0F, 4.0F, 11.0F, 4.0F)
                .texOffs(208, 40).addBox(-1.0F, -14.0F, -1.0F, 2.0F, 3.0F, 2.0F),
                PartPose.offsetAndRotation(-7.0F, -16.0F, 1.0F, -0.25F, 0.0F, -0.45F));
        PartDefinition p_spikeb_r = p_torso.addOrReplaceChild("spikeb_r", CubeListBuilder.create()
                .texOffs(72, 40).addBox(-1.5F, -10.0F, -1.5F, 3.0F, 10.0F, 3.0F),
                PartPose.offsetAndRotation(-4.0F, -14.0F, 5.0F, -0.8F, 0.0F, -0.25F));
        PartDefinition p_spikec_r = p_torso.addOrReplaceChild("spikec_r", CubeListBuilder.create()
                .texOffs(124, 40).addBox(-1.0F, -7.0F, -1.0F, 3.0F, 7.0F, 3.0F),
                PartPose.offsetAndRotation(-9.0F, -13.0F, 0.0F, 0.0F, 0.0F, -1.1F));
        PartDefinition p_spike_l = p_torso.addOrReplaceChild("spike_l", CubeListBuilder.create()
                .texOffs(70, 23).addBox(-2.0F, -11.0F, -2.0F, 4.0F, 11.0F, 4.0F)
                .texOffs(200, 40).addBox(-1.0F, -14.0F, -1.0F, 2.0F, 3.0F, 2.0F),
                PartPose.offsetAndRotation(7.0F, -16.0F, 1.0F, -0.25F, 0.0F, 0.45F));
        PartDefinition p_spikeb_l = p_torso.addOrReplaceChild("spikeb_l", CubeListBuilder.create()
                .texOffs(60, 40).addBox(-1.5F, -10.0F, -1.5F, 3.0F, 10.0F, 3.0F),
                PartPose.offsetAndRotation(4.0F, -14.0F, 5.0F, -0.8F, 0.0F, 0.25F));
        PartDefinition p_spikec_l = p_torso.addOrReplaceChild("spikec_l", CubeListBuilder.create()
                .texOffs(112, 40).addBox(-2.0F, -7.0F, -1.0F, 3.0F, 7.0F, 3.0F),
                PartPose.offsetAndRotation(9.0F, -13.0F, 0.0F, 0.0F, 0.0F, 1.1F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(178, 23).addBox(-4.0F, -6.0F, -4.0F, 8.0F, 7.0F, 7.0F)
                .texOffs(136, 40).addBox(-5.0F, -7.0F, -4.5F, 10.0F, 2.0F, 7.0F)
                .texOffs(250, 40).addBox(-3.0F, -4.0F, -5.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(0, 53).addBox(1.0F, -4.0F, -5.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(176, 40).addBox(-1.0F, -11.0F, -1.0F, 2.0F, 5.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -15.0F, -5.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(178, 0).addBox(-5.0F, -4.0F, -5.0F, 9.0F, 8.0F, 10.0F)
                .texOffs(232, 23).addBox(-4.0F, 3.0F, -3.0F, 6.0F, 8.0F, 6.0F)
                .texOffs(100, 0).addBox(-7.0F, 9.0F, -5.0F, 10.0F, 12.0F, 10.0F)
                .texOffs(98, 40).addBox(-9.0F, 11.0F, -2.0F, 3.0F, 6.0F, 4.0F)
                .texOffs(192, 40).addBox(-6.0F, 12.0F, -6.0F, 3.0F, 5.0F, 1.0F),
                PartPose.offsetAndRotation(-12.0F, -13.0F, 0.0F, -0.1F, 0.0F, 0.1F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(140, 0).addBox(-4.0F, -4.0F, -5.0F, 9.0F, 8.0F, 10.0F)
                .texOffs(208, 23).addBox(-2.0F, 3.0F, -3.0F, 6.0F, 8.0F, 6.0F)
                .texOffs(60, 0).addBox(-3.0F, 9.0F, -5.0F, 10.0F, 12.0F, 10.0F)
                .texOffs(84, 40).addBox(6.0F, 11.0F, -2.0F, 3.0F, 6.0F, 4.0F)
                .texOffs(184, 40).addBox(3.0F, 12.0F, -6.0F, 3.0F, 5.0F, 1.0F),
                PartPose.offsetAndRotation(12.0F, -13.0F, 0.0F, -0.1F, 0.0F, -0.1F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(0, 23).addBox(-3.0F, 0.0F, -3.0F, 7.0F, 10.0F, 7.0F)
                .texOffs(140, 23).addBox(-4.0F, 6.0F, -5.0F, 9.0F, 4.0F, 10.0F)
                .texOffs(222, 40).addBox(-1.0F, 2.0F, -4.0F, 2.0F, 4.0F, 1.0F),
                PartPose.offsetAndRotation(-5.0F, 14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(216, 0).addBox(-4.0F, 0.0F, -3.0F, 7.0F, 10.0F, 7.0F)
                .texOffs(102, 23).addBox(-5.0F, 6.0F, -5.0F, 9.0F, 4.0F, 10.0F)
                .texOffs(216, 40).addBox(-1.0F, 2.0F, -4.0F, 2.0F, 4.0F, 1.0F),
                PartPose.offsetAndRotation(5.0F, 14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
    }

    private static void demon(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-5.0F, -4.0F, -3.0F, 10.0F, 8.0F, 7.0F)
                .texOffs(0, 0).addBox(-8.0F, -14.0F, -5.0F, 16.0F, 11.0F, 10.0F)
                .texOffs(152, 34).addBox(-2.0F, -11.0F, -6.0F, 4.0F, 6.0F, 1.0F)
                .texOffs(134, 21).addBox(-9.0F, -15.0F, -4.0F, 18.0F, 2.0F, 8.0F)
                .texOffs(194, 34).addBox(-1.0F, -13.0F, 5.0F, 2.0F, 3.0F, 3.0F)
                .texOffs(204, 34).addBox(-1.0F, -7.0F, 4.0F, 2.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(86, 44).addBox(-3.0F, -5.0F, -5.0F, 2.0F, 1.0F, 1.0F)
                .texOffs(92, 44).addBox(1.0F, -5.0F, -5.0F, 2.0F, 1.0F, 1.0F)
                .texOffs(72, 44).addBox(-3.0F, -2.0F, -5.0F, 6.0F, 2.0F, 1.0F)
                .texOffs(116, 34).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 2.0F, 5.0F),
                PartPose.offsetAndRotation(0.0F, -15.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_horn_r = p_head.addOrReplaceChild("horn_r", CubeListBuilder.create()
                .texOffs(178, 34).addBox(-5.0F, -2.0F, -1.0F, 5.0F, 3.0F, 3.0F)
                .texOffs(92, 34).addBox(-6.0F, -7.0F, -1.0F, 2.0F, 6.0F, 2.0F)
                .texOffs(68, 44).addBox(-6.0F, -10.0F, -1.0F, 1.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(-4.0F, -7.0F, 0.0F, 0.0F, 0.0F, 0.15F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(78, 21).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(118, 21).addBox(-3.0F, 3.0F, -2.0F, 4.0F, 7.0F, 4.0F)
                .texOffs(166, 0).addBox(-4.0F, 8.0F, -3.0F, 6.0F, 8.0F, 6.0F)
                .texOffs(52, 44).addBox(-4.0F, 16.0F, -3.0F, 1.0F, 3.0F, 1.0F)
                .texOffs(56, 44).addBox(-1.0F, 16.0F, -3.0F, 1.0F, 3.0F, 1.0F)
                .texOffs(60, 44).addBox(1.0F, 16.0F, -3.0F, 1.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(-10.0F, -12.0F, 0.0F, -0.2F, 0.0F, 0.3F));
        PartDefinition p_wing_r = p_torso.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(0, 44).addBox(-18.0F, -10.0F, 0.0F, 18.0F, 2.0F, 2.0F)
                .texOffs(64, 0).addBox(-18.0F, -8.0F, 0.5F, 5.0F, 17.0F, 1.0F)
                .texOffs(40, 21).addBox(-13.0F, -8.0F, 0.5F, 6.0F, 12.0F, 1.0F)
                .texOffs(68, 34).addBox(-7.0F, -8.0F, 0.5F, 7.0F, 9.0F, 1.0F)
                .texOffs(108, 34).addBox(-19.0F, -14.0F, 0.0F, 2.0F, 6.0F, 2.0F),
                PartPose.offsetAndRotation(-5.0F, -11.0F, 5.0F, 0.0F, 0.45F, 0.28F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(212, 0).addBox(-3.0F, 0.0F, -3.0F, 5.0F, 8.0F, 6.0F)
                .texOffs(36, 34).addBox(-3.0F, 6.0F, 0.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(214, 21).addBox(-4.0F, 11.0F, -4.0F, 6.0F, 2.0F, 8.0F),
                PartPose.offsetAndRotation(-4.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_horn_l = p_head.addOrReplaceChild("horn_l", CubeListBuilder.create()
                .texOffs(162, 34).addBox(0.0F, -2.0F, -1.0F, 5.0F, 3.0F, 3.0F)
                .texOffs(84, 34).addBox(4.0F, -7.0F, -1.0F, 2.0F, 6.0F, 2.0F)
                .texOffs(64, 44).addBox(5.0F, -10.0F, -1.0F, 1.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(4.0F, -7.0F, 0.0F, 0.0F, 0.0F, -0.15F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(54, 21).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(102, 21).addBox(-1.0F, 3.0F, -2.0F, 4.0F, 7.0F, 4.0F)
                .texOffs(142, 0).addBox(-2.0F, 8.0F, -3.0F, 6.0F, 8.0F, 6.0F)
                .texOffs(40, 44).addBox(3.0F, 16.0F, -3.0F, 1.0F, 3.0F, 1.0F)
                .texOffs(44, 44).addBox(0.0F, 16.0F, -3.0F, 1.0F, 3.0F, 1.0F)
                .texOffs(48, 44).addBox(-2.0F, 16.0F, -3.0F, 1.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(10.0F, -12.0F, 0.0F, -0.2F, 0.0F, -0.3F));
        PartDefinition p_wing_l = p_torso.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(214, 34).addBox(0.0F, -10.0F, 0.0F, 18.0F, 2.0F, 2.0F)
                .texOffs(52, 0).addBox(13.0F, -8.0F, 0.5F, 5.0F, 17.0F, 1.0F)
                .texOffs(26, 21).addBox(7.0F, -8.0F, 0.5F, 6.0F, 12.0F, 1.0F)
                .texOffs(52, 34).addBox(0.0F, -8.0F, 0.5F, 7.0F, 9.0F, 1.0F)
                .texOffs(100, 34).addBox(17.0F, -14.0F, 0.0F, 2.0F, 6.0F, 2.0F),
                PartPose.offsetAndRotation(5.0F, -11.0F, 5.0F, 0.0F, -0.45F, -0.28F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(190, 0).addBox(-2.0F, 0.0F, -3.0F, 5.0F, 8.0F, 6.0F)
                .texOffs(20, 34).addBox(-1.0F, 6.0F, 0.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(186, 21).addBox(-2.0F, 11.0F, -4.0F, 6.0F, 2.0F, 8.0F),
                PartPose.offsetAndRotation(4.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(0, 21).addBox(-1.5F, -1.0F, 0.0F, 3.0F, 3.0F, 10.0F),
                PartPose.offsetAndRotation(0.0F, 11.0F, 3.0F, -0.7F, 0.0F, 0.0F));
        PartDefinition p_tailtip = p_tail.addOrReplaceChild("tailtip", CubeListBuilder.create()
                .texOffs(0, 34).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 8.0F)
                .texOffs(138, 34).addBox(-2.0F, -2.0F, 7.0F, 4.0F, 4.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 10.0F, 0.5F, 0.0F, 0.0F));
    }

    private static void dragon(PartDefinition root) {
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.0F, -5.0F, -10.0F, 12.0F, 10.0F, 20.0F)
                .texOffs(64, 0).addBox(-4.0F, 3.0F, -9.0F, 8.0F, 3.0F, 18.0F)
                .texOffs(0, 66).addBox(-1.0F, -8.0F, -7.0F, 2.0F, 3.0F, 3.0F)
                .texOffs(10, 66).addBox(-1.0F, -8.0F, -1.0F, 2.0F, 3.0F, 3.0F)
                .texOffs(20, 66).addBox(-1.0F, -8.0F, 5.0F, 2.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 13.0F, 0.0F, -0.12F, 0.0F, 0.0F));
        PartDefinition p_neck = p_body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(0, 30).addBox(-3.0F, -3.0F, -8.0F, 6.0F, 6.0F, 9.0F)
                .texOffs(46, 66).addBox(-1.0F, -5.0F, -6.0F, 2.0F, 2.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, -2.0F, -9.0F, -0.65F, 0.0F, 0.0F));
        PartDefinition p_neck2 = p_neck.addOrReplaceChild("neck2", CubeListBuilder.create()
                .texOffs(226, 30).addBox(-2.5F, -3.0F, -7.0F, 5.0F, 5.0F, 8.0F)
                .texOffs(56, 66).addBox(-1.0F, -5.0F, -5.0F, 2.0F, 2.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, -0.15F, 0.0F, 0.0F));
        PartDefinition p_head = p_neck2.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(202, 0).addBox(-4.0F, -5.0F, -7.0F, 8.0F, 7.0F, 8.0F)
                .texOffs(120, 56).addBox(-3.0F, -2.0F, -13.0F, 6.0F, 3.0F, 6.0F)
                .texOffs(86, 66).addBox(-4.5F, -3.0F, -6.0F, 1.0F, 2.0F, 3.0F)
                .texOffs(94, 66).addBox(3.5F, -3.0F, -6.0F, 1.0F, 2.0F, 3.0F)
                .texOffs(186, 66).addBox(-3.0F, -3.0F, -7.5F, 2.0F, 1.0F, 1.0F)
                .texOffs(192, 66).addBox(1.0F, -3.0F, -7.5F, 2.0F, 1.0F, 1.0F)
                .texOffs(178, 66).addBox(-3.0F, 1.0F, -13.0F, 1.0F, 2.0F, 1.0F)
                .texOffs(182, 66).addBox(2.0F, 1.0F, -13.0F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -7.0F, 0.85F, 0.0F, 0.0F));
        PartDefinition p_jaw = p_head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(0, 45).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 2.0F, 9.0F),
                PartPose.offsetAndRotation(0.0F, 2.0F, -4.0F, 0.3F, 0.0F, 0.0F));
        PartDefinition p_horn_r = p_head.addOrReplaceChild("horn_r", CubeListBuilder.create()
                .texOffs(52, 45).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 9.0F),
                PartPose.offsetAndRotation(-3.0F, -5.0F, 0.0F, 0.45F, -0.3F, 0.0F));
        PartDefinition p_wing_r = p_body.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(190, 56).addBox(-20.0F, -1.0F, -1.0F, 20.0F, 3.0F, 3.0F)
                .texOffs(164, 30).addBox(-19.0F, 0.0F, 2.0F, 19.0F, 1.0F, 12.0F),
                PartPose.offsetAndRotation(-6.0F, -4.0F, -4.0F, 0.0F, 0.25F, 0.5F));
        PartDefinition p_wingtip_r = p_wing_r.addOrReplaceChild("wingtip_r", CubeListBuilder.create()
                .texOffs(140, 66).addBox(-17.0F, -1.0F, -1.0F, 17.0F, 2.0F, 2.0F)
                .texOffs(146, 45).addBox(-16.0F, 0.0F, 1.0F, 16.0F, 1.0F, 9.0F)
                .texOffs(38, 66).addBox(-18.0F, -3.0F, -1.0F, 2.0F, 4.0F, 2.0F),
                PartPose.offsetAndRotation(-20.0F, 0.0F, 0.0F, 0.0F, -0.15F, -0.75F));
        PartDefinition p_leg_r = p_body.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(80, 30).addBox(-3.0F, -2.0F, -3.0F, 5.0F, 8.0F, 6.0F)
                .texOffs(0, 56).addBox(-2.0F, 5.0F, -2.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(94, 56).addBox(-3.0F, 10.0F, -5.0F, 6.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(-7.0F, 1.0F, -6.0F, 0.12F, 0.0F, 0.0F));
        PartDefinition p_hind_r = p_body.addOrReplaceChild("hind_r", CubeListBuilder.create()
                .texOffs(176, 0).addBox(-3.0F, -3.0F, -4.0F, 5.0F, 9.0F, 8.0F)
                .texOffs(212, 45).addBox(-2.0F, 5.0F, 0.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(42, 56).addBox(-3.0F, 9.0F, -3.0F, 6.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(-7.0F, 0.0F, 7.0F, 0.12F, 0.0F, 0.0F));
        PartDefinition p_horn_l = p_head.addOrReplaceChild("horn_l", CubeListBuilder.create()
                .texOffs(30, 45).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 9.0F),
                PartPose.offsetAndRotation(3.0F, -5.0F, 0.0F, 0.45F, 0.3F, 0.0F));
        PartDefinition p_wing_l = p_body.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(144, 56).addBox(0.0F, -1.0F, -1.0F, 20.0F, 3.0F, 3.0F)
                .texOffs(102, 30).addBox(0.0F, 0.0F, 2.0F, 19.0F, 1.0F, 12.0F),
                PartPose.offsetAndRotation(6.0F, -4.0F, -4.0F, 0.0F, -0.25F, -0.5F));
        PartDefinition p_wingtip_l = p_wing_l.addOrReplaceChild("wingtip_l", CubeListBuilder.create()
                .texOffs(102, 66).addBox(0.0F, -1.0F, -1.0F, 17.0F, 2.0F, 2.0F)
                .texOffs(96, 45).addBox(0.0F, 0.0F, 1.0F, 16.0F, 1.0F, 9.0F)
                .texOffs(30, 66).addBox(16.0F, -3.0F, -1.0F, 2.0F, 4.0F, 2.0F),
                PartPose.offsetAndRotation(20.0F, 0.0F, 0.0F, 0.0F, 0.15F, 0.75F));
        PartDefinition p_leg_l = p_body.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(58, 30).addBox(-2.0F, -2.0F, -3.0F, 5.0F, 8.0F, 6.0F)
                .texOffs(228, 45).addBox(-2.0F, 5.0F, -2.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(68, 56).addBox(-3.0F, 10.0F, -5.0F, 6.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(7.0F, 1.0F, -6.0F, 0.12F, 0.0F, 0.0F));
        PartDefinition p_hind_l = p_body.addOrReplaceChild("hind_l", CubeListBuilder.create()
                .texOffs(150, 0).addBox(-2.0F, -3.0F, -4.0F, 5.0F, 9.0F, 8.0F)
                .texOffs(196, 45).addBox(-2.0F, 5.0F, 0.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(16, 56).addBox(-3.0F, 9.0F, -3.0F, 6.0F, 2.0F, 7.0F),
                PartPose.offsetAndRotation(7.0F, 0.0F, 7.0F, 0.12F, 0.0F, 0.0F));
        PartDefinition p_tail = p_body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-3.0F, -3.0F, 0.0F, 6.0F, 6.0F, 11.0F)
                .texOffs(66, 66).addBox(-1.0F, -5.0F, 4.0F, 2.0F, 2.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 10.0F, -0.25F, 0.0F, 0.0F));
        PartDefinition p_tail2 = p_tail.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(30, 30).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 10.0F)
                .texOffs(76, 66).addBox(-1.0F, -4.0F, 4.0F, 2.0F, 2.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 11.0F, -0.2F, 0.0F, 0.0F));
        PartDefinition p_tail3 = p_tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(74, 45).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 9.0F)
                .texOffs(236, 56).addBox(-3.0F, -1.0F, 7.0F, 6.0F, 2.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 10.0F, 0.3F, 0.0F, 0.0F));
    }

    private static void kraken(PartDefinition root) {
        PartDefinition p_mantle = root.addOrReplaceChild("mantle", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.0F, -14.0F, -6.0F, 14.0F, 14.0F, 12.0F)
                .texOffs(20, 26).addBox(-5.0F, -18.0F, -5.0F, 10.0F, 4.0F, 10.0F)
                .texOffs(52, 0).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 4.0F, 12.0F)
                .texOffs(6, 42).addBox(-5.0F, -7.0F, -7.0F, 3.0F, 3.0F, 1.0F)
                .texOffs(14, 42).addBox(2.0F, -7.0F, -7.0F, 3.0F, 3.0F, 1.0F)
                .texOffs(22, 42).addBox(-6.0F, -10.0F, -7.0F, 5.0F, 2.0F, 1.0F)
                .texOffs(34, 42).addBox(1.0F, -10.0F, -7.0F, 5.0F, 2.0F, 1.0F)
                .texOffs(0, 42).addBox(-1.0F, -15.0F, -7.0F, 2.0F, 7.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_t0 = root.addOrReplaceChild("t0", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 11.0F, 5.0F)
                .texOffs(46, 42).addBox(-1.0F, 2.0F, -3.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(52, 42).addBox(-1.0F, 6.0F, -3.0F, 2.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(-1.9F, 11.0F, -4.6F, -1.15F, 0.3927F, 0.0F));
        PartDefinition p_t0b = p_t0.addOrReplaceChild("t0b", CubeListBuilder.create()
                .texOffs(60, 26).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F)
                .texOffs(142, 42).addBox(-0.5F, 3.0F, -2.5F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 0.55F, 0.0F, 0.0F));
        PartDefinition p_t0c = p_t0b.addOrReplaceChild("t0c", CubeListBuilder.create()
                .texOffs(188, 26).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 9.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.7F, 0.0F, 0.0F));
        PartDefinition p_t1 = root.addOrReplaceChild("t1", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 11.0F, 5.0F)
                .texOffs(58, 42).addBox(-1.0F, 2.0F, -3.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(64, 42).addBox(-1.0F, 6.0F, -3.0F, 2.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(-4.6F, 9.0F, -1.9F, -2.0F, 1.1781F, 0.0F));
        PartDefinition p_t1b = p_t1.addOrReplaceChild("t1b", CubeListBuilder.create()
                .texOffs(76, 26).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F)
                .texOffs(146, 42).addBox(-0.5F, 3.0F, -2.5F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, -1.0F, 0.0F, 0.0F));
        PartDefinition p_t1c = p_t1b.addOrReplaceChild("t1c", CubeListBuilder.create()
                .texOffs(196, 26).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 9.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -1.1F, 0.0F, 0.0F));
        PartDefinition p_t2 = root.addOrReplaceChild("t2", CubeListBuilder.create()
                .texOffs(140, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 11.0F, 5.0F)
                .texOffs(70, 42).addBox(-1.0F, 2.0F, -3.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(76, 42).addBox(-1.0F, 6.0F, -3.0F, 2.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(-4.6F, 11.0F, 1.9F, -1.15F, 1.9635F, 0.0F));
        PartDefinition p_t2b = p_t2.addOrReplaceChild("t2b", CubeListBuilder.create()
                .texOffs(92, 26).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F)
                .texOffs(150, 42).addBox(-0.5F, 3.0F, -2.5F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 0.55F, 0.0F, 0.0F));
        PartDefinition p_t2c = p_t2b.addOrReplaceChild("t2c", CubeListBuilder.create()
                .texOffs(204, 26).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 9.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.7F, 0.0F, 0.0F));
        PartDefinition p_t3 = root.addOrReplaceChild("t3", CubeListBuilder.create()
                .texOffs(160, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 11.0F, 5.0F)
                .texOffs(82, 42).addBox(-1.0F, 2.0F, -3.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(88, 42).addBox(-1.0F, 6.0F, -3.0F, 2.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(-1.9F, 11.0F, 4.6F, -1.15F, 2.7489F, 0.0F));
        PartDefinition p_t3b = p_t3.addOrReplaceChild("t3b", CubeListBuilder.create()
                .texOffs(108, 26).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F)
                .texOffs(154, 42).addBox(-0.5F, 3.0F, -2.5F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 0.55F, 0.0F, 0.0F));
        PartDefinition p_t3c = p_t3b.addOrReplaceChild("t3c", CubeListBuilder.create()
                .texOffs(212, 26).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 9.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.7F, 0.0F, 0.0F));
        PartDefinition p_t4 = root.addOrReplaceChild("t4", CubeListBuilder.create()
                .texOffs(180, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 11.0F, 5.0F)
                .texOffs(94, 42).addBox(-1.0F, 2.0F, -3.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(100, 42).addBox(-1.0F, 6.0F, -3.0F, 2.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(1.9F, 11.0F, 4.6F, -1.15F, 3.5343F, 0.0F));
        PartDefinition p_t4b = p_t4.addOrReplaceChild("t4b", CubeListBuilder.create()
                .texOffs(124, 26).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F)
                .texOffs(158, 42).addBox(-0.5F, 3.0F, -2.5F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 0.55F, 0.0F, 0.0F));
        PartDefinition p_t4c = p_t4b.addOrReplaceChild("t4c", CubeListBuilder.create()
                .texOffs(220, 26).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 9.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.7F, 0.0F, 0.0F));
        PartDefinition p_t5 = root.addOrReplaceChild("t5", CubeListBuilder.create()
                .texOffs(200, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 11.0F, 5.0F)
                .texOffs(106, 42).addBox(-1.0F, 2.0F, -3.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(112, 42).addBox(-1.0F, 6.0F, -3.0F, 2.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(4.6F, 11.0F, 1.9F, -1.15F, 4.3197F, 0.0F));
        PartDefinition p_t5b = p_t5.addOrReplaceChild("t5b", CubeListBuilder.create()
                .texOffs(140, 26).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F)
                .texOffs(162, 42).addBox(-0.5F, 3.0F, -2.5F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 0.55F, 0.0F, 0.0F));
        PartDefinition p_t5c = p_t5b.addOrReplaceChild("t5c", CubeListBuilder.create()
                .texOffs(228, 26).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 9.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.7F, 0.0F, 0.0F));
        PartDefinition p_t6 = root.addOrReplaceChild("t6", CubeListBuilder.create()
                .texOffs(220, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 11.0F, 5.0F)
                .texOffs(118, 42).addBox(-1.0F, 2.0F, -3.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(124, 42).addBox(-1.0F, 6.0F, -3.0F, 2.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(4.6F, 9.0F, -1.9F, -2.0F, 5.1051F, 0.0F));
        PartDefinition p_t6b = p_t6.addOrReplaceChild("t6b", CubeListBuilder.create()
                .texOffs(156, 26).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F)
                .texOffs(166, 42).addBox(-0.5F, 3.0F, -2.5F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, -1.0F, 0.0F, 0.0F));
        PartDefinition p_t6c = p_t6b.addOrReplaceChild("t6c", CubeListBuilder.create()
                .texOffs(236, 26).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 9.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -1.1F, 0.0F, 0.0F));
        PartDefinition p_t7 = root.addOrReplaceChild("t7", CubeListBuilder.create()
                .texOffs(0, 26).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 11.0F, 5.0F)
                .texOffs(130, 42).addBox(-1.0F, 2.0F, -3.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(136, 42).addBox(-1.0F, 6.0F, -3.0F, 2.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(1.9F, 11.0F, -4.6F, -1.15F, 5.8905F, 0.0F));
        PartDefinition p_t7b = p_t7.addOrReplaceChild("t7b", CubeListBuilder.create()
                .texOffs(172, 26).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F)
                .texOffs(170, 42).addBox(-0.5F, 3.0F, -2.5F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 0.55F, 0.0F, 0.0F));
        PartDefinition p_t7c = p_t7b.addOrReplaceChild("t7c", CubeListBuilder.create()
                .texOffs(244, 26).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 9.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.7F, 0.0F, 0.0F));
    }

    private static void serpent(PartDefinition root) {
        PartDefinition p_coil = root.addOrReplaceChild("coil", CubeListBuilder.create()
                .texOffs(44, 19).addBox(-10.0F, -3.0F, -8.0F, 20.0F, 7.0F, 6.0F)
                .texOffs(96, 19).addBox(-10.0F, -3.0F, 2.0F, 20.0F, 7.0F, 6.0F)
                .texOffs(0, 34).addBox(-10.0F, -3.0F, -2.0F, 6.0F, 7.0F, 4.0F)
                .texOffs(20, 34).addBox(4.0F, -3.0F, -2.0F, 6.0F, 7.0F, 4.0F)
                .texOffs(0, 19).addBox(-6.0F, -8.0F, -4.0F, 12.0F, 5.0F, 10.0F)
                .texOffs(186, 19).addBox(9.0F, 0.0F, 6.0F, 4.0F, 4.0F, 9.0F),
                PartPose.offsetAndRotation(0.0F, 20.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_s0 = root.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(42, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 10.0F, 8.0F)
                .texOffs(140, 34).addBox(-3.0F, -7.0F, -5.0F, 6.0F, 8.0F, 1.0F)
                .texOffs(218, 34).addBox(-1.0F, -7.0F, 4.0F, 2.0F, 5.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 13.0F, 3.0F, 0.5F, 0.0F, 0.0F));
        PartDefinition p_s1 = p_s0.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(74, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 10.0F, 8.0F)
                .texOffs(154, 34).addBox(-3.0F, -7.0F, -5.0F, 6.0F, 8.0F, 1.0F)
                .texOffs(226, 34).addBox(-1.0F, -7.0F, 4.0F, 2.0F, 5.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, -0.3F, 0.0F, 0.0F));
        PartDefinition p_s2 = p_s1.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(106, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 10.0F, 8.0F)
                .texOffs(168, 34).addBox(-3.0F, -7.0F, -5.0F, 6.0F, 8.0F, 1.0F)
                .texOffs(234, 34).addBox(-1.0F, -7.0F, 4.0F, 2.0F, 5.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, -0.45F, 0.0F, 0.0F));
        PartDefinition p_s3 = p_s2.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(138, 0).addBox(-3.5F, -8.0F, -3.5F, 7.0F, 10.0F, 7.0F)
                .texOffs(182, 34).addBox(-2.5F, -7.0F, -4.5F, 5.0F, 8.0F, 1.0F)
                .texOffs(242, 34).addBox(-1.0F, -7.0F, 3.5F, 2.0F, 5.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, -0.1F, 0.0F, 0.0F));
        PartDefinition p_s4 = p_s3.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(166, 0).addBox(-3.5F, -8.0F, -3.5F, 7.0F, 10.0F, 7.0F)
                .texOffs(194, 34).addBox(-2.5F, -7.0F, -4.5F, 5.0F, 8.0F, 1.0F)
                .texOffs(0, 45).addBox(-1.0F, -7.0F, 3.5F, 2.0F, 5.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, 0.35F, 0.0F, 0.0F));
        PartDefinition p_s5 = p_s4.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(194, 0).addBox(-3.5F, -8.0F, -3.5F, 7.0F, 10.0F, 7.0F)
                .texOffs(206, 34).addBox(-2.5F, -7.0F, -4.5F, 5.0F, 8.0F, 1.0F)
                .texOffs(8, 45).addBox(-1.0F, -7.0F, 3.5F, 2.0F, 5.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, 0.75F, 0.0F, 0.0F));
        PartDefinition p_head = p_s5.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5.0F, -7.0F, -7.0F, 10.0F, 8.0F, 11.0F)
                .texOffs(212, 19).addBox(-4.0F, -4.0F, -14.0F, 8.0F, 4.0F, 7.0F)
                .texOffs(16, 45).addBox(-5.5F, -6.0F, -5.0F, 1.0F, 2.0F, 3.0F)
                .texOffs(24, 45).addBox(4.5F, -6.0F, -5.0F, 1.0F, 2.0F, 3.0F)
                .texOffs(48, 45).addBox(-4.0F, -5.0F, -7.5F, 2.0F, 1.0F, 1.0F)
                .texOffs(54, 45).addBox(2.0F, -5.0F, -7.5F, 2.0F, 1.0F, 1.0F)
                .texOffs(32, 45).addBox(-3.0F, 0.0F, -13.0F, 1.0F, 3.0F, 1.0F)
                .texOffs(36, 45).addBox(2.0F, 0.0F, -13.0F, 1.0F, 3.0F, 1.0F)
                .texOffs(80, 34).addBox(-4.0F, 0.0F, -10.0F, 8.0F, 1.0F, 8.0F)
                .texOffs(40, 34).addBox(-1.0F, -10.0F, -5.0F, 2.0F, 3.0F, 8.0F),
                PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, -0.75F, 0.0F, 0.0F));
        PartDefinition p_jaw = p_head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(148, 19).addBox(-4.0F, 0.0F, -11.0F, 8.0F, 2.0F, 11.0F)
                .texOffs(112, 34).addBox(-3.0F, -1.0F, -10.0F, 6.0F, 1.0F, 8.0F)
                .texOffs(40, 45).addBox(-3.0F, -2.0F, -10.0F, 1.0F, 2.0F, 1.0F)
                .texOffs(44, 45).addBox(2.0F, -2.0F, -10.0F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 2.0F, -2.0F, 0.5F, 0.0F, 0.0F));
        PartDefinition p_frill_r = p_head.addOrReplaceChild("frill_r", CubeListBuilder.create()
                .texOffs(70, 34).addBox(-4.0F, -5.0F, 0.0F, 4.0F, 9.0F, 1.0F),
                PartPose.offsetAndRotation(-5.0F, -3.0F, 2.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition p_frill_l = p_head.addOrReplaceChild("frill_l", CubeListBuilder.create()
                .texOffs(60, 34).addBox(0.0F, -5.0F, 0.0F, 4.0F, 9.0F, 1.0F),
                PartPose.offsetAndRotation(5.0F, -3.0F, 2.0F, 0.0F, -0.5F, 0.0F));
    }

    private static void spider(PartDefinition root) {
        PartDefinition p_thorax = root.addOrReplaceChild("thorax", CubeListBuilder.create()
                .texOffs(126, 0).addBox(-6.0F, -4.0F, -6.0F, 12.0F, 8.0F, 11.0F)
                .texOffs(0, 28).addBox(-4.0F, -6.0F, -4.0F, 8.0F, 2.0F, 8.0F),
                PartPose.offsetAndRotation(0.0F, 13.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_abdomen = p_thorax.addOrReplaceChild("abdomen", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-8.0F, -8.0F, 0.0F, 16.0F, 13.0F, 15.0F)
                .texOffs(204, 0).addBox(-5.0F, -10.0F, 3.0F, 10.0F, 2.0F, 9.0F)
                .texOffs(32, 28).addBox(-1.0F, -10.5F, 4.0F, 2.0F, 1.0F, 8.0F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 5.0F, 0.18F, 0.0F, 0.0F));
        PartDefinition p_head = p_thorax.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(172, 0).addBox(-5.0F, -4.0F, -6.0F, 10.0F, 8.0F, 6.0F)
                .texOffs(176, 38).addBox(-4.0F, -2.0F, -7.0F, 3.0F, 3.0F, 1.0F)
                .texOffs(184, 38).addBox(1.0F, -2.0F, -7.0F, 3.0F, 3.0F, 1.0F)
                .texOffs(200, 38).addBox(-3.0F, -4.0F, -7.0F, 2.0F, 1.0F, 1.0F)
                .texOffs(206, 38).addBox(1.0F, -4.0F, -7.0F, 2.0F, 1.0F, 1.0F)
                .texOffs(212, 38).addBox(-5.0F, -3.0F, -7.0F, 1.0F, 1.0F, 1.0F)
                .texOffs(216, 38).addBox(4.0F, -3.0F, -7.0F, 1.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_fang_r = p_head.addOrReplaceChild("fang_r", CubeListBuilder.create()
                .texOffs(168, 38).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F)
                .texOffs(196, 38).addBox(-0.5F, 4.0F, -1.0F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(-2.5F, 3.0F, -5.0F, -0.2F, 0.0F, 0.1F));
        PartDefinition p_fang_l = p_head.addOrReplaceChild("fang_l", CubeListBuilder.create()
                .texOffs(160, 38).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F)
                .texOffs(192, 38).addBox(-0.5F, 4.0F, -1.0F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(2.5F, 3.0F, -5.0F, -0.2F, 0.0F, -0.1F));
        PartDefinition p_l0_r = p_thorax.addOrReplaceChild("l0_r", CubeListBuilder.create()
                .texOffs(84, 28).addBox(-12.0F, -1.5F, -1.5F, 13.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(-5.0F, 0.0F, -4.0F, 0.0F, -0.75F, 0.55F));
        PartDefinition p_l0b_r = p_l0_r.addOrReplaceChild("l0b_r", CubeListBuilder.create()
                .texOffs(70, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 19.0F, 2.0F)
                .texOffs(76, 38).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(-12.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3F));
        PartDefinition p_l0_l = p_thorax.addOrReplaceChild("l0_l", CubeListBuilder.create()
                .texOffs(52, 28).addBox(-1.0F, -1.5F, -1.5F, 13.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(5.0F, 0.0F, -4.0F, 0.0F, 0.75F, -0.55F));
        PartDefinition p_l0b_l = p_l0_l.addOrReplaceChild("l0b_l", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 19.0F, 2.0F)
                .texOffs(64, 38).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(12.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3F));
        PartDefinition p_l1_r = p_thorax.addOrReplaceChild("l1_r", CubeListBuilder.create()
                .texOffs(148, 28).addBox(-12.0F, -1.5F, -1.5F, 13.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(-5.0F, 0.0F, -1.0F, 0.0F, -0.25F, 0.55F));
        PartDefinition p_l1b_r = p_l1_r.addOrReplaceChild("l1b_r", CubeListBuilder.create()
                .texOffs(86, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 19.0F, 2.0F)
                .texOffs(100, 38).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(-12.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3F));
        PartDefinition p_l1_l = p_thorax.addOrReplaceChild("l1_l", CubeListBuilder.create()
                .texOffs(116, 28).addBox(-1.0F, -1.5F, -1.5F, 13.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(5.0F, 0.0F, -1.0F, 0.0F, 0.25F, -0.55F));
        PartDefinition p_l1b_l = p_l1_l.addOrReplaceChild("l1b_l", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 19.0F, 2.0F)
                .texOffs(88, 38).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(12.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3F));
        PartDefinition p_l2_r = p_thorax.addOrReplaceChild("l2_r", CubeListBuilder.create()
                .texOffs(212, 28).addBox(-12.0F, -1.5F, -1.5F, 13.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(-5.0F, 0.0F, 2.0F, 0.0F, 0.25F, 0.55F));
        PartDefinition p_l2b_r = p_l2_r.addOrReplaceChild("l2b_r", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 19.0F, 2.0F)
                .texOffs(124, 38).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(-12.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3F));
        PartDefinition p_l2_l = p_thorax.addOrReplaceChild("l2_l", CubeListBuilder.create()
                .texOffs(180, 28).addBox(-1.0F, -1.5F, -1.5F, 13.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(5.0F, 0.0F, 2.0F, 0.0F, -0.25F, -0.55F));
        PartDefinition p_l2b_l = p_l2_l.addOrReplaceChild("l2b_l", CubeListBuilder.create()
                .texOffs(94, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 19.0F, 2.0F)
                .texOffs(112, 38).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(12.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3F));
        PartDefinition p_l3_r = p_thorax.addOrReplaceChild("l3_r", CubeListBuilder.create()
                .texOffs(32, 38).addBox(-12.0F, -1.5F, -1.5F, 13.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(-5.0F, 0.0F, 4.0F, 0.0F, 0.75F, 0.55F));
        PartDefinition p_l3b_r = p_l3_r.addOrReplaceChild("l3b_r", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 19.0F, 2.0F)
                .texOffs(148, 38).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(-12.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3F));
        PartDefinition p_l3_l = p_thorax.addOrReplaceChild("l3_l", CubeListBuilder.create()
                .texOffs(0, 38).addBox(-1.0F, -1.5F, -1.5F, 13.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(5.0F, 0.0F, 4.0F, 0.0F, -0.75F, -0.55F));
        PartDefinition p_l3b_l = p_l3_l.addOrReplaceChild("l3b_l", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 19.0F, 2.0F)
                .texOffs(136, 38).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(12.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3F));
    }

    private static void wolf(PartDefinition root) {
        PartDefinition p_chest = root.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-8.0F, -7.0F, -6.0F, 16.0F, 13.0F, 12.0F)
                .texOffs(130, 25).addBox(-6.0F, -9.0F, -4.0F, 12.0F, 2.0F, 9.0F)
                .texOffs(56, 38).addBox(-8.5F, -3.0F, -6.5F, 1.0F, 6.0F, 4.0F)
                .texOffs(66, 38).addBox(7.5F, -3.0F, -6.5F, 1.0F, 6.0F, 4.0F)
                .texOffs(154, 38).addBox(-3.0F, 0.0F, -6.5F, 6.0F, 6.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 10.0F, -4.0F, -0.08F, 0.0F, 0.0F));
        PartDefinition p_rear = p_chest.addOrReplaceChild("rear", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-5.0F, -5.0F, 0.0F, 10.0F, 10.0F, 11.0F)
                .texOffs(206, 38).addBox(-1.0F, -8.0F, 3.0F, 2.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, -0.1F, 0.0F, 0.0F));
        PartDefinition p_crys_r = p_chest.addOrReplaceChild("crys_r", CubeListBuilder.create()
                .texOffs(44, 38).addBox(-1.5F, -7.0F, -1.5F, 3.0F, 7.0F, 3.0F),
                PartPose.offsetAndRotation(-3.0F, -8.0F, 0.0F, -0.6F, 0.0F, -0.35F));
        PartDefinition p_crys2_r = p_chest.addOrReplaceChild("crys2_r", CubeListBuilder.create()
                .texOffs(146, 38).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F),
                PartPose.offsetAndRotation(-5.0F, -7.0F, 4.0F, -0.9F, 0.0F, -0.55F));
        PartDefinition p_crys_l = p_chest.addOrReplaceChild("crys_l", CubeListBuilder.create()
                .texOffs(32, 38).addBox(-1.5F, -7.0F, -1.5F, 3.0F, 7.0F, 3.0F),
                PartPose.offsetAndRotation(3.0F, -8.0F, 0.0F, -0.6F, 0.0F, 0.35F));
        PartDefinition p_crys2_l = p_chest.addOrReplaceChild("crys2_l", CubeListBuilder.create()
                .texOffs(138, 38).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F),
                PartPose.offsetAndRotation(5.0F, -7.0F, 4.0F, -0.9F, 0.0F, 0.55F));
        PartDefinition p_head = p_chest.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-5.0F, -5.0F, -7.0F, 10.0F, 9.0F, 8.0F)
                .texOffs(220, 25).addBox(-3.0F, -1.0F, -13.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(216, 38).addBox(-1.0F, -2.0F, -14.0F, 2.0F, 2.0F, 2.0F)
                .texOffs(14, 48).addBox(-4.0F, -3.0F, -7.5F, 3.0F, 2.0F, 1.0F)
                .texOffs(22, 48).addBox(1.0F, -3.0F, -7.5F, 3.0F, 2.0F, 1.0F)
                .texOffs(30, 48).addBox(-3.0F, 3.0F, -13.0F, 1.0F, 2.0F, 1.0F)
                .texOffs(34, 48).addBox(2.0F, 3.0F, -13.0F, 1.0F, 2.0F, 1.0F)
                .texOffs(172, 25).addBox(-6.0F, -2.0F, -4.0F, 1.0F, 7.0F, 4.0F)
                .texOffs(182, 25).addBox(5.0F, -2.0F, -4.0F, 1.0F, 7.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, -4.0F, -6.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_jaw = p_head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(192, 25).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 2.0F, 8.0F)
                .texOffs(188, 38).addBox(-2.0F, -1.0F, -6.0F, 4.0F, 1.0F, 5.0F),
                PartPose.offsetAndRotation(0.0F, 4.0F, -5.0F, 0.35F, 0.0F, 0.0F));
        PartDefinition p_ear_r = p_head.addOrReplaceChild("ear_r", CubeListBuilder.create()
                .texOffs(178, 38).addBox(-1.0F, -5.0F, -1.0F, 3.0F, 5.0F, 2.0F)
                .texOffs(10, 48).addBox(0.0F, -4.0F, -1.5F, 1.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(-4.0F, -5.0F, -2.0F, 0.0F, 0.0F, -0.3F));
        PartDefinition p_leg_r = p_chest.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(164, 0).addBox(-5.0F, -3.0F, -4.0F, 7.0F, 9.0F, 8.0F)
                .texOffs(110, 25).addBox(-4.0F, 5.0F, -2.0F, 5.0F, 7.0F, 5.0F)
                .texOffs(32, 25).addBox(-5.0F, 11.0F, -6.0F, 7.0F, 4.0F, 9.0F)
                .texOffs(242, 38).addBox(-5.0F, 13.0F, -8.0F, 1.0F, 2.0F, 2.0F)
                .texOffs(248, 38).addBox(-2.0F, 13.0F, -8.0F, 1.0F, 2.0F, 2.0F)
                .texOffs(0, 48).addBox(1.0F, 13.0F, -8.0F, 1.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-8.0F, -1.0F, -1.0F, 0.08F, 0.0F, 0.05F));
        PartDefinition p_hind_r = p_rear.addOrReplaceChild("hind_r", CubeListBuilder.create()
                .texOffs(218, 0).addBox(-3.0F, -3.0F, -3.0F, 5.0F, 8.0F, 7.0F)
                .texOffs(16, 38).addBox(-2.0F, 4.0F, 1.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(98, 38).addBox(-3.0F, 10.0F, -2.0F, 5.0F, 3.0F, 6.0F),
                PartPose.offsetAndRotation(-5.0F, 0.0F, 8.0F, 0.18F, 0.0F, 0.0F));
        PartDefinition p_ear_l = p_head.addOrReplaceChild("ear_l", CubeListBuilder.create()
                .texOffs(168, 38).addBox(-2.0F, -5.0F, -1.0F, 3.0F, 5.0F, 2.0F)
                .texOffs(6, 48).addBox(-1.0F, -4.0F, -1.5F, 1.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(4.0F, -5.0F, -2.0F, 0.0F, 0.0F, 0.3F));
        PartDefinition p_leg_l = p_chest.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(134, 0).addBox(-2.0F, -3.0F, -4.0F, 7.0F, 9.0F, 8.0F)
                .texOffs(90, 25).addBox(-1.0F, 5.0F, -2.0F, 5.0F, 7.0F, 5.0F)
                .texOffs(0, 25).addBox(-2.0F, 11.0F, -6.0F, 7.0F, 4.0F, 9.0F)
                .texOffs(224, 38).addBox(4.0F, 13.0F, -8.0F, 1.0F, 2.0F, 2.0F)
                .texOffs(230, 38).addBox(1.0F, 13.0F, -8.0F, 1.0F, 2.0F, 2.0F)
                .texOffs(236, 38).addBox(-2.0F, 13.0F, -8.0F, 1.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(8.0F, -1.0F, -1.0F, 0.08F, 0.0F, -0.05F));
        PartDefinition p_hind_l = p_rear.addOrReplaceChild("hind_l", CubeListBuilder.create()
                .texOffs(194, 0).addBox(-2.0F, -3.0F, -3.0F, 5.0F, 8.0F, 7.0F)
                .texOffs(0, 38).addBox(-2.0F, 4.0F, 1.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(76, 38).addBox(-2.0F, 10.0F, -2.0F, 5.0F, 3.0F, 6.0F),
                PartPose.offsetAndRotation(5.0F, 0.0F, 8.0F, 0.18F, 0.0F, 0.0F));
        PartDefinition p_tail = p_rear.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(64, 25).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 9.0F)
                .texOffs(120, 38).addBox(-1.5F, -1.5F, 8.0F, 3.0F, 3.0F, 6.0F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 11.0F, 0.45F, 0.0F, 0.0F));
    }

    private static void scarecrow(PartDefinition root) {
        PartDefinition p_torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.0F, -13.0F, -4.0F, 14.0F, 11.0F, 9.0F)
                .texOffs(0, 35).addBox(-5.0F, -2.0F, -3.0F, 10.0F, 5.0F, 7.0F)
                .texOffs(0, 20).addBox(-8.0F, -14.0F, -5.0F, 16.0F, 5.0F, 10.0F)
                .texOffs(190, 35).addBox(-6.0F, -9.0F, -5.0F, 3.0F, 10.0F, 1.0F)
                .texOffs(198, 35).addBox(3.0F, -9.0F, -5.0F, 3.0F, 10.0F, 1.0F)
                .texOffs(96, 47).addBox(-1.0F, -8.0F, -5.0F, 2.0F, 8.0F, 1.0F)
                .texOffs(196, 20).addBox(-7.5F, -2.0F, -4.5F, 15.0F, 2.0F, 10.0F),
                PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_head = p_torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(170, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(150, 47).addBox(-3.0F, -5.0F, -5.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(156, 47).addBox(1.0F, -5.0F, -5.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(162, 47).addBox(-3.0F, -2.0F, -4.5F, 6.0F, 1.0F, 1.0F)
                .texOffs(46, 0).addBox(-8.0F, -9.0F, -8.0F, 16.0F, 1.0F, 16.0F)
                .texOffs(52, 20).addBox(-5.0F, -14.0F, -5.0F, 10.0F, 5.0F, 10.0F)
                .texOffs(152, 20).addBox(-5.5F, -11.0F, -5.5F, 11.0F, 2.0F, 11.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, -1.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_arm_r = p_torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(122, 20).addBox(-4.0F, -4.0F, -4.0F, 7.0F, 6.0F, 8.0F)
                .texOffs(0, 47).addBox(-5.0F, -5.0F, -4.0F, 8.0F, 2.0F, 8.0F)
                .texOffs(174, 35).addBox(-3.0F, 2.0F, -2.0F, 4.0F, 7.0F, 4.0F)
                .texOffs(140, 0).addBox(-5.0F, 8.0F, -4.0F, 7.0F, 9.0F, 8.0F)
                .texOffs(68, 35).addBox(-5.5F, 9.0F, -4.5F, 8.0F, 2.0F, 9.0F),
                PartPose.offsetAndRotation(-10.0F, -12.0F, 0.0F, -0.1F, 0.0F, 0.16F));
        PartDefinition p_leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(222, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 11.0F, 5.0F)
                .texOffs(130, 35).addBox(-3.5F, 7.0F, -3.5F, 7.0F, 4.0F, 7.0F)
                .texOffs(64, 47).addBox(-4.0F, 10.0F, -5.0F, 7.0F, 1.0F, 9.0F)
                .texOffs(126, 47).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 2.0F, 6.0F),
                PartPose.offsetAndRotation(-4.0F, 13.0F, 0.0F, 0.0F, 0.0F, 0.06F));
        PartDefinition p_arm_l = p_torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(92, 20).addBox(-3.0F, -4.0F, -4.0F, 7.0F, 6.0F, 8.0F)
                .texOffs(206, 35).addBox(-3.0F, -5.0F, -4.0F, 8.0F, 2.0F, 8.0F)
                .texOffs(158, 35).addBox(-1.0F, 2.0F, -2.0F, 4.0F, 7.0F, 4.0F)
                .texOffs(110, 0).addBox(-2.0F, 8.0F, -4.0F, 7.0F, 9.0F, 8.0F)
                .texOffs(34, 35).addBox(-2.5F, 9.0F, -4.5F, 8.0F, 2.0F, 9.0F),
                PartPose.offsetAndRotation(10.0F, -12.0F, 0.0F, -0.1F, 0.0F, -0.16F));
        PartDefinition p_leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(202, 0).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 11.0F, 5.0F)
                .texOffs(102, 35).addBox(-3.5F, 7.0F, -3.5F, 7.0F, 4.0F, 7.0F)
                .texOffs(32, 47).addBox(-3.0F, 10.0F, -5.0F, 7.0F, 1.0F, 9.0F)
                .texOffs(102, 47).addBox(-3.0F, 6.0F, -3.0F, 6.0F, 2.0F, 6.0F),
                PartPose.offsetAndRotation(4.0F, 13.0F, 0.0F, 0.0F, 0.0F, -0.06F));
    }
}
