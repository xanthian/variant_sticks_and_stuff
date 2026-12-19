package net.xanthian.vsas.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Forge only unfreezes one registry at a time, so blocks and items cannot be created together as they are on Fabric.
 * Blocks register straight away during the block event and queue their items, which are created in the item event.
 */
public final class Registration {

    private static final Map<ResourceLocation, Supplier<Item>> BLOCK_ITEMS = new LinkedHashMap<>();

    public static <T extends Block> T block(ResourceLocation id, T block) {
        ForgeRegistries.BLOCKS.register(id, block);
        return block;
    }

    public static void blockItem(ResourceLocation id, Supplier<Item> factory) {
        if (BLOCK_ITEMS.putIfAbsent(id, factory) != null) throw new IllegalArgumentException("Duplicate item: " + id);
    }

    public static <T extends Item> T item(ResourceLocation id, T item) {
        ForgeRegistries.ITEMS.register(id, item);
        return item;
    }

    public static void registerBlockItems() {
        BLOCK_ITEMS.forEach((id, factory) -> item(id, factory.get()));
    }

    private Registration() {
    }
}
