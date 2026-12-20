package net.xanthian.vsas.items.itemtypes;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.item.FoodOnAStickItem;
import net.minecraft.world.item.Item;
import net.xanthian.vsas.util.Ids;

public class VariantCarrotOnAStickItem extends FoodOnAStickItem<Pig> {
    public static TagKey<Item> PIG_FEEDER_INGREDIENT_TAG = TagKey.create(Registries.ITEM, Ids.mod("carrotonastick"));

    public VariantCarrotOnAStickItem() {
        super(new Item.Properties().durability(25), EntityType.PIG, 7);
    }
}