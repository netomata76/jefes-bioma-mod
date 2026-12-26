package com.jefesbioma;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(JefesBioma.MODID)
public class JefesBioma {
    public static final String MODID = "jefesbioma";

    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MODID);
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final Map<String, RegistryObject<EntityType<BiomeBoss>>> BOSSES = new LinkedHashMap<>();
    public static final Map<String, RegistryObject<Item>> EGGS = new LinkedHashMap<>();

    public static final RegistryObject<Item> TOTEM = ITEMS.register("totem_invocacion",
            () -> new SummonTotemItem(new Item.Properties().stacksTo(16).rarity(Rarity.RARE)));

    static {
        for (BossDef def : BossDefs.ALL) {
            RegistryObject<EntityType<BiomeBoss>> type = ENTITIES.register(def.id(), () -> {
                EntityType.Builder<BiomeBoss> builder = EntityType.Builder
                        .<BiomeBoss>of((t, level) -> new BiomeBoss(t, level, def), MobCategory.MONSTER)
                        .sized(0.6f * def.scale(), 1.95f * def.scale())
                        .clientTrackingRange(10);
                if (def.fireproof()) builder.fireImmune();
                return builder.build(def.id());
            });
            BOSSES.put(def.id(), type);
            EGGS.put(def.id(), ITEMS.register(def.id() + "_spawn_egg",
                    () -> new ForgeSpawnEggItem(type, def.color(), def.color2(), new Item.Properties())));
        }
    }

    public static final RegistryObject<CreativeModeTab> TAB = TABS.register("jefes", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.jefesbioma"))
            .icon(() -> new ItemStack(TOTEM.get()))
            .displayItems((params, output) -> {
                output.accept(TOTEM.get());
                EGGS.values().forEach(egg -> output.accept(egg.get()));
            })
            .build());

    public JefesBioma() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ENTITIES.register(bus);
        ITEMS.register(bus);
        TABS.register(bus);
        bus.addListener(this::attributes);
    }

    private void attributes(EntityAttributeCreationEvent event) {
        for (BossDef def : BossDefs.ALL) {
            event.put(BOSSES.get(def.id()).get(), BiomeBoss.attributes(def).build());
        }
    }
}
