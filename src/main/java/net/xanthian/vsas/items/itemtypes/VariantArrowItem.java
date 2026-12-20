package net.xanthian.vsas.items.itemtypes;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;

public abstract class VariantArrowItem extends ArrowItem {
    public VariantArrowItem() {
        super(new Item.Properties());
    }

    /** Forge only lets Infinity work with the plain arrow class unless told otherwise. */
    @Override
    public boolean isInfinite(ItemStack stack, ItemStack bow, Player player) {
        return EnchantmentHelper.getItemEnchantmentLevel(Enchantments.INFINITY_ARROWS, bow) > 0;
    }
}
