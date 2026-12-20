package net.xanthian.vsas.items.itemtypes;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ArmorStandItem;
import net.minecraft.world.item.Item;
import net.xanthian.vsas.entity.EntityInit;
import net.xanthian.vsas.entity.VariantArmorStandEntity;

import java.util.Objects;

/** Placed by the vanilla code, with the entity swapped in ArmorStandItemMixin. */
public class VariantArmorStandItem extends ArmorStandItem {

    private final String wood;

    public VariantArmorStandItem(String wood) {
        super(new Item.Properties().stacksTo(16));
        this.wood = wood;
    }

    public EntityType<VariantArmorStandEntity> getEntityType() {
        return Objects.requireNonNull(EntityInit.ARMOR_STANDS.get(this.wood), this.wood);
    }
}
