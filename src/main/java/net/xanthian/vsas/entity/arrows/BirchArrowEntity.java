package net.xanthian.vsas.entity.arrows;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.xanthian.vsas.entity.EntityInit;
import net.xanthian.vsas.items.Arrows;

public class BirchArrowEntity
        extends AbstractArrow {

    public BirchArrowEntity(EntityType<? extends BirchArrowEntity> entityType, Level world) {
        super(entityType, world);
    }

    public BirchArrowEntity(Level world, double x, double y, double z) {
        super(EntityInit.BIRCH_ARROW, x, y, z, world);
    }

    public BirchArrowEntity(Level world, LivingEntity owner) {
        super(EntityInit.BIRCH_ARROW, owner, world);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
    }

    @Override
    protected ItemStack getPickupItem() {
        return new ItemStack(Arrows.BIRCH_ARROW_ITEM);
    }
}