package net.xanthian.vsas.entity.arrows;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.xanthian.vsas.entity.EntityInit;
import net.xanthian.vsas.items.Arrows;

public class JungleArrowEntity
        extends VariantArrowEntity {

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
    protected Item getArrowItem() {
        return Arrows.JUNGLE_ARROW_ITEM;
    }
}