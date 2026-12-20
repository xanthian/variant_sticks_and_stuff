package net.xanthian.vsas.items.itemtypes;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TippedArrowItem;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.level.Level;

public class VariantTippedArrowItem extends TippedArrowItem {

    private final ArrowItem arrow;

    public VariantTippedArrowItem(ArrowItem arrow) {
        super(new Item.Properties());
        this.arrow = arrow;
    }

    @Override
    public AbstractArrow createArrow(Level world, ItemStack stack, LivingEntity shooter) {
        AbstractArrow entity = this.arrow.createArrow(world, stack, shooter);
        if (entity instanceof Arrow tipped) tipped.setEffectsFromItem(stack);
        return entity;
    }

    @Override
    public String getDescriptionId(ItemStack stack) {
        return this.getDescriptionId();
    }

    /** Puts the wood in front of the vanilla name, so potions from other mods are named properly too. */
    @Override
    public Component getName(ItemStack stack) {
        String vanillaName = PotionUtils.getPotion(stack).getName(Items.TIPPED_ARROW.getDescriptionId() + ".effect.");
        return Component.translatable(this.getDescriptionId() + ".effect", Component.translatable(vanillaName));
    }
}
