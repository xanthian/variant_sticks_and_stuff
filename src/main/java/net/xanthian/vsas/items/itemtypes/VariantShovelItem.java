package net.xanthian.vsas.items.itemtypes;

import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.Tier;
import net.xanthian.vsas.materials.VariantMaterials;

public class VariantShovelItem extends ShovelItem {
    public VariantShovelItem(Tier toolMaterial) {
        super(toolMaterial, 1.5F, -3F, VariantMaterials.toolProperties(toolMaterial));
    }
}