package net.xanthian.vsas.items.itemtypes;

import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.xanthian.vsas.materials.VariantMaterials;

public class VariantPickaxeItem extends PickaxeItem {
    public VariantPickaxeItem(Tier toolMaterial) {
        super(toolMaterial, 1, -2.8F, VariantMaterials.toolProperties(toolMaterial));
    }
}