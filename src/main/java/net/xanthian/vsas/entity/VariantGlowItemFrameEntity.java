package net.xanthian.vsas.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.GlowItemFrame;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.xanthian.vsas.items.ItemFrames;

import java.util.Objects;

public class VariantGlowItemFrameEntity extends GlowItemFrame implements VariantFrame {

    private final String wood;

    public VariantGlowItemFrameEntity(EntityType<? extends VariantGlowItemFrameEntity> entityType, Level world, String wood) {
        super(entityType, world);
        this.wood = wood;
    }

    public VariantGlowItemFrameEntity(Level world, BlockPos pos, Direction direction, String wood) {
        this(Objects.requireNonNull(EntityInit.GLOW_ITEM_FRAMES.get(wood), wood), world, wood);
        this.pos = pos;
        this.setDirection(direction);
    }

    @Override
    public String getWood() {
        return this.wood;
    }

    @Override
    protected ItemStack getFrameItemStack() {
        return new ItemStack(ItemFrames.byWood(this.wood, true));
    }
}
