package net.xanthian.vsas.datagen;

import com.google.gson.JsonElement;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.blockstates.BlockStateGenerator;
import net.minecraft.data.models.model.DelegatedModel;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;
import net.xanthian.vsas.Initialise;
import net.xanthian.vsas.util.Ids;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

/**
 * Runs the vanilla model generators for this mod's content only. The vanilla ModelProvider insists on
 * generating every block in the game.
 */
public abstract class ModModelProvider implements DataProvider {

    private final PackOutput.PathProvider blockStates;
    private final PackOutput.PathProvider models;

    protected ModModelProvider(PackOutput output) {
        this.blockStates = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "blockstates");
        this.models = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "models");
    }

    protected abstract void generateBlockStateModels(BlockModelGenerators generator);

    protected abstract void generateItemModels(ItemModelGenerators generator);

    @Override
    public CompletableFuture<?> run(CachedOutput cache) {
        Map<Block, BlockStateGenerator> states = new LinkedHashMap<>();
        Map<ResourceLocation, Supplier<JsonElement>> modelJson = new LinkedHashMap<>();
        Set<Item> skippedItems = new HashSet<>();
        BiConsumer<ResourceLocation, Supplier<JsonElement>> modelOutput = (id, json) -> {
            if (modelJson.put(id, json) != null) throw new IllegalStateException("Duplicate model: " + id);
        };

        generateBlockStateModels(new BlockModelGenerators(state -> {
            if (states.put(state.getBlock(), state) != null) throw new IllegalStateException("Duplicate blockstate: " + state.getBlock());
        }, modelOutput, skippedItems::add));
        generateItemModels(new ItemModelGenerators(modelOutput));

        ForgeRegistries.BLOCKS.getEntries().forEach(entry -> {
            if (!entry.getKey().location().getNamespace().equals(Initialise.MOD_ID)) return;
            Block block = entry.getValue();
            if (!states.containsKey(block)) throw new IllegalStateException("Missing blockstate: " + entry.getKey().location());
            // Block items without a model of their own use the block's model.
            Item item = Item.BY_BLOCK.get(block);
            if (item != null && !skippedItems.contains(item)) {
                modelJson.putIfAbsent(ModelLocationUtils.getModelLocation(item), new DelegatedModel(ModelLocationUtils.getModelLocation(block)));
            }
        });

        List<CompletableFuture<?>> saves = new ArrayList<>();
        states.forEach((block, state) -> saves.add(DataProvider.saveStable(cache, state.get(), blockStates.json(Ids.of(block)))));
        modelJson.forEach((id, json) -> saves.add(DataProvider.saveStable(cache, json.get(), models.json(id))));
        return CompletableFuture.allOf(saves.toArray(CompletableFuture[]::new));
    }

    @Override
    public String getName() {
        return "Models: " + Initialise.MOD_ID;
    }
}
