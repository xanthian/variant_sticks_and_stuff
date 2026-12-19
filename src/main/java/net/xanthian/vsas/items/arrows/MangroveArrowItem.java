package net.xanthian.vsas.items.arrows;

import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.xanthian.vsas.entity.arrows.MangroveArrowEntity;

public class MangroveArrowItem extends ArrowItem {
    public MangroveArrowItem() {
        super(new Item.Properties());
    }

    @Override
    public AbstractArrow createArrow(Level world, ItemStack stack, LivingEntity shooter) {
        return new MangroveArrowEntity(world, shooter);
    }
}