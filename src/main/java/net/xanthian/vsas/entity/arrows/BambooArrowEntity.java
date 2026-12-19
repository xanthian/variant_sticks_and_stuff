package net.xanthian.vsas.entity.arrows;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.xanthian.vsas.entity.EntityInit;
import net.xanthian.vsas.items.Arrows;

public class BambooArrowEntity
        extends AbstractArrow {

    public BambooArrowEntity(EntityType<? extends BambooArrowEntity> entityType, Level world) {
        super(entityType, world);
    }

    public BambooArrowEntity(Level world, double x, double y, double z) {
        super(EntityInit.BAMBOO_ARROW, x, y, z, world);
    }

    public BambooArrowEntity(Level world, LivingEntity owner) {
        super(EntityInit.BAMBOO_ARROW, owner, world);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
    }

    @Override
    protected ItemStack getPickupItem() {
        return new ItemStack(Arrows.BAMBOO_ARROW_ITEM);
    }
}