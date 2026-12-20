package net.xanthian.vsas.entity.arrows;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.xanthian.vsas.entity.EntityInit;
import net.xanthian.vsas.items.Arrows;

public class DarkOakArrowEntity
        extends VariantArrowEntity {

    public DarkOakArrowEntity(EntityType<? extends DarkOakArrowEntity> entityType, Level world) {
        super(entityType, world);
    }

    public DarkOakArrowEntity(Level world, double x, double y, double z) {
        super(EntityInit.DARK_OAK_ARROW, x, y, z, world);
    }

    public DarkOakArrowEntity(Level world, LivingEntity owner) {
        super(EntityInit.DARK_OAK_ARROW, owner, world);
    }

    @Override
    protected Item getArrowItem() {
        return Arrows.DARK_OAK_ARROW_ITEM;
    }
}