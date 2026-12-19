package net.xanthian.vsas.entity.arrows;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.xanthian.vsas.entity.EntityInit;
import net.xanthian.vsas.items.Arrows;

public class CrimsonArrowEntity
        extends AbstractArrow {

    public CrimsonArrowEntity(EntityType<? extends CrimsonArrowEntity> entityType, Level world) {
        super(entityType, world);
    }

    public CrimsonArrowEntity(Level world, double x, double y, double z) {
        super(EntityInit.CRIMSON_ARROW, x, y, z, world);
    }

    public CrimsonArrowEntity(Level world, LivingEntity owner) {
        super(EntityInit.CRIMSON_ARROW, owner, world);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
    }

    @Override
    protected ItemStack getPickupItem() {
        return new ItemStack(Arrows.CRIMSON_ARROW_ITEM);
    }
}