package net.xanthian.vsas.items;

import com.google.common.collect.Maps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.xanthian.vsas.items.itemtypes.VariantArmorStandItem;
import net.xanthian.vsas.util.Ids;
import net.xanthian.vsas.util.Registration;

import java.util.Map;
import java.util.Objects;

public class ArmorStands {
    public static Map<ResourceLocation, Item> MOD_ARMOR_STANDS = Maps.newHashMap();

    public static final Item ACACIA_ARMOR_STAND = registerItem("acacia");
    public static final Item BAMBOO_ARMOR_STAND = registerItem("bamboo");
    public static final Item BIRCH_ARMOR_STAND = registerItem("birch");
    public static final Item CHERRY_ARMOR_STAND = registerItem("cherry");
    public static final Item CRIMSON_ARMOR_STAND = registerItem("crimson");
    public static final Item DARK_OAK_ARMOR_STAND = registerItem("dark_oak");
    public static final Item JUNGLE_ARMOR_STAND = registerItem("jungle");
    public static final Item MANGROVE_ARMOR_STAND = registerItem("mangrove");
    public static final Item SPRUCE_ARMOR_STAND = registerItem("spruce");
    public static final Item WARPED_ARMOR_STAND = registerItem("warped");

    private static ResourceLocation id(String wood) {
        return Ids.mod("armorstands/" + wood + "_armor_stand");
    }

    public static Item byWood(String wood) {
        return Objects.requireNonNull(MOD_ARMOR_STANDS.get(id(wood)), wood);
    }

    private static Item registerItem(String wood) {
        Item item = new VariantArmorStandItem(wood);
        MOD_ARMOR_STANDS.put(id(wood), item);
        return Registration.item(id(wood), item);
    }

    public static void registerArmorStandItems() {
    }
}
