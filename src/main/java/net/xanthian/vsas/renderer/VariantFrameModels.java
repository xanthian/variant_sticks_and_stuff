package net.xanthian.vsas.renderer;

import net.minecraft.resources.ResourceLocation;
import net.xanthian.vsas.items.ItemFrames;
import net.xanthian.vsas.util.Ids;

import java.util.function.Consumer;

/** The frame models, which belong to no block and so have to be loaded separately. */
public class VariantFrameModels {

    public static ResourceLocation get(String wood, boolean glowing, boolean map) {
        return Ids.mod("block/itemframes/" + wood + (glowing ? "_glow_item_frame" : "_item_frame") + (map ? "_map" : ""));
    }

    public static void forEach(Consumer<ResourceLocation> consumer) {
        for (String wood : ItemFrames.WOODS) {
            for (boolean glowing : new boolean[]{false, true}) {
                consumer.accept(get(wood, glowing, false));
                consumer.accept(get(wood, glowing, true));
            }
        }
    }
}
