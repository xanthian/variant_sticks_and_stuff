package net.xanthian.vsas.items.itemtypes;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Tier;

public class VariantHoeItem extends HoeItem {
    public VariantHoeItem(Tier toolMaterial, int attackDamage, float attackSpeed) {
        super(toolMaterial, attackDamage, attackSpeed, new Item.Properties());
    }
}