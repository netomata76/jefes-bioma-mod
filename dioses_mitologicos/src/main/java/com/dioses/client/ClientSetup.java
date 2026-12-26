package com.dioses.client;

import com.dioses.Dioses;
import com.dioses.God;
import com.dioses.GodBoss;
import com.dioses.Gods;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Dioses.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    private static ModelLayerLocation layer(String id) {
        return new ModelLayerLocation(new ResourceLocation(Dioses.MODID, id), "main");
    }

    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        for (God god : Gods.ALL) event.registerLayerDefinition(layer(god.id()), () -> GodModel.create(god.id()));
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        for (God god : Gods.ALL) {
            event.registerEntityRenderer(Dioses.BOSSES.get(god.id()).get(), context -> new Renderer(context, god));
        }
    }

    private static class Renderer extends MobRenderer<GodBoss, GodModel> {
        private final ResourceLocation texture;
        private final float size;

        Renderer(EntityRendererProvider.Context context, God god) {
            super(context, new GodModel(context.bakeLayer(layer(god.id())), god.id()), 0.5f * god.scale());
            this.texture = new ResourceLocation(Dioses.MODID, "textures/entity/" + god.id() + ".png");
            this.size = god.scale() * 0.85f;
            RenderType glow = RenderType.eyes(
                    new ResourceLocation(Dioses.MODID, "textures/entity/" + god.id() + "_glow.png"));
            addLayer(new EyesLayer<GodBoss, GodModel>(this) {
                @Override
                public RenderType renderType() {
                    return glow;
                }
            });
            addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
        }

        @Override
        protected void scale(GodBoss boss, PoseStack pose, float partialTick) {
            pose.scale(size, size, size);
        }

        @Override
        public ResourceLocation getTextureLocation(GodBoss boss) {
            return texture;
        }
    }
}
