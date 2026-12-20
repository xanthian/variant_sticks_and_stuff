package net.xanthian.vsas.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;


public class ModItemTags {

    public static final TagKey<Item> STICKS = register("sticks");

    private static TagKey<Item> register(String name) {
        return TagKey.create(Registries.ITEM, Ids.mod(name));
    }
}