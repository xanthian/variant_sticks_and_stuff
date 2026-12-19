package net.xanthian.vsas.items.itemtypes;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Tier;

public class VariantAxeItem extends AxeItem {
    public VariantAxeItem(Tier toolMaterial, float attackDamage, float attackSpeed) {
        super(toolMaterial, attackDamage, attackSpeed, new Item.Properties());
    }
}