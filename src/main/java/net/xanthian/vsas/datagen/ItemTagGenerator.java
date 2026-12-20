package net.xanthian.vsas.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.xanthian.vsas.blocks.*;
import net.xanthian.vsas.items.*;
import net.xanthian.vsas.items.itemtypes.VariantCarrotOnAStickItem;
import net.xanthian.vsas.items.itemtypes.VariantFungusOnAStickItem;
import net.xanthian.vsas.util.ModItemTags;

import java.util.concurrent.CompletableFuture;

import static net.xanthian.vsas.Initialise.MOD_ID;

public class ItemTagGenerator extends ItemTagsProvider {

    private static final TagKey<Item> ARROWS = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "arrows"));
    private static final TagKey<Item> BOWS = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "bows"));
    private static final TagKey<Item> WOODEN_AXES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "wooden_axes"));
    private static final TagKey<Item> STONE_AXES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "stone_axes"));
    private static final TagKey<Item> IRON_AXES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "iron_axes"));
    private static final TagKey<Item> GOLDEN_AXES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "golden_axes"));
    private static final TagKey<Item> DIAMOND_AXES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "diamond_axes"));
    private static final TagKey<Item> NETHERITE_AXES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "netherite_axes"));
    private static final TagKey<Item> BRUSHES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "brushes"));
    private static final TagKey<Item> CAMPFIRES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "campfires"));
    private static final TagKey<Item> GRINDSTONES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "grindstones"));
    private static final TagKey<Item> NETHERITE_HOES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "netherite_hoes"));
    private static final TagKey<Item> LADDERS = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "ladders"));
    private static final TagKey<Item> LEVERS = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "levers"));
    private static final TagKey<Item> WOODEN_PICKAXES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "wooden_pickaxes"));
    private static final TagKey<Item> STONE_PICKAXES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "stone_pickaxes"));
    private static final TagKey<Item> IRON_PICKAXES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "iron_pickaxes"));
    private static final TagKey<Item> GOLDEN_PICKAXES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "golden_pickaxes"));
    private static final TagKey<Item> DIAMOND_PICKAXES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "diamond_pickaxes"));
    private static final TagKey<Item> NETHERITE_PICKAXES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "netherite_pickaxes"));
    private static final TagKey<Item> REDSTONE_TORCHES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "redstone_torches"));
    private static final TagKey<Item> WOODEN_SHOVELS = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "wooden_shovels"));
    private static final TagKey<Item> STONE_SHOVELS = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "stone_shovels"));
    private static final TagKey<Item> IRON_SHOVELS = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "iron_shovels"));
    private static final TagKey<Item> GOLDEN_SHOVELS = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "golden_shovels"));
    private static final TagKey<Item> DIAMOND_SHOVELS = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "diamond_shovels"));
    private static final TagKey<Item> NETHERITE_SHOVELS = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "netherite_shovels"));
    private static final TagKey<Item> SOUL_CAMPFIRES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "soul_campfires"));
    private static final TagKey<Item> SOUL_TORCHES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "soul_torches"));
    private static final TagKey<Item> WALL_SOUL_TORCHES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "wall_soul_torches"));
    private static final TagKey<Item> STONE_SWORDS = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "stone_swords"));
    private static final TagKey<Item> NETHERITE_SWORDS = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "netherite_swords"));
    private static final TagKey<Item> TORCHES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild(MOD_ID, "torches"));

    private static final TagKey<Item> ARCHER_AFHA = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild("archers", "auto_fire_hook_attachables"));
    private static final TagKey<Item> DNDO_ELF_SWORDS = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild("digs_dnd_origins", "elf_melee_weapons"));
    private static final TagKey<Item> DNDO_DROW_SWORDS = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild("digs_dnd_origins", "drow_melee_weapons"));
    private static final TagKey<Item> DNDO_ELF_RANGED = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild("digs_dnd_origins", "elf_ranged_weapons"));
    private static final TagKey<Item> DNDO_DROW_RANGED = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild("digs_dnd_origins", "drow_ranged_weapons"));
    private static final TagKey<Item> DNDO_DWARF_COMBAT = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild("digs_dnd_origins", "dwarven_combat_training_weapons"));
    private static final TagKey<Item> EXO_GOLDEN_TOOLS = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild("extraorigins", "golden_tools"));
    private static final TagKey<Item> EXO_NETHERITE_TOOLS = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryBuild("extraorigins", "netherite_tools"));
    private static final TagKey<Item> ORIGINS_RANGED = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryParse("origins:ranged_weapons"));
    private static final TagKey<Item> RCH_MID = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryParse("rightclickharvest:mid_tier_hoes"));


    private static final TagKey<Item> FORGE_AXES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryParse("forge:tools/axes"));
    private static final TagKey<Item> FORGE_JOB_SITE = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryParse("forge:villager_job_sites"));
    private static final TagKey<Item> FORGE_PICKAXES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryParse("forge:tools/pickaxes"));
    private static final TagKey<Item> FORGE_SHOVELS = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.tryParse("forge:tools/shovels"));

    public ItemTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture, CompletableFuture<TagLookup<Block>> blockTags, ExistingFileHelper fileHelper) {
        super(output, registriesFuture, blockTags, MOD_ID, fileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider arg) {

        // What pigs and striders follow (see PigEntityMixin and StriderEntityMixin)
        for (Item item : OnAStick.ONASTICK.values()) {
            tag(item instanceof VariantCarrotOnAStickItem
                    ? VariantCarrotOnAStickItem.PIG_FEEDER_INGREDIENT_TAG
                    : VariantFungusOnAStickItem.STRIDER_FEEDER_INGREDIENT_TAG).add(item);
        }

        for (Block block : ActivatorRails.MOD_ACTIVATOR_RAILS.values()) {
            tag(ItemTags.RAILS)
                    .add(block.asItem());
        }

        for (Block block : Campfires.MOD_CAMPFIRES.values()) {
            tag(CAMPFIRES)
                    .add(block.asItem());
        }

        for (Block block : DetectorRails.MOD_DETECTOR_RAILS.values()) {
            tag(ItemTags.RAILS)
                    .add(block.asItem());
        }

        for (Block block : Grindstones.MOD_GRINDSTONES.values()) {
            tag(GRINDSTONES)
                    .add(block.asItem());
        }

        for (Block block : Ladders.MOD_LADDERS.values()) {
            tag(LADDERS)
                    .add(block.asItem());
        }

        for (Block block : PoweredRails.MOD_POWERED_RAILS.values()) {
            tag(ItemTags.RAILS)
                    .add(block.asItem());
        }

        for (Block block : Rails.MOD_RAILS.values()) {
            tag(ItemTags.RAILS)
                    .add(block.asItem());
        }

        for (Block block : RedstoneTorches.MOD_REDSTONE_TORCHES.values()) {
            tag(REDSTONE_TORCHES)
                    .add(block.asItem());
        }

        for (Block block : SoulCampfires.MOD_SOUL_CAMPFIRES.values()) {
            tag(SOUL_CAMPFIRES)
                    .add(block.asItem());
        }

        for (Block block : SoulTorches.MOD_SOUL_TORCHES.values()) {
            tag(SOUL_TORCHES)
                    .add(block.asItem());
        }
        for (Block block : SoulTorches.MOD_SOUL_WALL_TORCHES.values()) {
            tag(WALL_SOUL_TORCHES)
                    .add(block.asItem());
        }

        for (Block block : Torches.MOD_TORCHES.values()) {
            tag(TORCHES)
                    .add(block.asItem());
        }

        for (Item item : Arrows.MOD_ARROWS.values()) {
            tag(ItemTags.ARROWS)
                    .add(item);
            tag(ARROWS)
                    .add(item);
        }

        for (Item item : Arrows.MOD_TIPPED_ARROWS.values()) {
            tag(ItemTags.ARROWS)
                    .add(item);
        }

        for (Item item : Axes.MOD_AXES.values()) {
            tag(FORGE_AXES)
                    .add(item);
            tag(DNDO_DWARF_COMBAT)
                    .add(item);
            tag(ItemTags.AXES)
                    .add(item);
            tag(ItemTags.TOOLS)
                    .add(item);
        }

        for (Item item : Bows.MOD_BOWS.values()) {
            tag(BOWS)
                    .add(item);
            tag(Tags.Items.TOOLS_BOWS)
                    .add(item);
            tag(ARCHER_AFHA)
                    .add(item);
            tag(DNDO_ELF_RANGED)
                    .add(item);
            tag(ORIGINS_RANGED)
                    .add(item);
        }

        for (Item item : Brushes.MOD_BRUSHES.values()) {
            tag(BRUSHES)
                    .add(item);
        }

        for (Item item : Crossbows.MOD_CROSSBOWS.values()) {
            tag(ORIGINS_RANGED)
                    .add(item);
            tag(DNDO_DROW_RANGED)
                    .add(item);
            tag(Tags.Items.TOOLS_CROSSBOWS)
                    .add(item);
            tag(ARCHER_AFHA)
                    .add(item);
        }

        for (Item item : FishingRods.MOD_FISHING_RODS.values()) {
            tag(Tags.Items.TOOLS_FISHING_RODS)
                    .add(item);
        }

        for (Item item : Hoes.MOD_HOES.values()) {
            tag(ItemTags.HOES)
                    .add(item);
            tag(ItemTags.TOOLS)
                    .add(item);
        }

        for (Block block : Levers.MOD_LEVERS.values()) {
            tag(LEVERS)
                    .add(block.asItem());
        }

        for (Item item : Pickaxes.MOD_PICKAXES.values()) {
            tag(FORGE_PICKAXES)
                    .add(item);
            tag(ItemTags.PICKAXES)
                    .add(item);
            tag(ItemTags.CLUSTER_MAX_HARVESTABLES)
                    .add(item);
            tag(ItemTags.TOOLS)
                    .add(item);
        }

        for (Item item : Shovels.MOD_SHOVELS.values()) {
            tag(FORGE_SHOVELS)
                    .add(item);
            tag(ItemTags.TOOLS)
                    .add(item);
            tag(ItemTags.SHOVELS)
                    .add(item);
        }

        for (Item item : Sticks.MOD_STICKS.values()) {
            tag(ModItemTags.STICKS)
                    .add(item);
            tag(Tags.Items.RODS_WOODEN)
                    .add(item);
        }

        for (Item item : Swords.MOD_SWORDS.values()) {
            tag(ItemTags.TOOLS)
                    .add(item);
            tag(ItemTags.SWORDS)
                    .add(item);
            tag(DNDO_ELF_SWORDS)
                    .add(item);
            tag(DNDO_DROW_SWORDS)
                    .add(item);
        }

        tag(STONE_SWORDS)
                .add(Swords.ACACIA_STONE_SWORD)
                .add(Swords.BAMBOO_STONE_SWORD)
                .add(Swords.BIRCH_STONE_SWORD)
                .add(Swords.CHERRY_STONE_SWORD)
                .add(Swords.CRIMSON_STONE_SWORD)
                .add(Swords.DARK_OAK_STONE_SWORD)
                .add(Swords.JUNGLE_STONE_SWORD)
                .add(Swords.MANGROVE_STONE_SWORD)
                .add(Swords.SPRUCE_STONE_SWORD)
                .add(Swords.WARPED_STONE_SWORD);

        tag(NETHERITE_SWORDS)
                .add(Swords.ACACIA_NETHERITE_SWORD)
                .add(Swords.BAMBOO_NETHERITE_SWORD)
                .add(Swords.BIRCH_NETHERITE_SWORD)
                .add(Swords.CHERRY_NETHERITE_SWORD)
                .add(Swords.CRIMSON_NETHERITE_SWORD)
                .add(Swords.DARK_OAK_NETHERITE_SWORD)
                .add(Swords.JUNGLE_NETHERITE_SWORD)
                .add(Swords.MANGROVE_NETHERITE_SWORD)
                .add(Swords.SPRUCE_NETHERITE_SWORD)
                .add(Swords.WARPED_NETHERITE_SWORD);

        tag(NETHERITE_HOES)
                .add(Hoes.ACACIA_NETHERITE_HOE)
                .add(Hoes.BAMBOO_NETHERITE_HOE)
                .add(Hoes.BIRCH_NETHERITE_HOE)
                .add(Hoes.CHERRY_NETHERITE_HOE)
                .add(Hoes.CRIMSON_NETHERITE_HOE)
                .add(Hoes.DARK_OAK_NETHERITE_HOE)
                .add(Hoes.JUNGLE_NETHERITE_HOE)
                .add(Hoes.MANGROVE_NETHERITE_HOE)
                .add(Hoes.SPRUCE_NETHERITE_HOE)
                .add(Hoes.WARPED_NETHERITE_HOE);

        tag(WOODEN_PICKAXES)
                .add(Pickaxes.ACACIA_WOODEN_PICKAXE)
                .add(Pickaxes.BAMBOO_WOODEN_PICKAXE)
                .add(Pickaxes.BIRCH_WOODEN_PICKAXE)
                .add(Pickaxes.CHERRY_WOODEN_PICKAXE)
                .add(Pickaxes.CRIMSON_WOODEN_PICKAXE)
                .add(Pickaxes.DARK_OAK_WOODEN_PICKAXE)
                .add(Pickaxes.JUNGLE_WOODEN_PICKAXE)
                .add(Pickaxes.MANGROVE_WOODEN_PICKAXE)
                .add(Pickaxes.SPRUCE_WOODEN_PICKAXE)
                .add(Pickaxes.WARPED_WOODEN_PICKAXE);

        tag(STONE_PICKAXES)
                .add(Pickaxes.ACACIA_STONE_PICKAXE)
                .add(Pickaxes.BAMBOO_STONE_PICKAXE)
                .add(Pickaxes.BIRCH_STONE_PICKAXE)
                .add(Pickaxes.CHERRY_STONE_PICKAXE)
                .add(Pickaxes.CRIMSON_STONE_PICKAXE)
                .add(Pickaxes.DARK_OAK_STONE_PICKAXE)
                .add(Pickaxes.JUNGLE_STONE_PICKAXE)
                .add(Pickaxes.MANGROVE_STONE_PICKAXE)
                .add(Pickaxes.SPRUCE_STONE_PICKAXE)
                .add(Pickaxes.WARPED_STONE_PICKAXE);

        tag(IRON_PICKAXES)
                .add(Pickaxes.ACACIA_IRON_PICKAXE)
                .add(Pickaxes.BAMBOO_IRON_PICKAXE)
                .add(Pickaxes.BIRCH_IRON_PICKAXE)
                .add(Pickaxes.CHERRY_IRON_PICKAXE)
                .add(Pickaxes.CRIMSON_IRON_PICKAXE)
                .add(Pickaxes.DARK_OAK_IRON_PICKAXE)
                .add(Pickaxes.JUNGLE_IRON_PICKAXE)
                .add(Pickaxes.MANGROVE_IRON_PICKAXE)
                .add(Pickaxes.SPRUCE_IRON_PICKAXE)
                .add(Pickaxes.WARPED_IRON_PICKAXE);

        tag(GOLDEN_PICKAXES)
                .add(Pickaxes.ACACIA_GOLDEN_PICKAXE)
                .add(Pickaxes.BAMBOO_GOLDEN_PICKAXE)
                .add(Pickaxes.BIRCH_GOLDEN_PICKAXE)
                .add(Pickaxes.CHERRY_GOLDEN_PICKAXE)
                .add(Pickaxes.CRIMSON_GOLDEN_PICKAXE)
                .add(Pickaxes.DARK_OAK_GOLDEN_PICKAXE)
                .add(Pickaxes.JUNGLE_GOLDEN_PICKAXE)
                .add(Pickaxes.MANGROVE_GOLDEN_PICKAXE)
                .add(Pickaxes.SPRUCE_GOLDEN_PICKAXE)
                .add(Pickaxes.WARPED_GOLDEN_PICKAXE);

        tag(DIAMOND_PICKAXES)
                .add(Pickaxes.ACACIA_DIAMOND_PICKAXE)
                .add(Pickaxes.BAMBOO_DIAMOND_PICKAXE)
                .add(Pickaxes.BIRCH_DIAMOND_PICKAXE)
                .add(Pickaxes.CHERRY_DIAMOND_PICKAXE)
                .add(Pickaxes.CRIMSON_DIAMOND_PICKAXE)
                .add(Pickaxes.DARK_OAK_DIAMOND_PICKAXE)
                .add(Pickaxes.JUNGLE_DIAMOND_PICKAXE)
                .add(Pickaxes.MANGROVE_DIAMOND_PICKAXE)
                .add(Pickaxes.SPRUCE_DIAMOND_PICKAXE)
                .add(Pickaxes.WARPED_DIAMOND_PICKAXE);

        tag(NETHERITE_PICKAXES)
                .add(Pickaxes.ACACIA_NETHERITE_PICKAXE)
                .add(Pickaxes.BAMBOO_NETHERITE_PICKAXE)
                .add(Pickaxes.BIRCH_NETHERITE_PICKAXE)
                .add(Pickaxes.CHERRY_NETHERITE_PICKAXE)
                .add(Pickaxes.CRIMSON_NETHERITE_PICKAXE)
                .add(Pickaxes.DARK_OAK_NETHERITE_PICKAXE)
                .add(Pickaxes.JUNGLE_NETHERITE_PICKAXE)
                .add(Pickaxes.MANGROVE_NETHERITE_PICKAXE)
                .add(Pickaxes.SPRUCE_NETHERITE_PICKAXE)
                .add(Pickaxes.WARPED_NETHERITE_PICKAXE);

        tag(WOODEN_AXES)
                .add(Axes.ACACIA_WOODEN_AXE)
                .add(Axes.BAMBOO_WOODEN_AXE)
                .add(Axes.BIRCH_WOODEN_AXE)
                .add(Axes.CHERRY_WOODEN_AXE)
                .add(Axes.CRIMSON_WOODEN_AXE)
                .add(Axes.DARK_OAK_WOODEN_AXE)
                .add(Axes.JUNGLE_WOODEN_AXE)
                .add(Axes.MANGROVE_WOODEN_AXE)
                .add(Axes.SPRUCE_WOODEN_AXE)
                .add(Axes.WARPED_WOODEN_AXE);

        tag(STONE_AXES)
                .add(Axes.ACACIA_STONE_AXE)
                .add(Axes.BAMBOO_STONE_AXE)
                .add(Axes.BIRCH_STONE_AXE)
                .add(Axes.CHERRY_STONE_AXE)
                .add(Axes.CRIMSON_STONE_AXE)
                .add(Axes.DARK_OAK_STONE_AXE)
                .add(Axes.JUNGLE_STONE_AXE)
                .add(Axes.MANGROVE_STONE_AXE)
                .add(Axes.SPRUCE_STONE_AXE)
                .add(Axes.WARPED_STONE_AXE);

        tag(IRON_AXES)
                .add(Axes.ACACIA_IRON_AXE)
                .add(Axes.BAMBOO_IRON_AXE)
                .add(Axes.BIRCH_IRON_AXE)
                .add(Axes.CHERRY_IRON_AXE)
                .add(Axes.CRIMSON_IRON_AXE)
                .add(Axes.DARK_OAK_IRON_AXE)
                .add(Axes.JUNGLE_IRON_AXE)
                .add(Axes.MANGROVE_IRON_AXE)
                .add(Axes.SPRUCE_IRON_AXE)
                .add(Axes.WARPED_IRON_AXE);

        tag(GOLDEN_AXES)
                .add(Axes.ACACIA_GOLDEN_AXE)
                .add(Axes.BAMBOO_GOLDEN_AXE)
                .add(Axes.BIRCH_GOLDEN_AXE)
                .add(Axes.CHERRY_GOLDEN_AXE)
                .add(Axes.CRIMSON_GOLDEN_AXE)
                .add(Axes.DARK_OAK_GOLDEN_AXE)
                .add(Axes.JUNGLE_GOLDEN_AXE)
                .add(Axes.MANGROVE_GOLDEN_AXE)
                .add(Axes.SPRUCE_GOLDEN_AXE)
                .add(Axes.WARPED_GOLDEN_AXE);

        tag(DIAMOND_AXES)
                .add(Axes.ACACIA_DIAMOND_AXE)
                .add(Axes.BAMBOO_DIAMOND_AXE)
                .add(Axes.BIRCH_DIAMOND_AXE)
                .add(Axes.CHERRY_DIAMOND_AXE)
                .add(Axes.CRIMSON_DIAMOND_AXE)
                .add(Axes.DARK_OAK_DIAMOND_AXE)
                .add(Axes.JUNGLE_DIAMOND_AXE)
                .add(Axes.MANGROVE_DIAMOND_AXE)
                .add(Axes.SPRUCE_DIAMOND_AXE)
                .add(Axes.WARPED_DIAMOND_AXE);

        tag(NETHERITE_AXES)
                .add(Axes.ACACIA_NETHERITE_AXE)
                .add(Axes.BAMBOO_NETHERITE_AXE)
                .add(Axes.BIRCH_NETHERITE_AXE)
                .add(Axes.CHERRY_NETHERITE_AXE)
                .add(Axes.CRIMSON_NETHERITE_AXE)
                .add(Axes.DARK_OAK_NETHERITE_AXE)
                .add(Axes.JUNGLE_NETHERITE_AXE)
                .add(Axes.MANGROVE_NETHERITE_AXE)
                .add(Axes.SPRUCE_NETHERITE_AXE)
                .add(Axes.WARPED_NETHERITE_AXE);

        tag(WOODEN_SHOVELS)
                .add(Shovels.ACACIA_WOODEN_SHOVEL)
                .add(Shovels.BAMBOO_WOODEN_SHOVEL)
                .add(Shovels.BIRCH_WOODEN_SHOVEL)
                .add(Shovels.CHERRY_WOODEN_SHOVEL)
                .add(Shovels.CRIMSON_WOODEN_SHOVEL)
                .add(Shovels.DARK_OAK_WOODEN_SHOVEL)
                .add(Shovels.JUNGLE_WOODEN_SHOVEL)
                .add(Shovels.MANGROVE_WOODEN_SHOVEL)
                .add(Shovels.SPRUCE_WOODEN_SHOVEL)
                .add(Shovels.WARPED_WOODEN_SHOVEL);

        tag(STONE_SHOVELS)
                .add(Shovels.ACACIA_STONE_SHOVEL)
                .add(Shovels.BAMBOO_STONE_SHOVEL)
                .add(Shovels.BIRCH_STONE_SHOVEL)
                .add(Shovels.CHERRY_STONE_SHOVEL)
                .add(Shovels.CRIMSON_STONE_SHOVEL)
                .add(Shovels.DARK_OAK_STONE_SHOVEL)
                .add(Shovels.JUNGLE_STONE_SHOVEL)
                .add(Shovels.MANGROVE_STONE_SHOVEL)
                .add(Shovels.SPRUCE_STONE_SHOVEL)
                .add(Shovels.WARPED_STONE_SHOVEL);

        tag(IRON_SHOVELS)
                .add(Shovels.ACACIA_IRON_SHOVEL)
                .add(Shovels.BAMBOO_IRON_SHOVEL)
                .add(Shovels.BIRCH_IRON_SHOVEL)
                .add(Shovels.CHERRY_IRON_SHOVEL)
                .add(Shovels.CRIMSON_IRON_SHOVEL)
                .add(Shovels.DARK_OAK_IRON_SHOVEL)
                .add(Shovels.JUNGLE_IRON_SHOVEL)
                .add(Shovels.MANGROVE_IRON_SHOVEL)
                .add(Shovels.SPRUCE_IRON_SHOVEL)
                .add(Shovels.WARPED_IRON_SHOVEL);

        tag(GOLDEN_SHOVELS)
                .add(Shovels.ACACIA_GOLDEN_SHOVEL)
                .add(Shovels.BAMBOO_GOLDEN_SHOVEL)
                .add(Shovels.BIRCH_GOLDEN_SHOVEL)
                .add(Shovels.CHERRY_GOLDEN_SHOVEL)
                .add(Shovels.CRIMSON_GOLDEN_SHOVEL)
                .add(Shovels.DARK_OAK_GOLDEN_SHOVEL)
                .add(Shovels.JUNGLE_GOLDEN_SHOVEL)
                .add(Shovels.MANGROVE_GOLDEN_SHOVEL)
                .add(Shovels.SPRUCE_GOLDEN_SHOVEL)
                .add(Shovels.WARPED_GOLDEN_SHOVEL);

        tag(DIAMOND_SHOVELS)
                .add(Shovels.ACACIA_DIAMOND_SHOVEL)
                .add(Shovels.BAMBOO_DIAMOND_SHOVEL)
                .add(Shovels.BIRCH_DIAMOND_SHOVEL)
                .add(Shovels.CHERRY_DIAMOND_SHOVEL)
                .add(Shovels.CRIMSON_DIAMOND_SHOVEL)
                .add(Shovels.DARK_OAK_DIAMOND_SHOVEL)
                .add(Shovels.JUNGLE_DIAMOND_SHOVEL)
                .add(Shovels.MANGROVE_DIAMOND_SHOVEL)
                .add(Shovels.SPRUCE_DIAMOND_SHOVEL)
                .add(Shovels.WARPED_DIAMOND_SHOVEL);

        tag(NETHERITE_SHOVELS)
                .add(Shovels.ACACIA_NETHERITE_SHOVEL)
                .add(Shovels.BAMBOO_NETHERITE_SHOVEL)
                .add(Shovels.BIRCH_NETHERITE_SHOVEL)
                .add(Shovels.CHERRY_NETHERITE_SHOVEL)
                .add(Shovels.CRIMSON_NETHERITE_SHOVEL)
                .add(Shovels.DARK_OAK_NETHERITE_SHOVEL)
                .add(Shovels.JUNGLE_NETHERITE_SHOVEL)
                .add(Shovels.MANGROVE_NETHERITE_SHOVEL)
                .add(Shovels.SPRUCE_NETHERITE_SHOVEL)
                .add(Shovels.WARPED_NETHERITE_SHOVEL);

        tag(RCH_MID)
                .add(Hoes.ACACIA_GOLDEN_HOE)
                .add(Hoes.BAMBOO_GOLDEN_HOE)
                .add(Hoes.BIRCH_GOLDEN_HOE)
                .add(Hoes.CHERRY_GOLDEN_HOE)
                .add(Hoes.CRIMSON_GOLDEN_HOE)
                .add(Hoes.DARK_OAK_GOLDEN_HOE)
                .add(Hoes.JUNGLE_GOLDEN_HOE)
                .add(Hoes.MANGROVE_GOLDEN_HOE)
                .add(Hoes.SPRUCE_GOLDEN_HOE)
                .add(Hoes.WARPED_GOLDEN_HOE)
                .add(Hoes.ACACIA_DIAMOND_HOE)
                .add(Hoes.BAMBOO_DIAMOND_HOE)
                .add(Hoes.BIRCH_DIAMOND_HOE)
                .add(Hoes.CHERRY_DIAMOND_HOE)
                .add(Hoes.CRIMSON_DIAMOND_HOE)
                .add(Hoes.DARK_OAK_DIAMOND_HOE)
                .add(Hoes.JUNGLE_DIAMOND_HOE)
                .add(Hoes.MANGROVE_DIAMOND_HOE)
                .add(Hoes.SPRUCE_DIAMOND_HOE)
                .add(Hoes.WARPED_DIAMOND_HOE);

        tag(ItemTags.NON_FLAMMABLE_WOOD)
                .add(Ladders.CRIMSON_LADDER.asItem())
                .add(Ladders.WARPED_LADDER.asItem());

        tag(ItemTags.PIGLIN_LOVED)
                .addTag(GOLDEN_AXES)
                .add(Hoes.ACACIA_GOLDEN_HOE)
                .add(Hoes.BAMBOO_GOLDEN_HOE)
                .add(Hoes.BIRCH_GOLDEN_HOE)
                .add(Hoes.CHERRY_GOLDEN_HOE)
                .add(Hoes.CRIMSON_GOLDEN_HOE)
                .add(Hoes.DARK_OAK_GOLDEN_HOE)
                .add(Hoes.JUNGLE_GOLDEN_HOE)
                .add(Hoes.MANGROVE_GOLDEN_HOE)
                .add(Hoes.SPRUCE_GOLDEN_HOE)
                .add(Hoes.WARPED_GOLDEN_HOE)
                .addTag(GOLDEN_PICKAXES)
                .addTag(GOLDEN_SHOVELS)
                .add(Swords.ACACIA_GOLDEN_SWORD)
                .add(Swords.BAMBOO_GOLDEN_SWORD)
                .add(Swords.BIRCH_GOLDEN_SWORD)
                .add(Swords.CHERRY_GOLDEN_SWORD)
                .add(Swords.CRIMSON_GOLDEN_SWORD)
                .add(Swords.DARK_OAK_GOLDEN_SWORD)
                .add(Swords.JUNGLE_GOLDEN_SWORD)
                .add(Swords.MANGROVE_GOLDEN_SWORD)
                .add(Swords.SPRUCE_GOLDEN_SWORD)
                .add(Swords.WARPED_GOLDEN_SWORD);

        tag(ItemTags.PIGLIN_REPELLENTS)
                .addTag(SOUL_CAMPFIRES)
                .addTag(SOUL_TORCHES)
                .addTag(WALL_SOUL_TORCHES);


        tag(FORGE_JOB_SITE)
                .addTag(GRINDSTONES);

        tag(EXO_GOLDEN_TOOLS)
                .addTag(GOLDEN_AXES)
                .add(Hoes.ACACIA_GOLDEN_HOE)
                .add(Hoes.BIRCH_GOLDEN_HOE)
                .add(Hoes.CHERRY_GOLDEN_HOE)
                .add(Hoes.CRIMSON_GOLDEN_HOE)
                .add(Hoes.DARK_OAK_GOLDEN_HOE)
                .add(Hoes.JUNGLE_GOLDEN_HOE)
                .add(Hoes.MANGROVE_GOLDEN_HOE)
                .add(Hoes.SPRUCE_GOLDEN_HOE)
                .add(Hoes.WARPED_GOLDEN_HOE)
                .addTag(GOLDEN_PICKAXES)
                .addTag(GOLDEN_SHOVELS)
                .add(Swords.ACACIA_GOLDEN_SWORD)
                .add(Swords.BIRCH_GOLDEN_SWORD)
                .add(Swords.CHERRY_GOLDEN_SWORD)
                .add(Swords.CRIMSON_GOLDEN_SWORD)
                .add(Swords.DARK_OAK_GOLDEN_SWORD)
                .add(Swords.JUNGLE_GOLDEN_SWORD)
                .add(Swords.MANGROVE_GOLDEN_SWORD)
                .add(Swords.SPRUCE_GOLDEN_SWORD)
                .add(Swords.WARPED_GOLDEN_SWORD);

        tag(EXO_NETHERITE_TOOLS)
                .addTag(NETHERITE_AXES)
                .add(Hoes.ACACIA_NETHERITE_HOE)
                .add(Hoes.BIRCH_NETHERITE_HOE)
                .add(Hoes.CHERRY_NETHERITE_HOE)
                .add(Hoes.CRIMSON_NETHERITE_HOE)
                .add(Hoes.DARK_OAK_NETHERITE_HOE)
                .add(Hoes.JUNGLE_NETHERITE_HOE)
                .add(Hoes.MANGROVE_NETHERITE_HOE)
                .add(Hoes.SPRUCE_NETHERITE_HOE)
                .add(Hoes.WARPED_NETHERITE_HOE)
                .addTag(NETHERITE_PICKAXES)
                .addTag(NETHERITE_SHOVELS)
                .add(Swords.ACACIA_NETHERITE_SWORD)
                .add(Swords.BIRCH_NETHERITE_SWORD)
                .add(Swords.CHERRY_NETHERITE_SWORD)
                .add(Swords.CRIMSON_NETHERITE_SWORD)
                .add(Swords.DARK_OAK_NETHERITE_SWORD)
                .add(Swords.JUNGLE_NETHERITE_SWORD)
                .add(Swords.MANGROVE_NETHERITE_SWORD)
                .add(Swords.SPRUCE_NETHERITE_SWORD)
                .add(Swords.WARPED_NETHERITE_SWORD);
    }
}
