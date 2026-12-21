package net.xanthian.vsas.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.LanguageProvider;
import net.xanthian.vsas.Initialise;
import net.xanthian.vsas.blocks.*;
import net.xanthian.vsas.entity.EntityInit;
import net.xanthian.vsas.items.*;
import net.xanthian.vsas.items.itemtypes.VariantArmorStandItem;
import net.xanthian.vsas.items.itemtypes.VariantItemFrameItem;
import net.xanthian.vsas.util.Ids;

import java.util.List;
import java.util.Locale;

public class LangFileGenerator extends LanguageProvider {
    public LangFileGenerator(PackOutput output) {
        super(output, Initialise.MOD_ID, "en_us");
    }

    public static String generateBlockDisplayName(String prefix, Block block) {
        ResourceLocation name = Ids.of(block);
        String blockName = name.getPath();
        // Check if the block name starts with the specified prefix
        if (blockName.startsWith(prefix)) {
            // Remove the prefix
            String typeName = blockName.substring(prefix.length());
            // Replace underscores with spaces and capitalize the first letter
            String[] parts = typeName.split("_");
            StringBuilder displayName = new StringBuilder();
            for (String part : parts) {
                displayName.append(Character.toUpperCase(part.charAt(0)))
                        .append(part.substring(1))
                        .append(" ");
            }
            return displayName.toString().trim();
        }
        // Return a default value or handle cases where the prefix doesn't match
        return "Unknown Block";
    }

    public static String generateItemDisplayName(String prefix, Item item) {
        ResourceLocation name = Ids.of(item);
        String itemName = name.getPath();
        if (itemName.startsWith(prefix)) {
            String typeName = itemName.substring(prefix.length());
            String[] parts = typeName.split("_");
            StringBuilder displayName = new StringBuilder();
            for (String part : parts) {
                displayName.append(Character.toUpperCase(part.charAt(0)))
                        .append(part.substring(1))
                        .append(" ");
            }
            return displayName.toString().trim();
        }
        return "Unknown Item";
    }

    @Override
    protected void addTranslations() {
        // Every Compat puts the wood into these.
        add("item_type.vsas.stick", "%s Stick");
        for (String name : List.of("Ladder", "Lever", "Grindstone", "Torch", "Soul Torch", "Redstone Torch", "Campfire", "Soul Campfire", "Rail", "Powered Rail", "Detector Rail", "Activator Rail")) {
            String type = name.toLowerCase(Locale.ROOT).replace(' ', '_');
            add("block_type.vsas." + type, "%s " + name);
            if (type.endsWith("torch")) add("block_type.vsas.wall_" + type, "%s " + name);
        }


        // BLOCKS
        for (Block block : ActivatorRails.MOD_ACTIVATOR_RAILS.values()) {
            add(block, generateBlockDisplayName("rails/", block));
        }

        for (Block block : Campfires.MOD_CAMPFIRES.values()) {
            add(block, generateBlockDisplayName("campfires/", block));
        }

        for (Block block : DetectorRails.MOD_DETECTOR_RAILS.values()) {
            add(block, generateBlockDisplayName("rails/", block));
        }

        for (Block block : Grindstones.MOD_GRINDSTONES.values()) {
            add(block, generateBlockDisplayName("grindstones/", block));
        }

        for (Block block : Ladders.MOD_LADDERS.values()) {
            add(block, generateBlockDisplayName("ladders/", block));
        }

        for (Block block : Levers.MOD_LEVERS.values()) {
            add(block, generateBlockDisplayName("levers/", block));
        }

        for (Block block : PoweredRails.MOD_POWERED_RAILS.values()) {
            add(block, generateBlockDisplayName("rails/", block));
        }

        for (Block block : Rails.MOD_RAILS.values()) {
            add(block, generateBlockDisplayName("rails/", block));
        }

        for (Block block : RedstoneTorches.MOD_REDSTONE_TORCHES.values()) {
            add(block, generateBlockDisplayName("torches/", block));
        }

        for (Block block : SoulCampfires.MOD_SOUL_CAMPFIRES.values()) {
            add(block, generateBlockDisplayName("campfires/", block));
        }

        for (Block block : SoulTorches.MOD_SOUL_TORCHES.values()) {
            add(block, generateBlockDisplayName("torches/", block));
        }


        for (Block block : Torches.MOD_TORCHES.values()) {
            add(block, generateBlockDisplayName("torches/", block));
        }

        // ITEMS
        for (Item item : ArmorStands.MOD_ARMOR_STANDS.values()) {
            String name = generateItemDisplayName("armorstands/", item);
            add(item, name);
            add(((VariantArmorStandItem) item).getEntityType(), name);
        }

        for (var frames : List.of(ItemFrames.MOD_ITEM_FRAMES, ItemFrames.MOD_GLOW_ITEM_FRAMES)) {
            for (Item item : frames.values()) {
                String name = generateItemDisplayName("itemframes/", item);
                add(item, name);
                add(((VariantItemFrameItem) item).getEntityType(), name);
            }
        }

        for (Item item : Arrows.MOD_ARROWS.values()) {
            add(item, generateItemDisplayName("arrows/", item));
        }

        for (Item item : Arrows.MOD_TIPPED_ARROWS.values()) {
            String name = generateItemDisplayName("arrows/", item);
            add(item, name);
            add(item.getDescriptionId() + ".effect", name.replace("Tipped Arrow", "%s"));
        }

        for (Item item : Axes.MOD_AXES.values()) {
            add(item, generateItemDisplayName("axes/", item));
        }

        for (Item item : Bows.MOD_BOWS.values()) {
            add(item, generateItemDisplayName("bows/", item));
        }

        for (Item item : Brushes.MOD_BRUSHES.values()) {
            add(item, generateItemDisplayName("brushes/", item));
        }

        for (Item item : Crossbows.MOD_CROSSBOWS.values()) {
            add(item, generateItemDisplayName("crossbows/", item));
        }

        for (Item item : FishingRods.MOD_FISHING_RODS.values()) {
            add(item, generateItemDisplayName("fishingrods/", item));
        }

        for (Item item : Hoes.MOD_HOES.values()) {
            add(item, generateItemDisplayName("hoes/", item));
        }

        for (Item item : OnAStick.ONASTICK.values()) {
            add(item, generateItemDisplayName("onastick/", item));
        }

        for (Item item : Pickaxes.MOD_PICKAXES.values()) {
            add(item, generateItemDisplayName("pickaxes/", item));
        }

        for (Item item : Shovels.MOD_SHOVELS.values()) {
            add(item, generateItemDisplayName("shovels/", item));
        }

        for (Item item : Sticks.MOD_STICKS.values()) {
            add(item, generateItemDisplayName("sticks/", item));
        }

        for (Item item : Swords.MOD_SWORDS.values()) {
            add(item, generateItemDisplayName("swords/", item));
        }

        add(EntityInit.ACACIA_ARROW, "Acacia Arrow");
        add(EntityInit.BAMBOO_ARROW, "Bamboo Arrow");
        add(EntityInit.BIRCH_ARROW, "Birch Arrow");
        add(EntityInit.CHERRY_ARROW, "Cherry Arrow");
        add(EntityInit.CRIMSON_ARROW, "Crimson Arrow");
        add(EntityInit.DARK_OAK_ARROW, "Dark Oak Arrow");
        add(EntityInit.JUNGLE_ARROW, "Jungle Arrow");
        add(EntityInit.MANGROVE_ARROW, "Mangrove Arrow");
        add(EntityInit.OAK_ARROW, "Oak Arrow");
        add(EntityInit.WARPED_ARROW, "Warped Arrow");
    }
}
