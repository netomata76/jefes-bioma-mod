package com.jefesbioma.client;

import com.jefesbioma.BiomeBoss;
import com.jefesbioma.BossDef;
import com.jefesbioma.BossDefs;
import com.jefesbioma.JefesBioma;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = JefesBioma.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    private static ModelLayerLocation layer(String shape) {
        return new ModelLayerLocation(new ResourceLocation(JefesBioma.MODID, shape.toLowerCase(java.util.Locale.ROOT)), "main");
    }

    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        for (String shape : BossShapes.NAMES) {
            event.registerLayerDefinition(layer(shape), () -> BossShapes.create(shape));
        }
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        for (BossDef def : BossDefs.ALL) {
            event.registerEntityRenderer(JefesBioma.BOSSES.get(def.id()).get(), context -> new Renderer(context, def));
        }
    }

    private static class Renderer extends HumanoidMobRenderer<BiomeBoss, HumanoidModel<BiomeBoss>> {
        private final ResourceLocation texture;
        private final float size;

        Renderer(EntityRendererProvider.Context context, BossDef def) {
            super(context, new HumanoidModel<>(context.bakeLayer(layer(BossShapes.THEMES.get(def.id())))), 0.5f * def.scale());
            this.texture = new ResourceLocation(JefesBioma.MODID, "textures/entity/" + def.id() + ".png");
            this.size = def.scale();
        }

        @Override
        protected void scale(BiomeBoss boss, PoseStack pose, float partialTick) {
            pose.scale(size, size, size);
        }

        @Override
        public ResourceLocation getTextureLocation(BiomeBoss boss) {
            return texture;
        }
    }
}
