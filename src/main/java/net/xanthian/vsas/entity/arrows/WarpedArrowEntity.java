package net.xanthian.vsas.entity.arrows;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.xanthian.vsas.entity.EntityInit;
import net.xanthian.vsas.items.Arrows;

public class WarpedArrowEntity
        extends VariantArrowEntity {

    public WarpedArrowEntity(EntityType<? extends WarpedArrowEntity> entityType, Level world) {
        super(entityType, world);
    }

    public WarpedArrowEntity(Level world, double x, double y, double z) {
        super(EntityInit.WARPED_ARROW, x, y, z, world);
    }

    public WarpedArrowEntity(Level world, LivingEntity owner) {
        super(EntityInit.WARPED_ARROW, owner, world);
    }

    @Override
    protected Item getArrowItem() {
        return Arrows.WARPED_ARROW_ITEM;
    }
}