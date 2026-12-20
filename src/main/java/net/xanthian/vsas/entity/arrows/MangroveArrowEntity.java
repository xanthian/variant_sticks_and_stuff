package net.xanthian.vsas.entity.arrows;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.xanthian.vsas.entity.EntityInit;
import net.xanthian.vsas.items.Arrows;

public class MangroveArrowEntity
        extends VariantArrowEntity {

    public MangroveArrowEntity(EntityType<? extends MangroveArrowEntity> entityType, Level world) {
        super(entityType, world);
    }

    public MangroveArrowEntity(Level world, double x, double y, double z) {
        super(EntityInit.MANGROVE_ARROW, x, y, z, world);
    }

    public MangroveArrowEntity(Level world, LivingEntity owner) {
        super(EntityInit.MANGROVE_ARROW, owner, world);
    }

    @Override
    protected Item getArrowItem() {
        return Arrows.MANGROVE_ARROW_ITEM;
    }
}