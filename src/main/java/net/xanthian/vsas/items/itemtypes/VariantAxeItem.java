package net.xanthian.vsas.items.itemtypes;

import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Tier;
import net.xanthian.vsas.materials.VariantMaterials;

public class VariantAxeItem extends AxeItem {
    public VariantAxeItem(Tier toolMaterial, float attackDamage, float attackSpeed) {
        super(toolMaterial, attackDamage, attackSpeed, VariantMaterials.toolProperties(toolMaterial));
    }
}