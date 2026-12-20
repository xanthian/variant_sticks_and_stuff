package net.xanthian.vsas.entity;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.ForgeRegistries;
import net.xanthian.vsas.Initialise;
import net.xanthian.vsas.entity.arrows.*;

public class EntityInit {

    public static EntityType<AcaciaArrowEntity> ACACIA_ARROW;
    public static EntityType<BambooArrowEntity> BAMBOO_ARROW;
    public static EntityType<BirchArrowEntity> BIRCH_ARROW;
    public static EntityType<CherryArrowEntity> CHERRY_ARROW;
    public static EntityType<CrimsonArrowEntity> CRIMSON_ARROW;
    public static EntityType<DarkOakArrowEntity> DARK_OAK_ARROW;
    public static EntityType<JungleArrowEntity> JUNGLE_ARROW;
    public static EntityType<OakArrowEntity> OAK_ARROW;
    public static EntityType<MangroveArrowEntity> MANGROVE_ARROW;

    public static EntityType<WarpedArrowEntity> WARPED_ARROW;

    private static <T extends Entity> EntityType<T> register(String item, EntityType<T> entityType) {
        ForgeRegistries.ENTITY_TYPES.register(ResourceLocation.tryBuild(Initialise.MOD_ID, item), entityType);
        return entityType;
    }

    private static <T extends Entity> EntityType<T> createArrowEntityType(String item, EntityType.EntityFactory<T> factory) {
        // Same tracking as the vanilla arrow: range is in chunks, not blocks.
        return EntityType.Builder.of(factory, MobCategory.MISC).sized(0.5f, 0.5f)
                .clientTrackingRange(4).updateInterval(20).build(Initialise.MOD_ID + ":" + item);
    }

    public static void init() {
        ACACIA_ARROW = register("acacia_arrow", createArrowEntityType("acacia_arrow", AcaciaArrowEntity::new));
        BAMBOO_ARROW = register("bamboo_arrow", createArrowEntityType("bamboo_arrow", BambooArrowEntity::new));
        BIRCH_ARROW = register("birch_arrow", createArrowEntityType("birch_arrow", BirchArrowEntity::new));
        CHERRY_ARROW = register("cherry_arrow", createArrowEntityType("cherry_arrow", CherryArrowEntity::new));
        CRIMSON_ARROW = register("crimson_arrow", createArrowEntityType("crimson_arrow", CrimsonArrowEntity::new));
        DARK_OAK_ARROW = register("dark_oak_arrow", createArrowEntityType("dark_oak_arrow", DarkOakArrowEntity::new));
        JUNGLE_ARROW = register("jungle_arrow", createArrowEntityType("jungle_arrow", JungleArrowEntity::new));
        OAK_ARROW = register("oak_arrow", createArrowEntityType("oak_arrow", OakArrowEntity::new));
        MANGROVE_ARROW = register("mangrove_arrow", createArrowEntityType("mangrove_arrow", MangroveArrowEntity::new));

        WARPED_ARROW = register("warped_arrow", createArrowEntityType("warped_arrow", WarpedArrowEntity::new));

    }
}
