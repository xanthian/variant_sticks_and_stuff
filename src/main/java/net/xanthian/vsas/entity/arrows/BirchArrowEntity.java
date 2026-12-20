package net.xanthian.vsas.entity.arrows;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.xanthian.vsas.entity.EntityInit;
import net.xanthian.vsas.items.Arrows;

public class BirchArrowEntity
        extends VariantArrowEntity {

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
    protected Item getArrowItem() {
        return Arrows.BIRCH_ARROW_ITEM;
    }
}