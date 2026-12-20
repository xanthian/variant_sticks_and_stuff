package net.xanthian.vsas.blocks;

import com.google.common.collect.Maps;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.xanthian.vsas.Initialise;
import net.xanthian.vsas.util.Registration;
import net.xanthian.vsas.blocks.blocktypes.VariantCampfireBlock;

import java.util.Map;

public class SoulCampfires {

    public static Map<ResourceLocation, Block> MOD_SOUL_CAMPFIRES = Maps.newHashMap();

    public static final Block ACACIA_SOUL_CAMPFIRE = registerSoulCampfireBlock("campfires/acacia_soul_campfire", new VariantCampfireBlock(2, BlockBehaviour.Properties.copy(Blocks.SOUL_CAMPFIRE)));
    public static final Block BAMBOO_SOUL_CAMPFIRE = registerSoulCampfireBlock("campfires/bamboo_soul_campfire", new VariantCampfireBlock(2, BlockBehaviour.Properties.copy(Blocks.SOUL_CAMPFIRE)));
    public static final Block BIRCH_SOUL_CAMPFIRE = registerSoulCampfireBlock("campfires/birch_soul_campfire", new VariantCampfireBlock(2, BlockBehaviour.Properties.copy(Blocks.SOUL_CAMPFIRE)));
    public static final Block CHERRY_SOUL_CAMPFIRE = registerSoulCampfireBlock("campfires/cherry_soul_campfire", new VariantCampfireBlock(2, BlockBehaviour.Properties.copy(Blocks.SOUL_CAMPFIRE)));
    public static final Block CRIMSON_SOUL_CAMPFIRE = registerSoulCampfireBlock("campfires/crimson_soul_campfire", new VariantCampfireBlock(2, BlockBehaviour.Properties.copy(Blocks.SOUL_CAMPFIRE)));
    public static final Block DARK_OAK_SOUL_CAMPFIRE = registerSoulCampfireBlock("campfires/dark_oak_soul_campfire", new VariantCampfireBlock(2, BlockBehaviour.Properties.copy(Blocks.SOUL_CAMPFIRE)));
    public static final Block JUNGLE_SOUL_CAMPFIRE = registerSoulCampfireBlock("campfires/jungle_soul_campfire", new VariantCampfireBlock(2, BlockBehaviour.Properties.copy(Blocks.SOUL_CAMPFIRE)));
    public static final Block MANGROVE_SOUL_CAMPFIRE = registerSoulCampfireBlock("campfires/mangrove_soul_campfire", new VariantCampfireBlock(2, BlockBehaviour.Properties.copy(Blocks.SOUL_CAMPFIRE)));
    public static final Block SPRUCE_SOUL_CAMPFIRE = registerSoulCampfireBlock("campfires/spruce_soul_campfire", new VariantCampfireBlock(2, BlockBehaviour.Properties.copy(Blocks.SOUL_CAMPFIRE)));
    public static final Block WARPED_SOUL_CAMPFIRE = registerSoulCampfireBlock("campfires/warped_soul_campfire", new VariantCampfireBlock(2, BlockBehaviour.Properties.copy(Blocks.SOUL_CAMPFIRE)));

    private static Block registerSoulCampfireBlock(String name, Block block) {
        ResourceLocation identifier = ResourceLocation.tryBuild(Initialise.MOD_ID, name);
        Registration.blockItem(ResourceLocation.tryBuild(Initialise.MOD_ID, name), () -> new BlockItem(block, new Item.Properties()));
        MOD_SOUL_CAMPFIRES.put(identifier, block);
        return Registration.block(ResourceLocation.tryBuild(Initialise.MOD_ID, name), block);
    }

    public static void registerSoulCampfires() {
    }
}