package net.xanthian.vsas.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;
import net.xanthian.vsas.Initialise;

import java.util.Objects;

/**
 * Creates ids that are never null; a malformed one fails straight away. The ResourceLocation constructors are deprecated
 * on Forge, and their replacements do not exist on NeoForge 1.20.1.
 */
public final class Ids {

    /** An id of this mod. */
    public static ResourceLocation mod(String path) {
        return of(Initialise.MOD_ID, path);
    }

    public static ResourceLocation of(String namespace, String path) {
        return Objects.requireNonNull(ResourceLocation.tryBuild(namespace, path), () -> "Invalid id: " + namespace + ":" + path);
    }

    /** Without a namespace this is a Minecraft id. */
    public static ResourceLocation parse(String id) {
        return Objects.requireNonNull(ResourceLocation.tryParse(id), () -> "Invalid id: " + id);
    }

    public static ResourceLocation of(Block block) {
        return Objects.requireNonNull(ForgeRegistries.BLOCKS.getKey(block), () -> "Not registered: " + block);
    }

    public static ResourceLocation of(Item item) {
        return Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(item), () -> "Not registered: " + item);
    }

    private Ids() {
    }
}
