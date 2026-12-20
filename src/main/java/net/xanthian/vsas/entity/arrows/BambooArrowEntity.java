package net.xanthian.vsas.entity.arrows;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.xanthian.vsas.entity.EntityInit;
import net.xanthian.vsas.items.Arrows;

public class BambooArrowEntity
        extends VariantArrowEntity {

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
    protected Item getArrowItem() {
        return Arrows.BAMBOO_ARROW_ITEM;
    }
}