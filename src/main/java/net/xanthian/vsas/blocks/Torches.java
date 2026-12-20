package net.xanthian.vsas.blocks;

import com.google.common.collect.Maps;
import net.minecraft.world.item.Item;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.level.block.Block;
import net.xanthian.vsas.Initialise;
import net.xanthian.vsas.util.Registration;
import net.xanthian.vsas.blocks.blocktypes.VariantTorchBlock;
import net.xanthian.vsas.blocks.blocktypes.VariantWallTorchBlock;

import java.util.Map;

public class Torches {

    public static Map<ResourceLocation, Block> MOD_TORCHES = Maps.newHashMap();
    public static Map<ResourceLocation, Block> MOD_WALL_TORCHES = Maps.newHashMap();
    public static final Block ACACIA_TORCH = new VariantTorchBlock();
    public static final Block WALL_ACACIA_TORCH = new VariantWallTorchBlock();
    public static final Block BAMBOO_TORCH = new VariantTorchBlock();
    public static final Block WALL_BAMBOO_TORCH = new VariantWallTorchBlock();
    public static final Block BIRCH_TORCH = new VariantTorchBlock();
    public static final Block WALL_BIRCH_TORCH = new VariantWallTorchBlock();
    public static final Block CHERRY_TORCH = new VariantTorchBlock();
    public static final Block WALL_CHERRY_TORCH = new VariantWallTorchBlock();
    public static final Block CRIMSON_TORCH = new VariantTorchBlock();
    public static final Block WALL_CRIMSON_TORCH = new VariantWallTorchBlock();
    public static final Block DARK_OAK_TORCH = new VariantTorchBlock();
    public static final Block WALL_DARK_OAK_TORCH = new VariantWallTorchBlock();
    public static final Block JUNGLE_TORCH = new VariantTorchBlock();
    public static final Block WALL_JUNGLE_TORCH = new VariantWallTorchBlock();
    public static final Block MANGROVE_TORCH = new VariantTorchBlock();
    public static final Block WALL_MANGROVE_TORCH = new VariantWallTorchBlock();
    public static final Block SPRUCE_TORCH = new VariantTorchBlock();
    public static final Block WALL_SPRUCE_TORCH = new VariantWallTorchBlock();
    public static final Block WARPED_TORCH = new VariantTorchBlock();
    public static final Block WALL_WARPED_TORCH = new VariantWallTorchBlock();

    public static void registerTorchBlocks() {
        initTorchBlock("torches/acacia_torch", ACACIA_TORCH, "torches/wall_acacia_torch", WALL_ACACIA_TORCH);
        initTorchBlock("torches/bamboo_torch", BAMBOO_TORCH, "torches/wall_bamboo_torch", WALL_BAMBOO_TORCH);
        initTorchBlock("torches/birch_torch", BIRCH_TORCH, "torches/wall_birch_torch", WALL_BIRCH_TORCH);
        initTorchBlock("torches/cherry_torch", CHERRY_TORCH, "torches/wall_cherry_torch", WALL_CHERRY_TORCH);
        initTorchBlock("torches/crimson_torch", CRIMSON_TORCH, "torches/wall_crimson_torch", WALL_CRIMSON_TORCH);
        initTorchBlock("torches/dark_oak_torch", DARK_OAK_TORCH, "torches/wall_dark_oak_torch", WALL_DARK_OAK_TORCH);
        initTorchBlock("torches/jungle_torch", JUNGLE_TORCH, "torches/wall_jungle_torch", WALL_JUNGLE_TORCH);
        initTorchBlock("torches/mangrove_torch", MANGROVE_TORCH, "torches/wall_mangrove_torch", WALL_MANGROVE_TORCH);
        initTorchBlock("torches/spruce_torch", SPRUCE_TORCH, "torches/wall_spruce_torch", WALL_SPRUCE_TORCH);
        initTorchBlock("torches/warped_torch", WARPED_TORCH, "torches/wall_warped_torch", WALL_WARPED_TORCH);
    }

    private static void initTorchBlock(String torchName, Block torch, String wallTorchName, Block wallTorch) {
        ResourceLocation identifier = ResourceLocation.tryBuild(Initialise.MOD_ID, torchName);
        ResourceLocation identifier2 = ResourceLocation.tryBuild(Initialise.MOD_ID, wallTorchName);
        MOD_TORCHES.put(identifier, torch);
        MOD_WALL_TORCHES.put(identifier2, wallTorch);
        Registration.block(ResourceLocation.tryBuild(Initialise.MOD_ID, torchName), torch);
        Registration.block(ResourceLocation.tryBuild(Initialise.MOD_ID, wallTorchName), wallTorch);
        Registration.blockItem(ResourceLocation.tryBuild(Initialise.MOD_ID, torchName), () -> new StandingAndWallBlockItem(torch, wallTorch, new Item.Properties(), Direction.DOWN));
    }
}