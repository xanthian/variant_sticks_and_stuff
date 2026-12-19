package net.xanthian.vsas.util;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.event.furnace.FurnaceFuelBurnTimeEvent;
import net.xanthian.vsas.blocks.Ladders;
import net.xanthian.vsas.items.*;

import java.util.HashMap;
import java.util.Map;

public class ModRegistries {

    private static final Map<Item, Integer> FUELS = new HashMap<>();

    public static void onFurnaceFuelBurnTime(FurnaceFuelBurnTimeEvent event) {
        Integer burnTime = FUELS.get(event.getItemStack().getItem());
        if (burnTime != null) event.setBurnTime(burnTime);
    }

    private static void add(ItemLike item, int burnTime) {
        FUELS.put(item.asItem(), burnTime);
    }

    public static void registerFuels() {
        registerFuel();
    }

    private static void registerFuel() {

        for (Item item : FishingRods.MOD_FISHING_RODS.values()) {
            add(item, 300);
        }

        for (Block block : Ladders.MOD_LADDERS.values()) {
            add(block, 300);
        }

        for (Item item : Bows.MOD_BOWS.values()) {
            add(item, 300);
        }

        for (Item item : Crossbows.MOD_CROSSBOWS.values()) {
            add(item, 300);
        }

        add(Axes.ACACIA_WOODEN_AXE, 200);
        add(Axes.BAMBOO_WOODEN_AXE, 200);
        add(Axes.BIRCH_WOODEN_AXE, 200);
        add(Axes.CHERRY_WOODEN_AXE, 200);
        add(Axes.DARK_OAK_WOODEN_AXE, 200);
        add(Axes.JUNGLE_WOODEN_AXE, 200);
        add(Axes.MANGROVE_WOODEN_AXE, 200);
        add(Axes.SPRUCE_WOODEN_AXE, 200);

        add(Hoes.ACACIA_WOODEN_HOE, 200);
        add(Hoes.BAMBOO_WOODEN_HOE, 200);
        add(Hoes.BIRCH_WOODEN_HOE, 200);
        add(Hoes.CHERRY_WOODEN_HOE, 200);
        add(Hoes.DARK_OAK_WOODEN_HOE, 200);
        add(Hoes.JUNGLE_WOODEN_HOE, 200);
        add(Hoes.MANGROVE_WOODEN_HOE, 200);
        add(Hoes.SPRUCE_WOODEN_HOE, 200);

        add(Pickaxes.ACACIA_WOODEN_PICKAXE, 200);
        add(Pickaxes.BAMBOO_WOODEN_PICKAXE, 200);
        add(Pickaxes.BIRCH_WOODEN_PICKAXE, 200);
        add(Pickaxes.CHERRY_WOODEN_PICKAXE, 200);
        add(Pickaxes.DARK_OAK_WOODEN_PICKAXE, 200);
        add(Pickaxes.JUNGLE_WOODEN_PICKAXE, 200);
        add(Pickaxes.MANGROVE_WOODEN_PICKAXE, 200);
        add(Pickaxes.SPRUCE_WOODEN_PICKAXE, 200);

        add(Shovels.ACACIA_WOODEN_SHOVEL, 200);
        add(Shovels.BAMBOO_WOODEN_SHOVEL, 200);
        add(Shovels.BIRCH_WOODEN_SHOVEL, 200);
        add(Shovels.CHERRY_WOODEN_SHOVEL, 200);
        add(Shovels.DARK_OAK_WOODEN_SHOVEL, 200);
        add(Shovels.JUNGLE_WOODEN_SHOVEL, 200);
        add(Shovels.MANGROVE_WOODEN_SHOVEL, 200);
        add(Shovels.SPRUCE_WOODEN_SHOVEL, 200);

        add(Swords.ACACIA_WOODEN_SWORD, 200);
        add(Swords.BAMBOO_WOODEN_SWORD, 200);
        add(Swords.BIRCH_WOODEN_SWORD, 200);
        add(Swords.CHERRY_WOODEN_SWORD, 200);
        add(Swords.DARK_OAK_WOODEN_SWORD, 200);
        add(Swords.JUNGLE_WOODEN_SWORD, 200);
        add(Swords.MANGROVE_WOODEN_SWORD, 200);
        add(Swords.SPRUCE_WOODEN_SWORD, 200);

        for (Item stick : Sticks.MOD_STICKS.values()) {
            add(stick, 100);
        }
    }
}
