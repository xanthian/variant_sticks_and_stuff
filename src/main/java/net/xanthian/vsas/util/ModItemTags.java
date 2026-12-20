package net.xanthian.vsas.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.xanthian.vsas.Initialise;


public class ModItemTags {

    public static final TagKey<Item> STICKS = register("sticks");

    private static TagKey<Item> register(String name) {
        return TagKey.create(Registries.ITEM, ResourceLocation.tryBuild(Initialise.MOD_ID, name));
    }
}