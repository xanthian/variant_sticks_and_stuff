package net.xanthian.vsas.items.itemtypes;

import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.xanthian.vsas.materials.VariantMaterials;

public class VariantSwordItem extends SwordItem {
    public VariantSwordItem(Tier toolMaterial) {
        super(toolMaterial, 3, -2.4F, VariantMaterials.toolProperties(toolMaterial));
    }
}