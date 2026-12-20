package net.xanthian.vsas.gametest;

import com.google.gson.JsonParser;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.GlowItemFrame;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;
import net.minecraftforge.registries.ForgeRegistries;
import net.xanthian.vsas.items.ItemFrames;
import net.xanthian.vsas.items.Sticks;
import net.xanthian.vsas.items.itemtypes.VariantItemFrameItem;
import net.xanthian.vsas.util.Ids;

import java.util.*;

@GameTestHolder("vsas_test")
@PrefixGameTestTemplate(false)
public class ItemFrameTests {

    private static void check(GameTestHelper context, Collection<String> problems) {
        context.assertTrue(problems.isEmpty(), problems.size() + " problems: " + problems);
        context.succeed();
    }

    private static String name(Item item) {
        String path = ForgeRegistries.ITEMS.getKey(item).getPath();
        return path.substring(path.lastIndexOf('/') + 1);
    }

    private static List<String> craft(GameTestHelper context, CraftingContainer grid) {
        var level = context.getLevel();
        return level.getRecipeManager().getRecipesFor(RecipeType.CRAFTING, grid, level).stream().map(r -> name(r.assemble(grid, level.registryAccess()).getItem())).toList();
    }

    /** Each wood makes its own frame, birch makes the vanilla one, and mixed sticks make nothing. */
    @GameTest(template = "empty")
    public void itemFrameRecipes(GameTestHelper context) {
        var problems = new TreeSet<String>();
        var sticks = new ArrayList<>(Sticks.MOD_STICKS.values());
        sticks.add(Items.STICK);
        for (Item a : sticks) for (Item b : sticks) {
            var grid = ForgePortTests.grid();
            for (int i = 0; i < 9; i++) grid.setItem(i, new ItemStack(i == 4 ? Items.LEATHER : i % 2 == 0 ? a : b));
            String wood = a == Items.STICK ? "oak" : name(a).replace("_stick", "");
            List<String> expected = a != b ? List.of() : List.of(wood.equals("birch") ? "item_frame" : wood + "_item_frame");
            if (!craft(context, grid).equals(expected)) problems.add(a + " and " + b + " make " + craft(context, grid));
        }
        for (Item frame : frames(false)) {
            var grid = ForgePortTests.grid();
            grid.setItem(0, new ItemStack(frame));
            grid.setItem(1, new ItemStack(Items.GLOW_INK_SAC));
            if (!craft(context, grid).equals(List.of(name(frame).replace("item_frame", "glow_item_frame")))) problems.add(frame + " with glow ink makes " + craft(context, grid));
        }
        check(context, problems);
    }

    /** Quark is not normally here to test with, so this swaps the result and tries the rest of the recipe. */
    @GameTest(template = "empty")
    public void quarkGlassFrameRecipe(GameTestHelper context) throws Exception {
        var problems = new TreeSet<String>();
        var level = context.getLevel();
        var id = Ids.parse("vsas:compat/quark/glass_item_frame");
        if (level.getRecipeManager().byKey(id).isPresent() != ModList.get().isLoaded("quark")) problems.add("must load only with Quark");
        try (var reader = level.getServer().getResourceManager().openAsReader(Ids.parse("vsas:recipes/compat/quark/glass_item_frame.json"))) {
            var json = JsonParser.parseReader(reader).getAsJsonObject();
            json.getAsJsonObject("result").addProperty("item", "minecraft:glass");
            var recipe = RecipeSerializer.SHAPED_RECIPE.fromJson(id, json);
            for (Item frame : frames(false)) {
                var grid = ForgePortTests.grid();
                for (int i = 0; i < 9; i++) grid.setItem(i, new ItemStack(i == 4 ? frame : Items.GLASS_PANE));
                // The vanilla frame already has Quark's own recipe.
                if (recipe.matches(grid, level) != (frame != Items.ITEM_FRAME)) problems.add(frame + " matches: " + recipe.matches(grid, level));
            }
        }
        check(context, problems);
    }
    private static List<Item> frames(boolean glowing) {
        var frames = new ArrayList<>((glowing ? ItemFrames.MOD_GLOW_ITEM_FRAMES : ItemFrames.MOD_ITEM_FRAMES).values());
        frames.add(glowing ? Items.GLOW_ITEM_FRAME : Items.ITEM_FRAME);
        return frames;
    }

    @GameTest(template = "empty", batch = "itemframes")
    public void itemFramesWork(GameTestHelper context) {
        var problems = new TreeSet<String>();
        var level = context.getLevel();
        for (int x = 0; x < 5; x++) for (int y = 1; y < 5; y++) for (int z = 0; z < 5; z++) context.setBlock(new BlockPos(x, y, z), y == 1 ? Blocks.STONE : Blocks.AIR);
        BlockPos wall = context.absolutePos(new BlockPos(2, 3, 2));
        level.setBlock(wall, Blocks.STONE.defaultBlockState(), 3);
        var area = new AABB(wall).inflate(2);
        for (boolean glowing : new boolean[]{false, true}) for (Item item : frames(glowing)) for (Direction side : Direction.values()) {
            String name = name(item) + " on the " + side + " side";
            Player player = context.makeMockPlayer();
            var stack = new ItemStack(item, 2);
            player.setItemInHand(InteractionHand.MAIN_HAND, stack);
            stack.useOn(new UseOnContext(level, player, InteractionHand.MAIN_HAND, stack, new BlockHitResult(Vec3.atCenterOf(wall), side, wall, false)));
            var placed = level.getEntitiesOfClass(ItemFrame.class, area);
            if (placed.size() != 1 || stack.getCount() != 1) problems.add(name + " placed " + placed.size() + " and left " + stack);
            for (ItemFrame frame : placed) {
                if (!ForgeRegistries.ENTITY_TYPES.getKey(frame.getType()).getPath().equals(name(item)) || frame instanceof GlowItemFrame != glowing) problems.add(name + " is a " + frame.getType());
                if (frame.getDirection() != side || !frame.getPos().equals(wall.relative(side)) || !frame.survives()) problems.add(name + " is at " + frame.getPos() + " facing " + frame.getDirection());
                if (!frame.getPickResult().is(item)) problems.add(name + " is picked as " + frame.getPickResult());

                player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.DIAMOND));
                frame.interact(player, InteractionHand.MAIN_HAND);
                frame.interact(player, InteractionHand.MAIN_HAND);
                if (!frame.getItem().is(Items.DIAMOND) || frame.getRotation() != 1 || frame.getAnalogOutput() != 2) problems.add(name + " holds " + frame.getItem() + " rotated " + frame.getRotation());

                var copy = (ItemFrame) frame.getType().create(level);
                copy.load(frame.saveWithoutId(new CompoundTag()));
                if (copy.getDirection() != side || !copy.getItem().is(Items.DIAMOND) || copy.getRotation() != 1) problems.add(name + " changes on reload");
                var client = (ItemFrame) frame.getType().create(level);
                client.recreateFromPacket((ClientboundAddEntityPacket) frame.getAddEntityPacket());
                if (client.getDirection() != side) problems.add(name + " faces " + client.getDirection() + " on the client");

                frame.hurt(level.damageSources().playerAttack(player), 1);
                if (!frame.isAlive() || !frame.getItem().isEmpty()) problems.add(name + " keeps its item when hit");
                frame.hurt(level.damageSources().playerAttack(player), 1);
                if (frame.isAlive()) problems.add(name + " does not break");
                var drops = level.getEntitiesOfClass(ItemEntity.class, area).stream().map(ItemEntity::getItem).toList();
                if (drops.size() != 2 || drops.stream().noneMatch(d -> d.is(item)) || drops.stream().noneMatch(d -> d.is(Items.DIAMOND))) problems.add(name + " drops " + drops);
                frame.discard();
            }
            level.getEntitiesOfClass(ItemEntity.class, area).forEach(ItemEntity::discard);
        }
        for (boolean glowing : new boolean[]{false, true}) for (Item item : (glowing ? ItemFrames.MOD_GLOW_ITEM_FRAMES : ItemFrames.MOD_ITEM_FRAMES).values()) {
            EntityType<?> type = ((VariantItemFrameItem) item).getEntityType(), vanilla = glowing ? EntityType.GLOW_ITEM_FRAME : EntityType.ITEM_FRAME;
            vanilla.getTags().filter(tag -> !type.is(tag)).forEach(tag -> problems.add(name(item) + " lacks " + tag.location()));
            if (type.clientTrackingRange() != vanilla.clientTrackingRange() || type.updateInterval() != vanilla.updateInterval() || !type.getDimensions().toString().equals(vanilla.getDimensions().toString())) problems.add(name(item) + " has the wrong size or tracking");
        }
        check(context, problems);
    }
}
