package net.xanthian.vsas.items;

import com.google.common.collect.Maps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.xanthian.vsas.Initialise;
import net.xanthian.vsas.util.Registration;
import net.xanthian.vsas.items.itemtypes.VariantCrossbowItem;

import java.util.Map;

public class Crossbows {

    public static Map<ResourceLocation, Item> MOD_CROSSBOWS = Maps.newHashMap();

    public static final CrossbowItem ACACIA_CROSSBOW = registerItem("crossbows/acacia_crossbow", new VariantCrossbowItem());
    public static final CrossbowItem BAMBOO_CROSSBOW = registerItem("crossbows/bamboo_crossbow", new VariantCrossbowItem());
    public static final CrossbowItem BIRCH_CROSSBOW = registerItem("crossbows/birch_crossbow", new VariantCrossbowItem());
    public static final CrossbowItem CHERRY_CROSSBOW = registerItem("crossbows/cherry_crossbow", new VariantCrossbowItem());
    public static final CrossbowItem CRIMSON_CROSSBOW = registerItem("crossbows/crimson_crossbow", new VariantCrossbowItem());
    public static final CrossbowItem DARK_OAK_CROSSBOW = registerItem("crossbows/dark_oak_crossbow", new VariantCrossbowItem());
    public static final CrossbowItem JUNGLE_CROSSBOW = registerItem("crossbows/jungle_crossbow", new VariantCrossbowItem());
    public static final CrossbowItem OAK_CROSSBOW = registerItem("crossbows/oak_crossbow", new VariantCrossbowItem());
    public static final CrossbowItem MANGROVE_CROSSBOW = registerItem("crossbows/mangrove_crossbow", new VariantCrossbowItem());

    public static final CrossbowItem WARPED_CROSSBOW = registerItem("crossbows/warped_crossbow", new VariantCrossbowItem());

    private static CrossbowItem registerItem(String name, CrossbowItem item) {
        ResourceLocation identifier = ResourceLocation.tryBuild(Initialise.MOD_ID, name);
        MOD_CROSSBOWS.put(identifier, item);
        return Registration.item(ResourceLocation.tryBuild(Initialise.MOD_ID, name), item);
    }

    public static void registerCrossBowItems() {
    }
}