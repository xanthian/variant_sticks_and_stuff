package net.xanthian.vsas.items.itemtypes;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Strider;
import net.minecraft.world.item.FoodOnAStickItem;
import net.minecraft.world.item.Item;

public class VariantFungusOnAStickItem extends FoodOnAStickItem<Strider> {
    public static TagKey<Item> STRIDER_FEEDER_INGREDIENT_TAG = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild("vsas", "fungusonastick"));

    public VariantFungusOnAStickItem() {
        super(new Item.Properties().durability(100), EntityType.STRIDER, 1);
    }
}