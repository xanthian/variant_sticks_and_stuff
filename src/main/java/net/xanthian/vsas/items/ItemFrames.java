package net.xanthian.vsas.items;

import com.google.common.collect.Maps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.xanthian.vsas.items.itemtypes.VariantItemFrameItem;
import net.xanthian.vsas.util.Ids;
import net.xanthian.vsas.util.Registration;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/** The vanilla frames are birch. */
public class ItemFrames {
    public static final List<String> WOODS = List.of("acacia", "bamboo", "cherry", "crimson", "dark_oak", "jungle", "mangrove", "oak", "spruce", "warped");

    public static Map<ResourceLocation, Item> MOD_ITEM_FRAMES = Maps.newHashMap();
    public static Map<ResourceLocation, Item> MOD_GLOW_ITEM_FRAMES = Maps.newHashMap();

    private static ResourceLocation id(String wood, boolean glowing) {
        return Ids.mod("itemframes/" + wood + (glowing ? "_glow_item_frame" : "_item_frame"));
    }

    public static Item byWood(String wood, boolean glowing) {
        return Objects.requireNonNull((glowing ? MOD_GLOW_ITEM_FRAMES : MOD_ITEM_FRAMES).get(id(wood, glowing)), wood);
    }

    private static void registerItem(String wood, boolean glowing) {
        Item item = Registration.item(id(wood, glowing), new VariantItemFrameItem(wood, glowing));
        (glowing ? MOD_GLOW_ITEM_FRAMES : MOD_ITEM_FRAMES).put(id(wood, glowing), item);
    }

    public static void registerItemFrameItems() {
        for (String wood : WOODS) {
            registerItem(wood, false);
            registerItem(wood, true);
        }
    }
}
