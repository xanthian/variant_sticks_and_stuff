package net.xanthian.vsas.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;


public class ModItemTags {

    public static final TagKey<Item> STICKS = register("sticks");
    /** This mod's own sticks, which have variant tools. Sticks made for other mods' woods are in {@link #STICKS} only. */
    public static final TagKey<Item> STICKS_WITH_TOOLS = register("sticks_with_tools");

    private static TagKey<Item> register(String name) {
        return TagKey.create(Registries.ITEM, Ids.mod(name));
    }
}