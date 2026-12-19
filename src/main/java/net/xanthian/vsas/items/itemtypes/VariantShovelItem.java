package net.xanthian.vsas.items.itemtypes;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.Tier;

public class VariantShovelItem extends ShovelItem {
    public VariantShovelItem(Tier toolMaterial) {
        super(toolMaterial, 1.5F, -3F, new Item.Properties());
    }
}