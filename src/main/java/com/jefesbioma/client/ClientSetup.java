package com.jefesbioma.client;

import com.jefesbioma.BiomeBoss;
import com.jefesbioma.BossDef;
import com.jefesbioma.BossDefs;
import com.jefesbioma.BossForms;
import com.jefesbioma.JefesBioma;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Locale;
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

@Mod.EventBusSubscriber(modid = JefesBioma.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    private static ModelLayerLocation layer(String form) {
        return new ModelLayerLocation(new ResourceLocation(JefesBioma.MODID, form.toLowerCase(Locale.ROOT)), "main");
    }

    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        for (String form : BossForms.FORMS.keySet()) {
            event.registerLayerDefinition(layer(form), () -> BossModel.create(form));
        }
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        for (BossDef def : BossDefs.ALL) {
            event.registerEntityRenderer(JefesBioma.BOSSES.get(def.id()).get(), context -> new Renderer(context, def));
        }
    }

    private static class Renderer extends MobRenderer<BiomeBoss, BossModel> {
        private final ResourceLocation texture;
        private final float size;

        Renderer(EntityRendererProvider.Context context, BossDef def) {
            super(context, new BossModel(context.bakeLayer(layer(BossForms.of(def.id()))), BossForms.of(def.id())),
                    0.5f * def.scale());
            this.texture = new ResourceLocation(JefesBioma.MODID, "textures/entity/" + def.id() + ".png");
            this.size = def.scale() * BossForms.SCALE;
            RenderType glow = RenderType.eyes(
                    new ResourceLocation(JefesBioma.MODID, "textures/entity/" + def.id() + "_glow.png"));
            addLayer(new EyesLayer<BiomeBoss, BossModel>(this) {
                @Override
                public RenderType renderType() {
                    return glow;
                }
            });
            addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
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
