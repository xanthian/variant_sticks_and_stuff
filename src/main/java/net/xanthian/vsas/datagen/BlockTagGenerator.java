package net.xanthian.vsas.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.xanthian.vsas.blocks.*;
import net.xanthian.vsas.util.Ids;

import java.util.concurrent.CompletableFuture;

import static net.xanthian.vsas.Initialise.MOD_ID;

public class BlockTagGenerator extends BlockTagsProvider {
    private static final TagKey<Block> CAMPFIRES = TagKey.create(Registries.BLOCK, Ids.mod("campfires"));
    private static final TagKey<Block> GRINDSTONES = TagKey.create(Registries.BLOCK, Ids.mod("grindstones"));
    private static final TagKey<Block> LADDERS = TagKey.create(Registries.BLOCK, Ids.mod("ladders"));
    private static final TagKey<Block> REDSTONE_TORCHES = TagKey.create(Registries.BLOCK, Ids.mod("redstone_torches"));
    private static final TagKey<Block> SOUL_CAMPFIRES = TagKey.create(Registries.BLOCK, Ids.mod("soul_campfires"));
    private static final TagKey<Block> SOUL_TORCHES = TagKey.create(Registries.BLOCK, Ids.mod("soul_torches"));
    private static final TagKey<Block> TORCHES = TagKey.create(Registries.BLOCK, Ids.mod("torches"));
    private static final TagKey<Block> WALL_SOUL_TORCHES = TagKey.create(Registries.BLOCK, Ids.mod("wall_soul_torches"));
    private static final TagKey<Block> FORGE_JOB_SITE = TagKey.create(Registries.BLOCK, Ids.parse("forge:villager_job_sites"));

    public BlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture, ExistingFileHelper fileHelper) {
        super(output, registriesFuture, MOD_ID, fileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider arg) {

        for (Block block : ActivatorRails.MOD_ACTIVATOR_RAILS.values()) {
            tag(BlockTags.RAILS)
                    .add(block);
        }

        for (Block block : Campfires.MOD_CAMPFIRES.values()) {
            tag(CAMPFIRES)
                    .add(block);
        }

        for (Block block : DetectorRails.MOD_DETECTOR_RAILS.values()) {
            tag(BlockTags.RAILS)
                    .add(block);
        }

        for (Block block : Grindstones.MOD_GRINDSTONES.values()) {
            tag(GRINDSTONES)
                    .add(block);
        }

        for (Block block : Ladders.MOD_LADDERS.values()) {
            tag(LADDERS)
                    .add(block);
        }

        for (Block block : PoweredRails.MOD_POWERED_RAILS.values()) {
            tag(BlockTags.RAILS)
                    .add(block);
        }

        for (Block block : Rails.MOD_RAILS.values()) {
            tag(BlockTags.RAILS)
                    .add(block);
        }

        for (Block block : RedstoneTorches.MOD_REDSTONE_TORCHES.values()) {
            tag(REDSTONE_TORCHES)
                    .add(block);
        }

        for (Block block : SoulCampfires.MOD_SOUL_CAMPFIRES.values()) {
            tag(SOUL_CAMPFIRES)
                    .add(block);
        }

        for (Block block : SoulTorches.MOD_SOUL_TORCHES.values()) {
            tag(SOUL_TORCHES)
                    .add(block);
        }
        for (Block block : SoulTorches.MOD_SOUL_WALL_TORCHES.values()) {
            tag(WALL_SOUL_TORCHES)
                    .add(block);
        }

        for (Block block : Torches.MOD_TORCHES.values()) {
            tag(TORCHES)
                    .add(block);
        }

        tag(BlockTags.MINEABLE_WITH_AXE)
                .addTag(LADDERS)
                .addTag(CAMPFIRES)
                .addTag(SOUL_CAMPFIRES);

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .addTag(GRINDSTONES);

        tag(BlockTags.CAMPFIRES)
                .addTag(CAMPFIRES)
                .addTag(SOUL_CAMPFIRES);

        tag(BlockTags.CLIMBABLE)
                .addTag(LADDERS);

        tag(BlockTags.PIGLIN_REPELLENTS)
                .addTag(SOUL_CAMPFIRES)
                .addTag(SOUL_TORCHES)
                .addTag(WALL_SOUL_TORCHES);

        tag(BlockTags.WALL_POST_OVERRIDE)
                .addTag(REDSTONE_TORCHES)
                .addTag(SOUL_TORCHES)
                .addTag(TORCHES);

        tag(FORGE_JOB_SITE)
                .addTag(GRINDSTONES);
    }
}
