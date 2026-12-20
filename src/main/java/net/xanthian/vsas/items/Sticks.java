package net.xanthian.vsas.items;

import com.google.common.collect.Maps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.xanthian.vsas.Initialise;
import net.xanthian.vsas.util.Registration;

import java.util.Map;

public class Sticks extends Item {

    public static Map<ResourceLocation, Item> MOD_STICKS = Maps.newHashMap();
    public static final Item ACACIA_STICK = registerItem("sticks/acacia_stick", new Sticks());
    public static final Item BAMBOO_STICK = registerItem("sticks/bamboo_stick", new Sticks());
    public static final Item BIRCH_STICK = registerItem("sticks/birch_stick", new Sticks());
    public static final Item CHERRY_STICK = registerItem("sticks/cherry_stick", new Sticks());
    public static final Item CRIMSON_STICK = registerItem("sticks/crimson_stick", new Sticks());
    public static final Item DARK_OAK_STICK = registerItem("sticks/dark_oak_stick", new Sticks());
    public static final Item JUNGLE_STICK = registerItem("sticks/jungle_stick", new Sticks());
    public static final Item MANGROVE_STICK = registerItem("sticks/mangrove_stick", new Sticks());
    public static final Item SPRUCE_STICK = registerItem("sticks/spruce_stick", new Sticks());
    public static final Item WARPED_STICK = registerItem("sticks/warped_stick", new Sticks());
    public Sticks() {
        super(new Item.Properties());
    }

    private static Item registerItem(String name, Item item) {
        ResourceLocation identifier = ResourceLocation.tryBuild(Initialise.MOD_ID, name);
        MOD_STICKS.put(identifier, item);
        return Registration.item(ResourceLocation.tryBuild(Initialise.MOD_ID, name), item);
    }

    public static void registerStickItems() {
    }
}