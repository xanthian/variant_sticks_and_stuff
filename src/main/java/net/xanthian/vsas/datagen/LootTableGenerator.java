package net.xanthian.vsas.datagen;

import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraftforge.registries.ForgeRegistries;
import net.xanthian.vsas.Initialise;
import net.xanthian.vsas.blocks.*;
import net.xanthian.vsas.util.Ids;

import java.util.Set;

public class LootTableGenerator extends BlockLootSubProvider {
    public LootTableGenerator() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ForgeRegistries.BLOCKS.getValues().stream()
                .filter(block -> Ids.of(block).getNamespace().equals(Initialise.MOD_ID))
                .toList();
    }

    @Override
    public void generate() {

        for (Block rail : ActivatorRails.MOD_ACTIVATOR_RAILS.values()) {
            dropSelf(rail);
        }

        for (Block campfires : Campfires.MOD_CAMPFIRES.values()) {
            add(campfires, (Block block) -> createSilkTouchDispatchTable(block, this.applyExplosionCondition(block, LootItem.lootTableItem(Items.CHARCOAL).apply(SetItemCountFunction.setCount(ConstantValue.exactly(2.0f))))));
        }

        for (Block rail : DetectorRails.MOD_DETECTOR_RAILS.values()) {
            dropSelf(rail);
        }

        for (Block grindstone : Grindstones.MOD_GRINDSTONES.values()) {
            dropSelf(grindstone);
        }

        for (Block ladder : Ladders.MOD_LADDERS.values()) {
            dropSelf(ladder);
        }

        for (Block lever : Levers.MOD_LEVERS.values()) {
            dropSelf(lever);
        }

        for (Block rail : PoweredRails.MOD_POWERED_RAILS.values()) {
            dropSelf(rail);
        }

        for (Block rail : Rails.MOD_RAILS.values()) {
            dropSelf(rail);
        }

        for (Block redstonetorch : RedstoneTorches.MOD_REDSTONE_TORCHES.values()) {
            dropSelf(redstonetorch);
        }
        for (Block redstonetorch : RedstoneTorches.MOD_REDSTONE_WALL_TORCHES.values()) {
            dropSelf(redstonetorch);
        }

        for (Block campfires : SoulCampfires.MOD_SOUL_CAMPFIRES.values()) {
            add(campfires, (Block block) -> createSilkTouchDispatchTable(block, this.applyExplosionCondition(block, LootItem.lootTableItem(Items.SOUL_SOIL).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0f))))));
        }

        for (Block soultorch : SoulTorches.MOD_SOUL_TORCHES.values()) {
            dropSelf(soultorch);
        }
        for (Block soultorch : SoulTorches.MOD_SOUL_WALL_TORCHES.values()) {
            dropSelf(soultorch);
        }

        for (Block torch : Torches.MOD_TORCHES.values()) {
            dropSelf(torch);
        }
        for (Block torch : Torches.MOD_WALL_TORCHES.values()) {
            dropSelf(torch);
        }
    }
}
