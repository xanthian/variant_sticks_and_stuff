package net.xanthian.vsas.materials;

import java.util.function.Supplier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;

public enum VariantMaterials implements Tier {

    // Wood
    ACACIA_PLANK(0, 59, 2.0F, 0.0F, 15, () -> Ingredient.of(Items.ACACIA_PLANKS)),
    BAMBOO_PLANK(0, 59, 2.0F, 0.0F, 15, () -> Ingredient.of(Items.BAMBOO_PLANKS)),
    BIRCH_PLANK(0, 59, 2.0F, 0.0F, 15, () -> Ingredient.of(Items.BIRCH_PLANKS)),
    CHERRY_PLANK(0, 59, 2.0F, 0.0F, 15, () -> Ingredient.of(Items.CHERRY_PLANKS)),
    CRIMSON_PLANK(0, 59, 2.0F, 0.0F, 15, () -> Ingredient.of(Items.CRIMSON_PLANKS)),
    DARK_OAK_PLANK(0, 59, 2.0F, 0.0F, 15, () -> Ingredient.of(Items.DARK_OAK_PLANKS)),
    JUNGLE_PLANK(0, 59, 2.0F, 0.0F, 15, () -> Ingredient.of(Items.JUNGLE_PLANKS)),
    OAK_PLANK(0, 59, 2.0F, 0.0F, 15, () -> Ingredient.of(Items.OAK_PLANKS)),
    MANGROVE_PLANK(0, 59, 2.0F, 0.0F, 15, () -> Ingredient.of(Items.MANGROVE_PLANKS)),
    SPRUCE_PLANK(0, 59, 2.0F, 0.0F, 15, () -> Ingredient.of(Items.SPRUCE_PLANKS)),
    WARPED_PLANK(0, 59, 2.0F, 0.0F, 15, () -> Ingredient.of(Items.WARPED_PLANKS));

    private final int miningLevel;
    private final int itemDurability;
    private final float miningSpeed;
    private final float attackDamage;
    private final int enchantability;
    private final Supplier<Ingredient> repairIngredient;

    VariantMaterials(int miningLevel, int itemDurability,
                     float miningSpeed, float attackDamage, int enchantability, Supplier<Ingredient> repairIngredient) {
        this.miningLevel = miningLevel;
        this.itemDurability = itemDurability;
        this.miningSpeed = miningSpeed;
        this.attackDamage = attackDamage;
        this.enchantability = enchantability;
        this.repairIngredient = repairIngredient;
    }

    /** Netherite tools must survive fire and lava, as the vanilla ones do. */
    public static Item.Properties toolProperties(Tier tier) {
        Item.Properties properties = new Item.Properties();
        return tier == Tiers.NETHERITE ? properties.fireResistant() : properties;
    }

    @Override
    public int getUses() {
        return this.itemDurability;
    }

    @Override
    public float getSpeed() {
        return this.miningSpeed;
    }

    @Override
    public float getAttackDamageBonus() {
        return this.attackDamage;
    }

    /** Deprecated by Forge, but every tier still has to have it. */
    @SuppressWarnings("deprecation")
    @Override
    public int getLevel() {
        return this.miningLevel;
    }

    @Override
    public int getEnchantmentValue() {
        return this.enchantability;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }
}