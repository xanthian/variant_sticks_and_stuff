package net.xanthian.vsas.entity.arrows;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.xanthian.vsas.entity.EntityInit;
import net.xanthian.vsas.items.Arrows;

public class JungleArrowEntity
        extends AbstractArrow {

    public JungleArrowEntity(EntityType<? extends JungleArrowEntity> entityType, Level world) {
        super(entityType, world);
    }

    public JungleArrowEntity(Level world, double x, double y, double z) {
        super(EntityInit.JUNGLE_ARROW, x, y, z, world);
    }

    public JungleArrowEntity(Level world, LivingEntity owner) {
        super(EntityInit.JUNGLE_ARROW, owner, world);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
    }

    @Override
    protected ItemStack getPickupItem() {
        return new ItemStack(Arrows.JUNGLE_ARROW_ITEM);
    }
}