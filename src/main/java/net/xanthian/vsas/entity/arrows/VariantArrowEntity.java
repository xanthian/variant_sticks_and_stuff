package net.xanthian.vsas.entity.arrows;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.xanthian.vsas.items.Arrows;
import net.xanthian.vsas.items.itemtypes.VariantTippedArrowItem;

import java.util.Objects;

/** Extends the vanilla arrow for its potion effects, colour and particles. */
public abstract class VariantArrowEntity extends Arrow {

    protected VariantArrowEntity(EntityType<? extends VariantArrowEntity> entityType, Level world) {
        super(entityType, world);
    }

    protected VariantArrowEntity(EntityType<? extends VariantArrowEntity> entityType, double x, double y, double z, Level world) {
        this(entityType, world);
        this.setPos(x, y, z);
    }

    protected VariantArrowEntity(EntityType<? extends VariantArrowEntity> entityType, LivingEntity owner, Level world) {
        this(entityType, owner.getX(), owner.getEyeY() - 0.1, owner.getZ(), world);
        this.setOwner(owner);
        if (owner instanceof Player) {
            this.pickup = Pickup.ALLOWED;
        }
    }

    /** The plain arrow of this wood. */
    protected abstract Item getArrowItem();

    @Override
    public void setEffectsFromItem(ItemStack stack) {
        // Vanilla only reads the potion from its own tipped arrow.
        if (stack.getItem() instanceof VariantTippedArrowItem) {
            ItemStack tipped = new ItemStack(Items.TIPPED_ARROW);
            tipped.setTag(stack.getTag());
            stack = tipped;
        }
        super.setEffectsFromItem(stack);
    }

    @Override
    protected ItemStack getPickupItem() {
        ItemStack vanilla = super.getPickupItem();
        if (!vanilla.is(Items.TIPPED_ARROW)) return new ItemStack(this.getArrowItem());
        ItemStack tipped = new ItemStack(Objects.requireNonNull(Arrows.MOD_TIPPED_ARROWS.get(this.getArrowItem())));
        tipped.setTag(vanilla.getTag());
        return tipped;
    }
}
