package net.xanthian.vsas.entity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.ForgeRegistries;
import net.xanthian.vsas.Initialise;
import net.xanthian.vsas.entity.arrows.*;
import net.xanthian.vsas.items.ItemFrames;
import net.xanthian.vsas.util.Ids;

import java.util.LinkedHashMap;
import java.util.Map;

public class EntityInit {

    public static final EntityType<AcaciaArrowEntity> ACACIA_ARROW = register("acacia_arrow", createArrowEntityType("acacia_arrow", AcaciaArrowEntity::new));
    public static final EntityType<BambooArrowEntity> BAMBOO_ARROW = register("bamboo_arrow", createArrowEntityType("bamboo_arrow", BambooArrowEntity::new));
    public static final EntityType<BirchArrowEntity> BIRCH_ARROW = register("birch_arrow", createArrowEntityType("birch_arrow", BirchArrowEntity::new));
    public static final EntityType<CherryArrowEntity> CHERRY_ARROW = register("cherry_arrow", createArrowEntityType("cherry_arrow", CherryArrowEntity::new));
    public static final EntityType<CrimsonArrowEntity> CRIMSON_ARROW = register("crimson_arrow", createArrowEntityType("crimson_arrow", CrimsonArrowEntity::new));
    public static final EntityType<DarkOakArrowEntity> DARK_OAK_ARROW = register("dark_oak_arrow", createArrowEntityType("dark_oak_arrow", DarkOakArrowEntity::new));
    public static final EntityType<JungleArrowEntity> JUNGLE_ARROW = register("jungle_arrow", createArrowEntityType("jungle_arrow", JungleArrowEntity::new));
    public static final EntityType<OakArrowEntity> OAK_ARROW = register("oak_arrow", createArrowEntityType("oak_arrow", OakArrowEntity::new));
    public static final EntityType<MangroveArrowEntity> MANGROVE_ARROW = register("mangrove_arrow", createArrowEntityType("mangrove_arrow", MangroveArrowEntity::new));
    public static final EntityType<WarpedArrowEntity> WARPED_ARROW = register("warped_arrow", createArrowEntityType("warped_arrow", WarpedArrowEntity::new));

    /** By wood. */
    public static final Map<String, EntityType<VariantArmorStandEntity>> ARMOR_STANDS = new LinkedHashMap<>();

    public static final Map<String, EntityType<VariantItemFrameEntity>> ITEM_FRAMES = new LinkedHashMap<>();
    public static final Map<String, EntityType<VariantGlowItemFrameEntity>> GLOW_ITEM_FRAMES = new LinkedHashMap<>();

    private static <T extends Entity> EntityType<T> register(String item, EntityType<T> entityType) {
        ForgeRegistries.ENTITY_TYPES.register(Ids.mod(item), entityType);
        return entityType;
    }

    private static <T extends Entity> EntityType<T> createArrowEntityType(String item, EntityType.EntityFactory<T> factory) {
        // Same tracking as the vanilla arrow: range is in chunks, not blocks.
        return EntityType.Builder.of(factory, MobCategory.MISC).sized(0.5f, 0.5f)
                .clientTrackingRange(4).updateInterval(20).build(Initialise.MOD_ID + ":" + item);
    }

    private static void registerArmorStand(String wood) {
        String name = wood + "_armor_stand";
        // Same size and tracking as the vanilla armor stand.
        ARMOR_STANDS.put(wood, register(name, EntityType.Builder.<VariantArmorStandEntity>of((type, world) -> new VariantArmorStandEntity(type, world, wood), MobCategory.MISC)
                .sized(0.5f, 1.975f).clientTrackingRange(10).build(Initialise.MOD_ID + ":" + name)));
    }

    private static <T extends Entity> EntityType<T> createFrameEntityType(String item, EntityType.EntityFactory<T> factory) {
        // Same size and tracking as the vanilla item frame.
        return EntityType.Builder.of(factory, MobCategory.MISC).sized(0.5f, 0.5f)
                .clientTrackingRange(10).updateInterval(Integer.MAX_VALUE).build(Initialise.MOD_ID + ":" + item);
    }

    private static void registerItemFrames(String wood) {
        String name = wood + "_item_frame", glowing = wood + "_glow_item_frame";
        ITEM_FRAMES.put(wood, register(name, createFrameEntityType(name, (type, world) -> new VariantItemFrameEntity(type, world, wood))));
        GLOW_ITEM_FRAMES.put(wood, register(glowing, createFrameEntityType(glowing, (type, world) -> new VariantGlowItemFrameEntity(type, world, wood))));
    }

    public static void registerAttributes(EntityAttributeCreationEvent event) {
        ARMOR_STANDS.values().forEach(type -> event.put(type, LivingEntity.createLivingAttributes().build()));
    }

    public static void init() {
        registerArmorStand("acacia");
        registerArmorStand("bamboo");
        registerArmorStand("birch");
        registerArmorStand("cherry");
        registerArmorStand("crimson");
        registerArmorStand("dark_oak");
        registerArmorStand("jungle");
        registerArmorStand("mangrove");
        registerArmorStand("spruce");
        registerArmorStand("warped");

        ItemFrames.WOODS.forEach(EntityInit::registerItemFrames);
    }
}
