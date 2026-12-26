package com.dioses;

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
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(Dioses.MODID)
public class Dioses {
    public static final String MODID = "dioses";

    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MODID);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, MODID);
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(ForgeRegistries.FEATURES, MODID);
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final Map<String, RegistryObject<EntityType<GodBoss>>> BOSSES = new LinkedHashMap<>();
    public static final Map<String, RegistryObject<Item>> WEAPONS = new LinkedHashMap<>();
    private static final Map<String, RegistryObject<Item>> RELICS = new LinkedHashMap<>();
    private static final Map<String, RegistryObject<Item>> EGGS = new LinkedHashMap<>();

    public static final RegistryObject<Block> ALTAR = BLOCKS.register("altar", AltarBlock::new);
    public static final RegistryObject<BlockEntityType<AltarBlockEntity>> ALTAR_ENTITY = BLOCK_ENTITIES.register("altar",
            () -> BlockEntityType.Builder.of(AltarBlockEntity::new, ALTAR.get()).build(null));

    static {
        FEATURES.register("templo_aleatorio", () -> new TempleFeature(null));
        for (God god : Gods.ALL) {
            RegistryObject<EntityType<GodBoss>> type = ENTITIES.register(god.id(), () -> EntityType.Builder
                    .<GodBoss>of((t, level) -> new GodBoss(t, level, god), MobCategory.MONSTER)
                    .sized(0.8f * god.scale(), 2.2f * god.scale())
                    .clientTrackingRange(10)
                    .fireImmune()
                    .build(god.id()));
            BOSSES.put(god.id(), type);
            WEAPONS.put(god.id(), ITEMS.register(god.id() + "_weapon", () -> new GodWeapon(god)));
            RELICS.put(god.id(), ITEMS.register(god.id() + "_relic",
                    () -> new RelicItem(god, new Item.Properties().stacksTo(16).rarity(Rarity.RARE))));
            EGGS.put(god.id(), ITEMS.register(god.id() + "_spawn_egg",
                    () -> new ForgeSpawnEggItem(type, god.color(), god.color2(), new Item.Properties())));
            FEATURES.register("templo_" + god.id(), () -> new TempleFeature(god));
        }
    }

    public static final RegistryObject<CreativeModeTab> TAB = TABS.register("dioses", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.dioses"))
            .icon(() -> new ItemStack(WEAPONS.get("zeus").get()))
            .displayItems((params, output) -> {
                RELICS.values().forEach(i -> output.accept(i.get()));
                WEAPONS.values().forEach(i -> output.accept(i.get()));
                EGGS.values().forEach(i -> output.accept(i.get()));
            })
            .build());

    public Dioses() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ENTITIES.register(bus);
        ITEMS.register(bus);
        BLOCKS.register(bus);
        BLOCK_ENTITIES.register(bus);
        FEATURES.register(bus);
        TABS.register(bus);
        bus.addListener(this::attributes);
    }

    private void attributes(EntityAttributeCreationEvent event) {
        for (God god : Gods.ALL) event.put(BOSSES.get(god.id()).get(), GodBoss.attributes(god).build());
    }
}
