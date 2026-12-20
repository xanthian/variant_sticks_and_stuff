package net.xanthian.vsas.items.arrows;

import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.xanthian.vsas.items.itemtypes.VariantArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.xanthian.vsas.entity.arrows.BirchArrowEntity;

public class BirchArrowItem extends VariantArrowItem {
    @Override
    public AbstractArrow createArrow(Level world, ItemStack stack, LivingEntity shooter) {
        return new BirchArrowEntity(world, shooter);
    }
}