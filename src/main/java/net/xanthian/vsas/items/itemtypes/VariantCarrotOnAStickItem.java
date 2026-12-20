package net.xanthian.vsas.items.itemtypes;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.item.FoodOnAStickItem;
import net.minecraft.world.item.Item;

public class VariantCarrotOnAStickItem extends FoodOnAStickItem<Pig> {
    public static TagKey<Item> PIG_FEEDER_INGREDIENT_TAG = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild("vsas", "carrotonastick"));

    public VariantCarrotOnAStickItem() {
        super(new Item.Properties().durability(25), EntityType.PIG, 7);
    }
}