package net.xanthian.vsas;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.xanthian.vsas.datagen.*;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@Mod.EventBusSubscriber(modid = Initialise.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGenerator {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        net.minecraft.data.DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookup = event.getLookupProvider();
        ExistingFileHelper fileHelper = event.getExistingFileHelper();

        generator.addProvider(event.includeServer(), new LootTableProvider(output, Set.of(),
                List.of(new LootTableProvider.SubProviderEntry(LootTableGenerator::new, LootContextParamSets.BLOCK))));
        generator.addProvider(event.includeServer(), new RecipeGenerator(output));
        BlockTagGenerator blockTags = generator.addProvider(event.includeServer(), new BlockTagGenerator(output, lookup, fileHelper));
        generator.addProvider(event.includeServer(), new EntityTypeTagGenerator(output, lookup, fileHelper));
        generator.addProvider(event.includeServer(), new ItemTagGenerator(output, lookup, blockTags.contentsGetter(), fileHelper));
        generator.addProvider(event.includeClient(), new ModelGenerator(output));
        generator.addProvider(event.includeClient(), new LangFileGenerator(output));
    }
}
