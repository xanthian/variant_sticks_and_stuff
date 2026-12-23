package net.xanthian.vsas.compat;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.mehvahdjukaar.every_compat.api.EveryCompatAPI;
import net.mehvahdjukaar.every_compat.api.ItemOnlyEntrySet;
import net.mehvahdjukaar.every_compat.api.PaletteStrategies;
import net.mehvahdjukaar.every_compat.api.PaletteStrategy;
import net.mehvahdjukaar.every_compat.api.RenderLayer;
import net.mehvahdjukaar.every_compat.api.SimpleEntrySet;
import net.mehvahdjukaar.every_compat.api.SimpleModule;
import net.mehvahdjukaar.every_compat.api.TextureInfo;
import net.mehvahdjukaar.moonlight.api.resources.ResType;
import net.mehvahdjukaar.moonlight.api.resources.pack.ResourceGenTask;
import net.mehvahdjukaar.moonlight.api.resources.pack.ResourceSink;
import net.mehvahdjukaar.moonlight.api.resources.textures.Palette;
import net.mehvahdjukaar.moonlight.api.resources.textures.PaletteColor;
import net.mehvahdjukaar.moonlight.api.set.wood.VanillaWoodTypes;
import net.mehvahdjukaar.moonlight.api.set.wood.WoodType;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.xanthian.vsas.Initialise;
import net.xanthian.vsas.blocks.*;
import net.xanthian.vsas.blocks.blocktypes.*;
import net.xanthian.vsas.items.Sticks;
import net.xanthian.vsas.util.Ids;
import net.xanthian.vsas.util.ModPOITypes;
import net.xanthian.vsas.util.ModRegistries;
import org.apache.commons.io.IOUtils;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Adds the sticks and wooden blocks for the woods of other mods, modelled on the acacia ones.
 * Only to be loaded when Every Compat is installed.
 */
public class EveryCompatModule extends SimpleModule {

    private final ItemOnlyEntrySet<WoodType, Item> sticks;
    private final SimpleEntrySet<WoodType, Block> ladders;
    private final SimpleEntrySet<WoodType, Block> grindstones;
    private final List<SimpleEntrySet<WoodType, Block>> blockSets = new ArrayList<>();
    private final List<SimpleEntrySet<WoodType, Block>> campfires = new ArrayList<>();

    /**
     * The wood's planks colours, leaving out specks: colours on under 4% of the planks, like Nemora's sparkles.
     * Every Compat spreads every colour across the block, so a few bright specks became big pale streaks. Normal
     * planks have no colour that rare, so they are unchanged.
     */
    private static final PaletteStrategy PLANKS_WITHOUT_SPECKS = PaletteStrategies.registerCached((type, manager) -> {
        var planks = PaletteStrategies.PLANKS_STANDARD.getPaletteAndAnimation(type, manager);
        return PaletteStrategy.PaletteAndAnimation.of(withoutSpecks(planks.palette()), planks.animation());
    });

    /** Copies of the palettes without their specks, keeping at least three colours. */
    private static List<Palette> withoutSpecks(List<Palette> palettes) {
        List<Palette> result = new ArrayList<>(palettes.size());
        for (Palette palette : palettes) {
            Palette copy = palette.copy();
            int total = 0;
            for (PaletteColor color : copy.getValues()) total += color.getOccurrence();
            List<PaletteColor> specks = new ArrayList<>();
            for (PaletteColor color : copy.getValues()) {
                if (color.getOccurrence() * 25 < total) specks.add(color);
            }
            if (copy.size() - specks.size() >= 3) specks.forEach(copy::remove);
            result.add(copy);
        }
        return result;
    }

    public static void register() {
        EveryCompatAPI.registerModule(new EveryCompatModule());
    }

    private EveryCompatModule() {
        super(Initialise.MOD_ID, "vsas");

        // First, as the recipes of the others use them.
        var stickSet = ItemOnlyEntrySet.builder(WoodType.class, "stick", () -> Sticks.ACACIA_STICK, () -> VanillaWoodTypes.ACACIA, wood -> new Item(new Item.Properties()));
        stickSet.addTexture(TextureInfo.of(modRes("item/sticks/acacia_stick")).setPalette(PLANKS_WITHOUT_SPECKS).noAnimation());
        stickSet.addTag(modRes("sticks"), Registries.ITEM);
        stickSet.addTag(Ids.parse("forge:rods/wooden"), Registries.ITEM);
        stickSet.setTabKey(modRes("variant_sticks_and_stuff"));
        stickSet.defaultRecipe();
        this.sticks = this.addEntry(stickSet.build());

        var ladder = block("ladder", () -> Ladders.ACACIA_LADDER, wood -> new VariantLadderBlock());
        texture(ladder, "block/ladders/acacia_ladder", PLANKS_WITHOUT_SPECKS);
        tag(ladder, "ladders");
        this.ladders = this.addBlocks(ladder);

        var lever = block("lever", () -> Levers.ACACIA_LEVER, wood -> new VariantLeverBlock());
        texture(lever, "block/levers/acacia_lever", PLANKS_WITHOUT_SPECKS);
        lever.addTag(modRes("levers"), Registries.ITEM);
        this.addBlocks(lever);

        var grindstone = block("grindstone", () -> Grindstones.ACACIA_GRINDSTONE, wood -> new VariantGrindstoneBlock());
        texture(grindstone, "block/grindstones/acacia_grindstone_pivot", PLANKS_WITHOUT_SPECKS);
        tag(grindstone, "grindstones");
        this.grindstones = this.addBlocks(grindstone);

        torches("torch", () -> Torches.ACACIA_TORCH, () -> Torches.WALL_ACACIA_TORCH, VariantTorchBlock::new, VariantWallTorchBlock::new, "torches");
        torches("soul_torch", () -> SoulTorches.ACACIA_SOUL_TORCH, () -> SoulTorches.WALL_ACACIA_SOUL_TORCH, VariantSoulTorchBlock::new, VariantWallSoulTorchBlock::new, "soul_torches");
        torches("redstone_torch", () -> RedstoneTorches.ACACIA_REDSTONE_TORCH, () -> RedstoneTorches.WALL_ACACIA_REDSTONE_TORCH, VariantRedstoneTorchBlock::new, VariantWallRedstoneTorchBlock::new, "redstone_torches");

        campfire("campfire", () -> Campfires.ACACIA_CAMPFIRE, 1, Blocks.CAMPFIRE, "campfires");
        campfire("soul_campfire", () -> SoulCampfires.ACACIA_SOUL_CAMPFIRE, 2, Blocks.SOUL_CAMPFIRE, "soul_campfires");

        rail("rail", () -> Rails.ACACIA_RAIL, VariantRailBlock::new, "_corner");
        rail("powered_rail", () -> PoweredRails.ACACIA_POWERED_RAIL, VariantPoweredRailBlock::new, "_on");
        rail("detector_rail", () -> DetectorRails.ACACIA_DETECTOR_RAIL, VariantDetectorRailBlock::new, "_on");
        rail("activator_rail", () -> ActivatorRails.ACACIA_ACTIVATOR_RAIL, VariantActivatorRailBlock::new, "_on");
    }

    private void torches(String name, Supplier<Block> standing, Supplier<Block> onWall, Supplier<Block> factory, Supplier<Block> wallFactory, String tag) {
        // The item places both, so it is made after them; the wall torch is looked up by then.
        var wallSet = SimpleEntrySet.builder(WoodType.class, name, "wall", onWall, () -> VanillaWoodTypes.ACACIA, wood -> wallFactory.get());
        wallSet.noItem();
        wallSet.noTab();
        wallSet.setRenderType(RenderLayer.CUTOUT);
        if (name.equals("soul_torch")) wallSet.addTag(modRes("wall_soul_torches"), Registries.BLOCK);
        var walls = this.addBlocks(wallSet);

        var set = block(name, standing, wood -> factory.get());
        set.addCustomItem((wood, block, properties) -> new StandingAndWallBlockItem(block, walls.blocks.get(wood), properties, Direction.DOWN));
        texture(set, "block/torches/acacia_" + name, PLANKS_WITHOUT_SPECKS);
        if (name.equals("redstone_torch")) texture(set, "block/torches/acacia_redstone_torch_off", PLANKS_WITHOUT_SPECKS);
        tag(set, tag);
        this.addBlocks(set);
    }

    private void campfire(String name, Supplier<Block> base, int fireDamage, Block vanilla, String tag) {
        var set = block(name, base, wood -> new VariantCampfireBlock(fireDamage, BlockBehaviour.Properties.copy(vanilla)));
        texture(set, "block/campfires/acacia_campfire_log", PLANKS_WITHOUT_SPECKS);
        texture(set, "block/campfires/acacia_" + name + "_log_lit", PLANKS_WITHOUT_SPECKS);
        texture(set, "item/campfires/acacia_" + name, PLANKS_WITHOUT_SPECKS);
        tag(set, tag);
        set.noDrops();
        this.campfires.add(this.addBlocks(set));
    }

    private void rail(String name, Supplier<Block> base, Supplier<Block> factory, String secondTexture) {
        var set = block(name, base, wood -> factory.get());
        texture(set, "block/rails/acacia_" + name, PLANKS_WITHOUT_SPECKS);
        texture(set, "block/rails/acacia_" + name + secondTexture, PLANKS_WITHOUT_SPECKS);
        set.addTag(BlockTags.RAILS, Registries.BLOCK);
        set.addTag(ItemTags.RAILS, Registries.ITEM);
        this.addBlocks(set);
    }

    private SimpleEntrySet.Builder<WoodType, Block> block(String name, Supplier<Block> base, Function<WoodType, Block> factory) {
        var set = SimpleEntrySet.builder(WoodType.class, name, base, () -> VanillaWoodTypes.ACACIA, factory);
        set.setTabKey(modRes("variant_sticks_and_stuff"));
        set.setRenderType(RenderLayer.CUTOUT);
        // Every Compat's own block items are all fuel.
        set.addCustomItem((wood, block, properties) -> new BlockItem(block, properties));
        set.defaultRecipe();
        return set;
    }

    private SimpleEntrySet<WoodType, Block> addBlocks(SimpleEntrySet.Builder<WoodType, Block> builder) {
        var set = this.addEntry(builder.build());
        this.blockSets.add(set);
        return set;
    }

    private void tag(SimpleEntrySet.Builder<WoodType, Block> set, String name) {
        set.addTag(modRes(name), Registries.BLOCK);
        set.addTag(modRes(name), Registries.ITEM);
    }

    /**
     * The mask covers what is not wood, such as flames and iron. Animated planks are not copied: Every Compat leaves
     * some of their frames unrecoloured, so the blocks flash between woods. A texture's own animation, like the
     * campfire embers, stays.
     */
    private void texture(SimpleEntrySet.Builder<WoodType, Block> set, String path, PaletteStrategy palette) {
        set.addTexture(TextureInfo.of(modRes(path), modRes("mask/" + path)).setPalette(palette).noAnimation());
    }

    // Every Compat keeps the folder of our ids ("ladders/acacia_ladder") in its file names but not in its block and item
    // ids, so the game does not find what belongs to an id. These are written again where it looks.

    @Override
    public void addDynamicClientResources(Consumer<ResourceGenTask> executor) {
        super.addDynamicClientResources(executor);
        executor.accept(this::writeClientFiles);
    }

    @Override
    public void addDynamicServerResources(Consumer<ResourceGenTask> executor) {
        super.addDynamicServerResources(executor);
        executor.accept(this::writeLootTables);
    }

    private void writeClientFiles(ResourceManager manager, ResourceSink sink) {
        this.sticks.items.forEach((wood, stick) -> {
            JsonObject textures = new JsonObject();
            textures.addProperty("layer0", inFolder(Ids.of(stick), "sticks").withPrefix("item/").toString());
            JsonObject model = new JsonObject();
            model.addProperty("parent", "minecraft:item/handheld");
            model.add("textures", textures);
            sink.addItemModel(Ids.of(stick), model);
        });
        for (var set : this.blockSets) {
            ResourceLocation base = Ids.of(set.getBaseBlock());
            String folder = base.getPath().substring(0, base.getPath().indexOf('/'));
            String states = read(manager, base.withPath(path -> "blockstates/" + path + ".json"));
            set.blocks.forEach((wood, block) -> {
                ResourceLocation id = Ids.of(block);
                String models = inFolder(id, folder).withPrefix("block/").toString();
                models = models.substring(0, models.lastIndexOf('/') + 1);
                sink.addBlockState(id, JsonParser.parseString(states
                        .replace(Initialise.MOD_ID + ":block/" + folder + "/", models)
                        .replace("acacia_", wood.getTypeName() + "_")));
            });
            set.items.forEach((wood, item) -> {
                JsonObject model = new JsonObject();
                model.addProperty("parent", inFolder(Ids.of(item), folder).withPrefix("item/").toString());
                sink.addItemModel(Ids.of(item), model);
            });
        }
        // The burning logs are animated, but the animation that Every Compat writes shows all frames at once.
        for (var set : this.campfires) {
            ResourceLocation base = Ids.of(set.getBaseBlock());
            byte[] animation = read(manager, base.withPath(path -> "textures/block/" + path + "_log_lit.png.mcmeta")).getBytes(StandardCharsets.UTF_8);
            set.blocks.values().forEach(block -> sink.addBytes(inFolder(Ids.of(block), "campfires").withSuffix("_log_lit"), animation, ResType.BLOCK_MCMETA));
        }
    }

    /** Only the campfires need this, as the others drop themselves. */
    private void writeLootTables(ResourceManager manager, ResourceSink sink) {
        for (var set : this.campfires) {
            ResourceLocation base = Ids.of(set.getBaseBlock());
            String table = read(manager, base.withPath(path -> "loot_tables/blocks/" + path + ".json"));
            set.blocks.forEach((wood, block) -> {
                ResourceLocation id = Ids.of(block);
                String json = table.replace(base.toString(), id.toString());
                sink.addBytes(id, json.getBytes(StandardCharsets.UTF_8), ResType.BLOCK_LOOT_TABLES);
            });
        }
    }

    /** "vsas/mod/wood_ladder" to "vsas/mod/ladders/wood_ladder" */
    private static ResourceLocation inFolder(ResourceLocation id, String folder) {
        int name = id.getPath().lastIndexOf('/') + 1;
        return id.withPath(id.getPath().substring(0, name) + folder + "/" + id.getPath().substring(name));
    }

    private static String read(ResourceManager manager, ResourceLocation file) {
        try (var reader = manager.openAsReader(file)) {
            return IOUtils.toString(reader);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public void onModSetup() {
        super.onModSetup();
        this.sticks.items.values().forEach(stick -> ModRegistries.add(stick, 100));
        this.ladders.blocks.values().forEach(ladder -> ModRegistries.add(ladder, 300));
        ModPOITypes.OTHER_GRINDSTONES.addAll(this.grindstones.blocks.values());
        ModPOITypes.init();
    }
}
