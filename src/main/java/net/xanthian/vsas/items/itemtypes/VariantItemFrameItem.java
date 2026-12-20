package net.xanthian.vsas.items.itemtypes;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemFrameItem;
import net.xanthian.vsas.entity.EntityInit;
import net.xanthian.vsas.entity.VariantGlowItemFrameEntity;
import net.xanthian.vsas.entity.VariantItemFrameEntity;

import java.util.Objects;

/** Placed by the vanilla code, with the entity swapped in HangingEntityItemMixin. */
public class VariantItemFrameItem extends ItemFrameItem {

    private final String wood;
    private final boolean glowing;

    public VariantItemFrameItem(String wood, boolean glowing) {
        super(glowing ? EntityType.GLOW_ITEM_FRAME : EntityType.ITEM_FRAME, new Item.Properties());
        this.wood = wood;
        this.glowing = glowing;
    }

    public EntityType<? extends ItemFrame> getEntityType() {
        return Objects.requireNonNull(this.glowing ? EntityInit.GLOW_ITEM_FRAMES.get(this.wood) : EntityInit.ITEM_FRAMES.get(this.wood), this.wood);
    }

    public ItemFrame createVariant(ItemFrame vanilla) {
        return this.glowing ? new VariantGlowItemFrameEntity(vanilla.level(), vanilla.getPos(), vanilla.getDirection(), this.wood)
                : new VariantItemFrameEntity(vanilla.level(), vanilla.getPos(), vanilla.getDirection(), this.wood);
    }
}
