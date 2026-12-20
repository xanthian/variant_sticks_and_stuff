package net.xanthian.vsas.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.event.LootTableLoadEvent;
import net.xanthian.vsas.items.Sticks;

public class LootTableModifiers {

    // Leaves
    private static final ResourceLocation ACACIA_LEAVES_ID
            = ResourceLocation.tryBuild("minecraft", "blocks/acacia_leaves");
    private static final ResourceLocation BIRCH_LEAVES_ID
            = ResourceLocation.tryBuild("minecraft", "blocks/birch_leaves");
    private static final ResourceLocation CHERRY_LEAVES_ID
            = ResourceLocation.tryBuild("minecraft", "blocks/cherry_leaves");
    private static final ResourceLocation DARK_OAK_LEAVES_ID
            = ResourceLocation.tryBuild("minecraft", "blocks/dark_oak_leaves");
    private static final ResourceLocation JUNGLE_LEAVES_ID
            = ResourceLocation.tryBuild("minecraft", "blocks/jungle_leaves");
    private static final ResourceLocation MANGROVE_LEAVES_ID
            = ResourceLocation.tryBuild("minecraft", "blocks/mangrove_leaves");
    private static final ResourceLocation SPRUCE_LEAVES_ID
            = ResourceLocation.tryBuild("minecraft", "blocks/spruce_leaves");

    // Chests
    private static final ResourceLocation VILLAGE_CARTOGRAPHER_CHEST
            = ResourceLocation.tryBuild("minecraft", "chests/village/village_cartographer");
    private static final ResourceLocation VILLAGE_FLETCHER_CHEST
            = ResourceLocation.tryBuild("minecraft", "chests/village/village_fletcher");
    private static final ResourceLocation VILLAGE_TOOLSMITH_CHEST
            = ResourceLocation.tryBuild("minecraft", "chests/village/village_toolsmith");

    // Witch
    private static final ResourceLocation WITCH_STICKS
            = ResourceLocation.tryBuild("minecraft", "entities/witch");

    // Fishing
    private static final ResourceLocation FISH_STICKS
            = ResourceLocation.tryBuild("minecraft", "gameplay/fishing/junk");

    public static void modifyLootTables(LootTableLoadEvent event) {
        ResourceLocation id = event.getName();

        if (ACACIA_LEAVES_ID.equals(id)) {
            LootPool.Builder poolBuilder = LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1))
                    .when(LootItemRandomChanceCondition.randomChance(0.02F))
                    .add(LootItem.lootTableItem(Sticks.ACACIA_STICK));
            event.getTable().addPool(poolBuilder.build());
        }
        if (BIRCH_LEAVES_ID.equals(id)) {
            LootPool.Builder poolBuilder = LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1))
                    .when(LootItemRandomChanceCondition.randomChance(0.02f))
                    .add(LootItem.lootTableItem(Sticks.BIRCH_STICK));
            event.getTable().addPool(poolBuilder.build());
        }
        if (CHERRY_LEAVES_ID.equals(id)) {
            LootPool.Builder poolBuilder = LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1))
                    .when(LootItemRandomChanceCondition.randomChance(0.02f))
                    .add(LootItem.lootTableItem(Sticks.CHERRY_STICK));
            event.getTable().addPool(poolBuilder.build());
        }
        if (DARK_OAK_LEAVES_ID.equals(id)) {
            LootPool.Builder poolBuilder = LootPool.lootPool()
                    .when(LootItemRandomChanceCondition.randomChance(0.02f))
                    .add(LootItem.lootTableItem(Sticks.DARK_OAK_STICK));
            event.getTable().addPool(poolBuilder.build());
        }
        if (JUNGLE_LEAVES_ID.equals(id)) {
            LootPool.Builder poolBuilder = LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1))
                    .when(LootItemRandomChanceCondition.randomChance(0.02f))
                    .add(LootItem.lootTableItem(Sticks.JUNGLE_STICK));
            event.getTable().addPool(poolBuilder.build());
        }
        if (MANGROVE_LEAVES_ID.equals(id)) {
            LootPool.Builder poolBuilder = LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1))
                    .when(LootItemRandomChanceCondition.randomChance(0.02f))
                    .add(LootItem.lootTableItem(Sticks.MANGROVE_STICK));
            event.getTable().addPool(poolBuilder.build());
        }
        if (SPRUCE_LEAVES_ID.equals(id)) {
            LootPool.Builder poolBuilder = LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1))
                    .when(LootItemRandomChanceCondition.randomChance(0.02f))
                    .add(LootItem.lootTableItem(Sticks.SPRUCE_STICK));
            event.getTable().addPool(poolBuilder.build());
        }

        for (Item item : Sticks.MOD_STICKS.values()) {
            if (VILLAGE_CARTOGRAPHER_CHEST.equals(id)) {
                LootPool.Builder poolBuilder = LootPool.lootPool()
                        .setRolls(UniformGenerator.between(0, 1))
                        .add(LootItem.lootTableItem(item));
                event.getTable().addPool(poolBuilder.build());
            }
            if (VILLAGE_FLETCHER_CHEST.equals(id)) {
                LootPool.Builder poolBuilder = LootPool.lootPool()
                        .setRolls(UniformGenerator.between(0, 1))
                        .add(LootItem.lootTableItem(item));
                event.getTable().addPool(poolBuilder.build());
            }
            if (VILLAGE_TOOLSMITH_CHEST.equals(id)) {
                LootPool.Builder poolBuilder = LootPool.lootPool()
                        .setRolls(UniformGenerator.between(0, 2))
                        .add(LootItem.lootTableItem(item));
                event.getTable().addPool(poolBuilder.build());
            }
            if (WITCH_STICKS.equals(id)) {
                LootPool.Builder poolBuilder = LootPool.lootPool()
                        .setRolls(UniformGenerator.between(0, 3))
                        .add(LootItem.lootTableItem(item));
                event.getTable().addPool(poolBuilder.build());
            }
            if (FISH_STICKS.equals(id)) {
                LootPool.Builder poolBuilder = LootPool.lootPool()
                        .setRolls(UniformGenerator.between(0, 1))
                        .add(LootItem.lootTableItem(item));
                event.getTable().addPool(poolBuilder.build());
            }
        }

    }
}