package net.xanthian.vsas.items.itemtypes;

import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Tier;
import net.xanthian.vsas.materials.VariantMaterials;

public class VariantHoeItem extends HoeItem {
    public VariantHoeItem(Tier toolMaterial, int attackDamage, float attackSpeed) {
        super(toolMaterial, attackDamage, attackSpeed, VariantMaterials.toolProperties(toolMaterial));
    }
}