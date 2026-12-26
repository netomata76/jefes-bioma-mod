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
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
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

    public static final Map<String, RegistryObject<Item>> WEAPONS = new LinkedHashMap<>();

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, MODID);
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(ForgeRegistries.FEATURES, MODID);

    public static final RegistryObject<Block> CORE = BLOCKS.register("dungeon_core", DungeonCoreBlock::new);
    public static final RegistryObject<BlockEntityType<DungeonCoreBlockEntity>> CORE_ENTITY =
            BLOCK_ENTITIES.register("dungeon_core",
                    () -> BlockEntityType.Builder.of(DungeonCoreBlockEntity::new, CORE.get()).build(null));
    public static final RegistryObject<Feature<NoneFeatureConfiguration>> DUNGEON =
            FEATURES.register("dungeon", DungeonFeature::new);
    public static final RegistryObject<Item> KEY = ITEMS.register("dungeon_key",
            () -> new DungeonKeyItem(new Item.Properties().stacksTo(16).rarity(Rarity.RARE)));

    public static final DeferredRegister<Enchantment> ENCHANTMENTS =
            DeferredRegister.create(ForgeRegistries.ENCHANTMENTS, MODID);
    public static final RegistryObject<Enchantment> FURY =
            ENCHANTMENTS.register("biome_fury", BiomeFuryEnchantment::new);

    static {
        for (BossDef def : BossDefs.ALL) {
            RegistryObject<EntityType<BiomeBoss>> type = ENTITIES.register(def.id(), () -> {
                EntityType.Builder<BiomeBoss> builder = EntityType.Builder
                        .<BiomeBoss>of((t, level) -> new BiomeBoss(t, level, def), MobCategory.MONSTER)
                        .sized(Math.min(3.5f, BossForms.FORMS.get(BossForms.of(def.id())).width() * def.scale()),
                                BossForms.FORMS.get(BossForms.of(def.id())).height() * def.scale())
                        .clientTrackingRange(10);
                if (def.fireproof()) builder.fireImmune();
                return builder.build(def.id());
            });
            BOSSES.put(def.id(), type);
            WEAPONS.put(def.id(), ITEMS.register(def.id() + "_weapon", () -> new BossWeapon(def)));
            EGGS.put(def.id(), ITEMS.register(def.id() + "_spawn_egg",
                    () -> new ForgeSpawnEggItem(type, def.color(), def.color2(), new Item.Properties())));
        }
    }

    public static final RegistryObject<CreativeModeTab> TAB = TABS.register("jefes", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.jefesbioma"))
            .icon(() -> new ItemStack(TOTEM.get()))
            .displayItems((params, output) -> {
                output.accept(TOTEM.get());
                output.accept(KEY.get());
                WEAPONS.values().forEach(weapon -> output.accept(((BossWeapon) weapon.get()).furyStack()));
                EGGS.values().forEach(egg -> output.accept(egg.get()));
            })
            .build());

    public JefesBioma() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ENTITIES.register(bus);
        ITEMS.register(bus);
        TABS.register(bus);
        BLOCKS.register(bus);
        BLOCK_ENTITIES.register(bus);
        FEATURES.register(bus);
        ENCHANTMENTS.register(bus);
        bus.addListener(this::attributes);
    }

    private void attributes(EntityAttributeCreationEvent event) {
        for (BossDef def : BossDefs.ALL) {
            event.put(BOSSES.get(def.id()).get(), BiomeBoss.attributes(def).build());
        }
    }
}
