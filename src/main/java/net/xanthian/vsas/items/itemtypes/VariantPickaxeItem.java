package net.xanthian.vsas.items.itemtypes;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;

public class VariantPickaxeItem extends PickaxeItem {
    public VariantPickaxeItem(Tier toolMaterial) {
        super(toolMaterial, 1, -2.8F, new Item.Properties());
    }
}