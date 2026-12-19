package net.xanthian.vsas.items.itemtypes;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;

public class VariantSwordItem extends SwordItem {
    public VariantSwordItem(Tier toolMaterial) {
        super(toolMaterial, 3, -2.4F, new Item.Properties());
    }
}