package net.xanthian.vsas.entity.arrows;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.xanthian.vsas.entity.EntityInit;
import net.xanthian.vsas.items.Arrows;

public class OakArrowEntity
        extends AbstractArrow {

    public OakArrowEntity(EntityType<? extends OakArrowEntity> entityType, Level world) {
        super(entityType, world);
    }

    public OakArrowEntity(Level world, double x, double y, double z) {
        super(EntityInit.OAK_ARROW, x, y, z, world);
    }

    public OakArrowEntity(Level world, LivingEntity owner) {
        super(EntityInit.OAK_ARROW, owner, world);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
    }

    @Override
    protected ItemStack getPickupItem() {
        return new ItemStack(Arrows.OAK_ARROW_ITEM);
    }
}