package net.xanthian.vsas.items.itemtypes;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;

public class VariantCrossbowItem extends CrossbowItem {
    public VariantCrossbowItem() {
        super(new Item.Properties().durability(465));
    }

    @Override
    public boolean useOnRelease(ItemStack stack) {
        return stack.getItem() instanceof CrossbowItem;
    }
}