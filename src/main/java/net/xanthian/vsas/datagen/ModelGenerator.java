package net.xanthian.vsas.datagen;

import com.google.gson.JsonObject;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.data.models.blockstates.PropertyDispatch;
import net.minecraft.data.models.blockstates.Variant;
import net.minecraft.data.models.blockstates.VariantProperties;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.models.model.ModelTemplate;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.data.models.model.TextureMapping;
import net.minecraft.data.models.model.TextureSlot;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.xanthian.vsas.blocks.*;
import net.xanthian.vsas.items.*;
import net.xanthian.vsas.renderer.VariantFrameModels;
import net.xanthian.vsas.util.Ids;
import net.xanthian.vsas.util.ModModel;
import net.xanthian.vsas.util.ModTextureKey;

import java.util.Optional;

import static net.minecraft.data.models.BlockModelGenerators.*;

public class ModelGenerator extends ModModelProvider {
    public ModelGenerator(PackOutput output) {
        super(output);
    }

    public static ResourceLocation getMCBlockId(String id) {
        return Ids.parse(id);
    }

    @Override
    protected void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {

        for (Block rail : ActivatorRails.MOD_ACTIVATOR_RAILS.values()) {
            blockStateModelGenerator.createActiveRail(rail);
        }

        for (Block rail : DetectorRails.MOD_DETECTOR_RAILS.values()) {
            blockStateModelGenerator.createActiveRail(rail);
        }

        for (Block campfires : Campfires.MOD_CAMPFIRES.values()) {
            createCampfire(blockStateModelGenerator, campfires);
        }

        createGrindstone(blockStateModelGenerator, Grindstones.ACACIA_GRINDSTONE, Blocks.ACACIA_LOG);
        createGrindstone(blockStateModelGenerator, Grindstones.BAMBOO_GRINDSTONE, Blocks.BAMBOO_MOSAIC);
        createGrindstone(blockStateModelGenerator, Grindstones.BIRCH_GRINDSTONE, Blocks.BIRCH_LOG);
        createGrindstone(blockStateModelGenerator, Grindstones.CHERRY_GRINDSTONE, Blocks.CHERRY_LOG);
        createGrindstone(blockStateModelGenerator, Grindstones.CRIMSON_GRINDSTONE, Blocks.CRIMSON_STEM);
        createGrindstone(blockStateModelGenerator, Grindstones.JUNGLE_GRINDSTONE, Blocks.JUNGLE_LOG);
        createGrindstone(blockStateModelGenerator, Grindstones.MANGROVE_GRINDSTONE, Blocks.MANGROVE_LOG);
        createGrindstone(blockStateModelGenerator, Grindstones.OAK_GRINDSTONE, Blocks.OAK_LOG);
        createGrindstone(blockStateModelGenerator, Grindstones.SPRUCE_GRINDSTONE, Blocks.SPRUCE_LOG);
        createGrindstone(blockStateModelGenerator, Grindstones.WARPED_GRINDSTONE, Blocks.WARPED_STEM);

        createLadder(blockStateModelGenerator, Ladders.ACACIA_LADDER, Blocks.ACACIA_PLANKS);
        createLadder(blockStateModelGenerator, Ladders.BAMBOO_LADDER, Blocks.BIRCH_PLANKS);
        createLadder(blockStateModelGenerator, Ladders.BIRCH_LADDER, Blocks.BIRCH_PLANKS);
        createLadder(blockStateModelGenerator, Ladders.CHERRY_LADDER, Blocks.CHERRY_PLANKS);
        createLadder(blockStateModelGenerator, Ladders.CRIMSON_LADDER, Blocks.CRIMSON_PLANKS);
        createLadder(blockStateModelGenerator, Ladders.DARK_OAK_LADDER, Blocks.DARK_OAK_PLANKS);
        createLadder(blockStateModelGenerator, Ladders.JUNGLE_LADDER, Blocks.JUNGLE_PLANKS);
        createLadder(blockStateModelGenerator, Ladders.MANGROVE_LADDER, Blocks.MANGROVE_PLANKS);
        createLadder(blockStateModelGenerator, Ladders.SPRUCE_LADDER, Blocks.SPRUCE_PLANKS);
        createLadder(blockStateModelGenerator, Ladders.WARPED_LADDER, Blocks.WARPED_PLANKS);

        for (Block lever : Levers.MOD_LEVERS.values()) {
            createLever(blockStateModelGenerator, lever);
        }

        for (Block rail : PoweredRails.MOD_POWERED_RAILS.values()) {
            blockStateModelGenerator.createActiveRail(rail);
        }

        for (Block rail : Rails.MOD_RAILS.values()) {
            blockStateModelGenerator.createPassiveRail(rail);
        }

        createRedstoneTorch(blockStateModelGenerator, RedstoneTorches.ACACIA_REDSTONE_TORCH, RedstoneTorches.WALL_ACACIA_REDSTONE_TORCH);
        createRedstoneTorch(blockStateModelGenerator, RedstoneTorches.BAMBOO_REDSTONE_TORCH, RedstoneTorches.WALL_BAMBOO_REDSTONE_TORCH);
        createRedstoneTorch(blockStateModelGenerator, RedstoneTorches.BIRCH_REDSTONE_TORCH, RedstoneTorches.WALL_BIRCH_REDSTONE_TORCH);
        createRedstoneTorch(blockStateModelGenerator, RedstoneTorches.CHERRY_REDSTONE_TORCH, RedstoneTorches.WALL_CHERRY_REDSTONE_TORCH);
        createRedstoneTorch(blockStateModelGenerator, RedstoneTorches.CRIMSON_REDSTONE_TORCH, RedstoneTorches.WALL_CRIMSON_REDSTONE_TORCH);
        createRedstoneTorch(blockStateModelGenerator, RedstoneTorches.DARK_OAK_REDSTONE_TORCH, RedstoneTorches.WALL_DARK_OAK_REDSTONE_TORCH);
        createRedstoneTorch(blockStateModelGenerator, RedstoneTorches.JUNGLE_REDSTONE_TORCH, RedstoneTorches.WALL_JUNGLE_REDSTONE_TORCH);
        createRedstoneTorch(blockStateModelGenerator, RedstoneTorches.MANGROVE_REDSTONE_TORCH, RedstoneTorches.WALL_MANGROVE_REDSTONE_TORCH);
        createRedstoneTorch(blockStateModelGenerator, RedstoneTorches.SPRUCE_REDSTONE_TORCH, RedstoneTorches.WALL_SPRUCE_REDSTONE_TORCH);
        createRedstoneTorch(blockStateModelGenerator, RedstoneTorches.WARPED_REDSTONE_TORCH, RedstoneTorches.WALL_WARPED_REDSTONE_TORCH);

        createSoulCampfire(blockStateModelGenerator, SoulCampfires.ACACIA_SOUL_CAMPFIRE, Campfires.ACACIA_CAMPFIRE);
        createSoulCampfire(blockStateModelGenerator, SoulCampfires.BAMBOO_SOUL_CAMPFIRE, Campfires.BAMBOO_CAMPFIRE);
        createSoulCampfire(blockStateModelGenerator, SoulCampfires.BIRCH_SOUL_CAMPFIRE, Campfires.BIRCH_CAMPFIRE);
        createSoulCampfire(blockStateModelGenerator, SoulCampfires.CHERRY_SOUL_CAMPFIRE, Campfires.CHERRY_CAMPFIRE);
        createSoulCampfire(blockStateModelGenerator, SoulCampfires.CRIMSON_SOUL_CAMPFIRE, Campfires.CRIMSON_CAMPFIRE);
        createSoulCampfire(blockStateModelGenerator, SoulCampfires.DARK_OAK_SOUL_CAMPFIRE, Campfires.DARK_OAK_CAMPFIRE);
        createSoulCampfire(blockStateModelGenerator, SoulCampfires.JUNGLE_SOUL_CAMPFIRE, Campfires.JUNGLE_CAMPFIRE);
        createSoulCampfire(blockStateModelGenerator, SoulCampfires.MANGROVE_SOUL_CAMPFIRE, Campfires.MANGROVE_CAMPFIRE);
        createSoulCampfire(blockStateModelGenerator, SoulCampfires.SPRUCE_SOUL_CAMPFIRE, Campfires.SPRUCE_CAMPFIRE);
        createSoulCampfire(blockStateModelGenerator, SoulCampfires.WARPED_SOUL_CAMPFIRE, Campfires.WARPED_CAMPFIRE);

        blockStateModelGenerator.createNormalTorch(SoulTorches.ACACIA_SOUL_TORCH, SoulTorches.WALL_ACACIA_SOUL_TORCH);
        blockStateModelGenerator.createNormalTorch(SoulTorches.BAMBOO_SOUL_TORCH, SoulTorches.WALL_BAMBOO_SOUL_TORCH);
        blockStateModelGenerator.createNormalTorch(SoulTorches.BIRCH_SOUL_TORCH, SoulTorches.WALL_BIRCH_SOUL_TORCH);
        blockStateModelGenerator.createNormalTorch(SoulTorches.CHERRY_SOUL_TORCH, SoulTorches.WALL_CHERRY_SOUL_TORCH);
        blockStateModelGenerator.createNormalTorch(SoulTorches.CRIMSON_SOUL_TORCH, SoulTorches.WALL_CRIMSON_SOUL_TORCH);
        blockStateModelGenerator.createNormalTorch(SoulTorches.DARK_OAK_SOUL_TORCH, SoulTorches.WALL_DARK_OAK_SOUL_TORCH);
        blockStateModelGenerator.createNormalTorch(SoulTorches.JUNGLE_SOUL_TORCH, SoulTorches.WALL_JUNGLE_SOUL_TORCH);
        blockStateModelGenerator.createNormalTorch(SoulTorches.MANGROVE_SOUL_TORCH, SoulTorches.WALL_MANGROVE_SOUL_TORCH);
        blockStateModelGenerator.createNormalTorch(SoulTorches.SPRUCE_SOUL_TORCH, SoulTorches.WALL_SPRUCE_SOUL_TORCH);
        blockStateModelGenerator.createNormalTorch(SoulTorches.WARPED_SOUL_TORCH, SoulTorches.WALL_WARPED_SOUL_TORCH);

        blockStateModelGenerator.createNormalTorch(Torches.ACACIA_TORCH, Torches.WALL_ACACIA_TORCH);
        blockStateModelGenerator.createNormalTorch(Torches.BAMBOO_TORCH, Torches.WALL_BAMBOO_TORCH);
        blockStateModelGenerator.createNormalTorch(Torches.BIRCH_TORCH, Torches.WALL_BIRCH_TORCH);
        blockStateModelGenerator.createNormalTorch(Torches.CHERRY_TORCH, Torches.WALL_CHERRY_TORCH);
        blockStateModelGenerator.createNormalTorch(Torches.CRIMSON_TORCH, Torches.WALL_CRIMSON_TORCH);
        blockStateModelGenerator.createNormalTorch(Torches.DARK_OAK_TORCH, Torches.WALL_DARK_OAK_TORCH);
        blockStateModelGenerator.createNormalTorch(Torches.JUNGLE_TORCH, Torches.WALL_JUNGLE_TORCH);
        blockStateModelGenerator.createNormalTorch(Torches.MANGROVE_TORCH, Torches.WALL_MANGROVE_TORCH);
        blockStateModelGenerator.createNormalTorch(Torches.SPRUCE_TORCH, Torches.WALL_SPRUCE_TORCH);
        blockStateModelGenerator.createNormalTorch(Torches.WARPED_TORCH, Torches.WALL_WARPED_TORCH);
    }

    @Override
    protected void generateItemModels(ItemModelGenerators itemModelGenerator) {

        for (Item stands : ArmorStands.MOD_ARMOR_STANDS.values()) {
            itemModelGenerator.generateFlatItem(stands, ModelTemplates.FLAT_ITEM);
        }

        for (String wood : ItemFrames.WOODS) {
            for (boolean glowing : new boolean[]{false, true}) {
                itemModelGenerator.generateFlatItem(ItemFrames.byWood(wood, glowing), ModelTemplates.FLAT_ITEM);
                for (boolean map : new boolean[]{false, true}) {
                    // The vanilla frame with other planks.
                    JsonObject textures = new JsonObject();
                    textures.addProperty("particle", "minecraft:block/" + wood + "_planks");
                    textures.addProperty("wood", "minecraft:block/" + wood + "_planks");
                    JsonObject model = new JsonObject();
                    model.addProperty("parent", "minecraft:block/" + (glowing ? "glow_item_frame" : "item_frame") + (map ? "_map" : ""));
                    model.add("textures", textures);
                    itemModelGenerator.output.accept(VariantFrameModels.get(wood, glowing, map), () -> model);
                }
            }
        }

        for (Item arrows : Arrows.MOD_ARROWS.values()) {
            itemModelGenerator.generateFlatItem(arrows, ModelTemplates.FLAT_ITEM);
        }

        for (Item arrows : Arrows.MOD_TIPPED_ARROWS.values()) {
            ModelTemplates.TWO_LAYERED_ITEM.create(ModelLocationUtils.getModelLocation(arrows),
                    TextureMapping.layered(TextureMapping.getItemTexture(Items.TIPPED_ARROW, "_head"), TextureMapping.getItemTexture(arrows, "_base")), itemModelGenerator.output);
        }

        for (Item axes : Axes.MOD_AXES.values()) {
            itemModelGenerator.generateFlatItem(axes, ModelTemplates.FLAT_HANDHELD_ITEM);
        }

        for (Item bows : Bows.MOD_BOWS.values()) {
            createBowItem(itemModelGenerator, bows);
        }

        for (Item bows : Crossbows.MOD_CROSSBOWS.values()) {
            createCrossBowItem(itemModelGenerator, bows);
        }

        for (Item hoes : Hoes.MOD_HOES.values()) {
            itemModelGenerator.generateFlatItem(hoes, ModelTemplates.FLAT_HANDHELD_ITEM);
        }

        for (Item onastick : OnAStick.ONASTICK.values()) {
            itemModelGenerator.generateFlatItem(onastick, ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        }

        for (Item pickaxes : Pickaxes.MOD_PICKAXES.values()) {
            itemModelGenerator.generateFlatItem(pickaxes, ModelTemplates.FLAT_HANDHELD_ITEM);
        }

        for (Item shovels : Shovels.MOD_SHOVELS.values()) {
            itemModelGenerator.generateFlatItem(shovels, ModelTemplates.FLAT_HANDHELD_ITEM);
        }

        for (Item sticks : Sticks.MOD_STICKS.values()) {
            itemModelGenerator.generateFlatItem(sticks, ModelTemplates.FLAT_HANDHELD_ITEM);
        }

        for (Item swords : Swords.MOD_SWORDS.values()) {
            itemModelGenerator.generateFlatItem(swords, ModelTemplates.FLAT_HANDHELD_ITEM);
        }
    }

    public final void createGrindstone(BlockModelGenerators blockStateModelGenerator, Block block, Block log) {
        TextureMapping textureMap = TextureMapping.singleSlot(
                        ModTextureKey.PIVOT, TextureMapping.getBlockTexture(block, "_pivot"))
                .put(ModTextureKey.ROUND, getMCBlockId("minecraft:block/grindstone_round"))
                .put(TextureSlot.SIDE, getMCBlockId("minecraft:block/grindstone_side"))
                .put(TextureSlot.PARTICLE, getMCBlockId("minecraft:block/grindstone_side"))
                .put(ModTextureKey.LEG, TextureMapping.getBlockTexture(log));
        ModModel.GRINDSTONE.create(block, textureMap, blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(block, Variant.variant()
                .with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(block))).with(PropertyDispatch.properties(BlockStateProperties.ATTACH_FACE, BlockStateProperties.HORIZONTAL_FACING).select(AttachFace.FLOOR, Direction.NORTH, Variant.variant()).select(AttachFace.FLOOR, Direction.EAST, Variant.variant()
                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)).select(AttachFace.FLOOR, Direction.SOUTH, Variant.variant()
                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180)).select(AttachFace.FLOOR, Direction.WEST, Variant.variant()
                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270)).select(AttachFace.WALL, Direction.NORTH, Variant.variant()
                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)).select(AttachFace.WALL, Direction.EAST, Variant.variant()
                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)).select(AttachFace.WALL, Direction.SOUTH, Variant.variant()
                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180)).select(AttachFace.WALL, Direction.WEST, Variant.variant()
                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270)).select(AttachFace.CEILING, Direction.SOUTH, Variant.variant()
                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R180)).select(AttachFace.CEILING, Direction.WEST, Variant.variant()
                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)).select(AttachFace.CEILING, Direction.NORTH, Variant.variant()
                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180)).select(AttachFace.CEILING, Direction.EAST, Variant.variant()
                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))));
    }

    public final void createLadder(BlockModelGenerators blockStateModelGenerator, Block block, Block planks) {
        TextureMapping textureMap = TextureMapping.singleSlot(
                        TextureSlot.PARTICLE, TextureMapping.getBlockTexture(planks))
                .put(TextureSlot.TEXTURE, TextureMapping.getBlockTexture(block));
        Item item = block.asItem();
        if (item != Items.AIR) {
            ModelTemplates.FLAT_ITEM.create(ModelLocationUtils.getModelLocation(item), TextureMapping.layer0(block), blockStateModelGenerator.modelOutput);
        }
        ModModel.LADDER.create(block, textureMap, blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(block, Variant.variant()
                .with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(block))).with(createHorizontalFacingDispatch()));
    }

    public final void createLever(BlockModelGenerators blockStateModelGenerator, Block block) {
        ResourceLocation identifier = ModelLocationUtils.getModelLocation(block);
        ResourceLocation identifier2 = ModelLocationUtils.getModelLocation(block, "_on");
        blockStateModelGenerator.createSimpleFlatItemModel(block);
        TextureMapping textureMap = TextureMapping.singleSlot(
                        TextureSlot.PARTICLE, getMCBlockId("minecraft:block/cobblestone"))
                .put(ModTextureKey.BASE, getMCBlockId("minecraft:block/cobblestone"))
                .put(ModTextureKey.LEVER, TextureMapping.getBlockTexture(block));
        ModModel.LEVER.create(block, textureMap, blockStateModelGenerator.modelOutput);
        ModModel.LEVER_ON.create(identifier2, textureMap, blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(block)
                .with(createBooleanModelDispatch(BlockStateProperties.POWERED, identifier, identifier2))
                .with(PropertyDispatch.properties(BlockStateProperties.ATTACH_FACE, BlockStateProperties.HORIZONTAL_FACING)
                        .select(AttachFace.CEILING, Direction.NORTH, Variant.variant()
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R180)
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(AttachFace.CEILING, Direction.EAST, Variant.variant()
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R180)
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(AttachFace.CEILING, Direction.SOUTH, Variant.variant()
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R180))
                        .select(AttachFace.CEILING, Direction.WEST, Variant.variant()
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R180)
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(AttachFace.FLOOR, Direction.NORTH, Variant.variant())
                        .select(AttachFace.FLOOR, Direction.EAST, Variant.variant()
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(AttachFace.FLOOR, Direction.SOUTH, Variant.variant()
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(AttachFace.FLOOR, Direction.WEST, Variant.variant()
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(AttachFace.WALL, Direction.NORTH, Variant.variant()
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90))
                        .select(AttachFace.WALL, Direction.EAST, Variant.variant()
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(AttachFace.WALL, Direction.SOUTH, Variant.variant()
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(AttachFace.WALL, Direction.WEST, Variant.variant()
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))));
    }

    public final void createCampfire(BlockModelGenerators blockStateModelGenerator, Block block) {
        ResourceLocation identifier = ModelLocationUtils.getModelLocation(block, "_off");
        TextureMapping textureMap = TextureMapping.singleSlot(
                        ModTextureKey.LOG, TextureMapping.getBlockTexture(block, "_log"))
                .put(TextureSlot.FIRE, getMCBlockId("minecraft:block/campfire_fire"))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(block, "_log"))
                .put(TextureSlot.LIT_LOG, TextureMapping.getBlockTexture(block, "_log_lit"));
        TextureMapping textureMap2 = TextureMapping.singleSlot(
                        ModTextureKey.LOG, TextureMapping.getBlockTexture(block, "_log"))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(block, "_log"));
        ResourceLocation identifier2 = ModModel.CAMPFIRE.create(block, textureMap, blockStateModelGenerator.modelOutput);
        ModModel.CAMPFIRE_OFF.create(identifier, textureMap2, blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.createSimpleFlatItemModel(block.asItem());
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator
                .multiVariant(block).with(createBooleanModelDispatch(BlockStateProperties.LIT, identifier2, identifier))
                .with(createHorizontalFacingDispatchAlt()));

    }

    public final void createSoulCampfire(BlockModelGenerators blockStateModelGenerator, Block block, Block block2) {
        ResourceLocation identifier = ModelLocationUtils.getModelLocation(block, "_off");
        TextureMapping textureMap = TextureMapping.singleSlot(
                        ModTextureKey.LOG, TextureMapping.getBlockTexture(block2, "_log"))
                .put(TextureSlot.FIRE, getMCBlockId("minecraft:block/soul_campfire_fire"))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(block2, "_log"))
                .put(TextureSlot.LIT_LOG, TextureMapping.getBlockTexture(block, "_log_lit"));
        TextureMapping textureMap2 = TextureMapping.singleSlot(
                        ModTextureKey.LOG, TextureMapping.getBlockTexture(block2, "_log"))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(block2, "_log"));
        ResourceLocation identifier2 = ModModel.CAMPFIRE.create(block, textureMap, blockStateModelGenerator.modelOutput);
        ModModel.CAMPFIRE_OFF.create(identifier, textureMap2, blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.createSimpleFlatItemModel(block.asItem());
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator
                .multiVariant(block).with(createBooleanModelDispatch(BlockStateProperties.LIT, identifier2, identifier))
                .with(createHorizontalFacingDispatchAlt()));
    }

    public final void createRedstoneTorch(BlockModelGenerators blockStateModelGenerator, Block block, Block wall) {
        TextureMapping textureMap = TextureMapping.torch(block);
        TextureMapping textureMap2 = TextureMapping.torch(TextureMapping.getBlockTexture(block, "_off"));
        ResourceLocation identifier = ModelTemplates.TORCH.create(block, textureMap, blockStateModelGenerator.modelOutput);
        ResourceLocation identifier2 = ModelTemplates.TORCH.createWithSuffix(block, "_off", textureMap2, blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(block).with(createBooleanModelDispatch(BlockStateProperties.LIT, identifier, identifier2)));
        ResourceLocation identifier3 = ModelTemplates.WALL_TORCH.create(wall, textureMap, blockStateModelGenerator.modelOutput);
        ResourceLocation identifier4 = ModelTemplates.WALL_TORCH.createWithSuffix(wall, "_off", textureMap2, blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(wall).with(createBooleanModelDispatch(BlockStateProperties.LIT, identifier3, identifier4)).with(createTorchHorizontalDispatch()));
        blockStateModelGenerator.createSimpleFlatItemModel(block);
        blockStateModelGenerator.skipAutoItemBlock(wall);
    }

    public final void createBowItem(ItemModelGenerators itemModelGenerator, Item bow) {
        ResourceLocation identifier = ModelLocationUtils.getModelLocation(bow);
        ModelTemplate bowModel = new ModelTemplate(Optional.of(identifier), Optional.empty(), TextureSlot.LAYER0);
        ResourceLocation identifier0 = ModelLocationUtils.getModelLocation(bow, "_pulling_0");
        ResourceLocation identifier1 = ModelLocationUtils.getModelLocation(bow, "_pulling_1");
        ResourceLocation identifier2 = ModelLocationUtils.getModelLocation(bow, "_pulling_2");
        TextureMapping textureMap = TextureMapping.singleSlot(TextureSlot.LAYER0, TextureMapping.getItemTexture(bow, "_pulling_0"));
        TextureMapping textureMap1 = TextureMapping.singleSlot(TextureSlot.LAYER0, TextureMapping.getItemTexture(bow, "_pulling_1"));
        TextureMapping textureMap2 = TextureMapping.singleSlot(TextureSlot.LAYER0, TextureMapping.getItemTexture(bow, "_pulling_2"));
        bowModel.create(identifier0, textureMap, itemModelGenerator.output);
        bowModel.create(identifier1, textureMap1, itemModelGenerator.output);
        bowModel.create(identifier2, textureMap2, itemModelGenerator.output);
    }

    public final void createCrossBowItem(ItemModelGenerators itemModelGenerator, Item bow) {
        ResourceLocation identifier = ModelLocationUtils.getModelLocation(bow);
        ModelTemplate bowModel = new ModelTemplate(Optional.of(identifier), Optional.empty(), TextureSlot.LAYER0);
        ResourceLocation identifiera = ModelLocationUtils.getModelLocation(bow, "_arrow");
        ResourceLocation identifierf = ModelLocationUtils.getModelLocation(bow, "_firework");
        ResourceLocation identifier0 = ModelLocationUtils.getModelLocation(bow, "_pulling_0");
        ResourceLocation identifier1 = ModelLocationUtils.getModelLocation(bow, "_pulling_1");
        ResourceLocation identifier2 = ModelLocationUtils.getModelLocation(bow, "_pulling_2");
        TextureMapping textureMapa = TextureMapping.singleSlot(TextureSlot.LAYER0, TextureMapping.getItemTexture(bow, "_arrow"));
        TextureMapping textureMapf = TextureMapping.singleSlot(TextureSlot.LAYER0, TextureMapping.getItemTexture(bow, "_firework"));
        TextureMapping textureMap0 = TextureMapping.singleSlot(TextureSlot.LAYER0, TextureMapping.getItemTexture(bow, "_pulling_0"));
        TextureMapping textureMap1 = TextureMapping.singleSlot(TextureSlot.LAYER0, TextureMapping.getItemTexture(bow, "_pulling_1"));
        TextureMapping textureMap2 = TextureMapping.singleSlot(TextureSlot.LAYER0, TextureMapping.getItemTexture(bow, "_pulling_2"));
        bowModel.create(identifiera, textureMapa, itemModelGenerator.output);
        bowModel.create(identifierf, textureMapf, itemModelGenerator.output);
        bowModel.create(identifier0, textureMap0, itemModelGenerator.output);
        bowModel.create(identifier1, textureMap1, itemModelGenerator.output);
        bowModel.create(identifier2, textureMap2, itemModelGenerator.output);
    }
}
