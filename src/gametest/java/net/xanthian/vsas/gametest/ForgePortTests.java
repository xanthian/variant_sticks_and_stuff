package net.xanthian.vsas.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.entity.vehicle.Minecart;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.GrindstoneMenu;
import net.minecraft.world.inventory.TransientCraftingContainer;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.RailShape;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.ToolActions;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;
import net.minecraftforge.registries.ForgeRegistries;
import net.xanthian.vsas.Initialise;
import net.xanthian.vsas.blocks.*;
import net.xanthian.vsas.items.*;

import java.util.*;

@GameTestHolder("vsas_test")
@PrefixGameTestTemplate(false)
public class ForgePortTests {

    static TransientCraftingContainer grid() {
        return new TransientCraftingContainer(new AbstractContainerMenu(null, -1) {
            @Override
            public ItemStack quickMoveStack(Player player, int slot) {
                return ItemStack.EMPTY;
            }

            @Override
            public boolean stillValid(Player player) {
                return true;
            }
        }, 3, 3);
    }

    private static boolean ours(Item item) {
        return ForgeRegistries.ITEMS.getKey(item).getNamespace().equals(Initialise.MOD_ID);
    }

    /** Forge's vanilla recipes accept any stick in forge:rods/wooden, which must not shadow the variant recipes. */
    @GameTest(template = "empty")
    public void recipesAreUnambiguous(GameTestHelper context) {
        var level = context.getLevel();
        List<String> problems = new ArrayList<>();
        int checked = 0;
        for (var recipe : level.getRecipeManager().getAllRecipesFor(RecipeType.CRAFTING)) {
            if (!(recipe instanceof ShapedRecipe shaped)) continue;
            boolean usesOurs = ours(recipe.getResultItem(level.registryAccess()).getItem())
                    || recipe.getIngredients().stream().anyMatch(i -> Arrays.stream(i.getItems()).anyMatch(s -> ours(s.getItem())));
            if (!usesOurs) continue;
            checked++;
            var grid = grid();
            for (int y = 0; y < shaped.getHeight(); y++) {
                for (int x = 0; x < shaped.getWidth(); x++) {
                    var options = shaped.getIngredients().get(y * shaped.getWidth() + x).getItems();
                    if (options.length > 0) grid.setItem(y * 3 + x, options[0].copy());
                }
            }
            var results = new TreeSet<String>();
            for (var match : level.getRecipeManager().getRecipesFor(RecipeType.CRAFTING, grid, level)) {
                results.add(ForgeRegistries.ITEMS.getKey(match.getResultItem(level.registryAccess()).getItem()) + " (" + match.getId() + ")");
            }
            if (results.stream().map(s -> s.substring(0, s.indexOf(' '))).distinct().count() != 1) problems.add(recipe.getId() + " -> " + results);
        }
        context.assertTrue(checked > 400, "Only checked " + checked + " recipes");
        context.assertTrue(problems.isEmpty(), problems.size() + " ambiguous: " + problems);
        context.succeed();
    }

    @GameTest(template = "empty")
    public void everyVariantItemHasARecipe(GameTestHelper context) {
        var level = context.getLevel();
        Set<Item> craftable = new HashSet<>();
        level.getRecipeManager().getRecipes().forEach(r -> craftable.add(r.getResultItem(level.registryAccess()).getItem()));
        var missing = ForgeRegistries.ITEMS.getValues().stream().filter(i -> ours(i) && !craftable.contains(i) && !Arrows.MOD_TIPPED_ARROWS.containsValue(i)).map(ForgeRegistries.ITEMS::getKey).toList();
        context.assertTrue(missing.isEmpty(), "No recipe for " + missing);
        context.succeed();
    }

    @GameTest(template = "empty")
    public void everyBlockDropsSomething(GameTestHelper context) {
        var level = context.getLevel();
        for (Block block : ForgeRegistries.BLOCKS.getValues()) {
            if (!ForgeRegistries.BLOCKS.getKey(block).getNamespace().equals(Initialise.MOD_ID)) continue;
            var drops = Block.getDrops(block.defaultBlockState(), level, context.absolutePos(BlockPos.ZERO), null);
            context.assertTrue(!drops.isEmpty(), "No drops from " + block);
            context.assertTrue(block.asItem() != Items.AIR, "No item for " + block);
        }
        context.succeed();
    }

    @GameTest(template = "empty")
    public void railTypes(GameTestHelper context) {
        PoweredRails.MOD_POWERED_RAILS.values().forEach(b -> context.assertTrue(!((PoweredRailBlock) b).isActivatorRail(), b + " should be a powered rail"));
        ActivatorRails.MOD_ACTIVATOR_RAILS.values().forEach(b -> context.assertTrue(((PoweredRailBlock) b).isActivatorRail(), b + " should be an activator rail"));
        for (Block b : PoweredRails.MOD_POWERED_RAILS.values()) context.assertTrue(b.defaultBlockState().is(BlockTags.RAILS), b + " untagged");
        context.succeed();
    }

    /** Mixed vanilla and variant rails must carry power along the line, and a variant rail must push a minecart. */
    @GameTest(template = "empty")
    public void mixedPoweredRailsPushMinecarts(GameTestHelper context) {
        Block[] line = {PoweredRails.ACACIA_POWERED_RAIL, Blocks.POWERED_RAIL, PoweredRails.WARPED_POWERED_RAIL, PoweredRails.BIRCH_POWERED_RAIL};
        var level = context.getLevel();
        BlockPos start = context.absolutePos(new BlockPos(1, 2, 1));
        for (int i = 0; i < line.length; i++) level.setBlock(start.south(i).below(), Blocks.STONE.defaultBlockState(), 3);
        for (int i = 0; i < line.length; i++) level.setBlock(start.south(i), line[i].defaultBlockState().setValue(PoweredRailBlock.SHAPE, RailShape.NORTH_SOUTH), 3);
        level.setBlock(start.below(), Blocks.REDSTONE_BLOCK.defaultBlockState(), 3);
        context.runAfterDelay(2, () -> {
            for (int i = 0; i < line.length; i++) {
                BlockState state = level.getBlockState(start.south(i));
                context.assertTrue(state.is(line[i]) && state.getValue(PoweredRailBlock.POWERED), "Rail " + i + " is not powered: " + state);
            }
            AbstractMinecart cart = new Minecart(level, start.getX() + 0.5, start.getY() + 0.1, start.getZ() + 0.5);
            cart.setDeltaMovement(new Vec3(0, 0, 0.05));
            level.addFreshEntity(cart);
            cart.tick();
            cart.tick();
            double speed = cart.getDeltaMovement().horizontalDistance();
            cart.discard();
            context.assertTrue(speed > 0.06, "Cart was not accelerated: " + speed);
            context.succeed();
        });
    }

    @GameTest(template = "empty")
    public void campfiresKeepTheirBlockEntity(GameTestHelper context) {
        var level = context.getLevel();
        BlockPos pos = context.absolutePos(new BlockPos(1, 2, 1));
        var blocks = new ArrayList<>(Campfires.MOD_CAMPFIRES.values());
        blocks.addAll(SoulCampfires.MOD_SOUL_CAMPFIRES.values());
        for (Block block : blocks) {
            level.setBlock(pos, block.defaultBlockState(), 3);
            context.assertTrue(level.getBlockEntity(pos) instanceof CampfireBlockEntity fire && fire.getType().isValid(block.defaultBlockState()), "No campfire entity for " + block);
            level.removeBlock(pos, false);
        }
        context.succeed();
    }

    @GameTest(template = "empty")
    public void grindstonesWork(GameTestHelper context) {
        var level = context.getLevel();
        BlockPos pos = context.absolutePos(new BlockPos(1, 2, 1));
        Player player = context.makeMockPlayer();
        for (Block block : Grindstones.MOD_GRINDSTONES.values()) {
            for (BlockState state : block.getStateDefinition().getPossibleStates()) {
                context.assertTrue(PoiTypes.forState(state).map(h -> h.is(PoiTypes.WEAPONSMITH)).orElse(false), "Not a weaponsmith job site: " + state);
            }
            level.setBlock(pos, block.defaultBlockState(), 3);
            context.assertTrue(new GrindstoneMenu(0, player.getInventory(), ContainerLevelAccess.create(level, pos)).stillValid(player), "Menu closes for " + block);
        }
        context.succeed();
    }

    @GameTest(template = "empty")
    public void arrowsAndRods(GameTestHelper context) {
        var level = context.getLevel();
        LivingEntity shooter = context.makeMockPlayer();
        Set<EntityType<?>> types = new HashSet<>();
        for (Item item : Arrows.MOD_ARROWS.values()) {
            AbstractArrow arrow = ((ArrowItem) item).createArrow(level, new ItemStack(item), shooter);
            types.add(arrow.getType());
            context.assertTrue(level.addFreshEntity(arrow), "Cannot spawn " + item);
            arrow.discard();
        }
        context.assertTrue(types.size() == 10, "Arrow types: " + types);
        FishingRods.MOD_FISHING_RODS.values().forEach(i -> context.assertTrue(new ItemStack(i).canPerformAction(ToolActions.FISHING_ROD_CAST), i + " cannot hold a bobber"));
        context.succeed();
    }

    @GameTest(template = "empty")
    public void sticksSteerMounts(GameTestHelper context) {
        Player player = context.makeMockPlayer();
        var pig = context.spawn(EntityType.PIG, new BlockPos(1, 2, 1));
        pig.equipSaddle(null);
        player.startRiding(pig, true);
        player.getInventory().setItem(player.getInventory().selected, new ItemStack(OnAStick.ACACIA_CARROT_ON_A_STICK));
        context.assertTrue(pig.getControllingPassenger() == player, "Variant carrot does not steer pigs");
        player.stopRiding();
        pig.discard();
        var strider = context.spawn(EntityType.STRIDER, new BlockPos(1, 2, 1));
        strider.equipSaddle(null);
        player.startRiding(strider, true);
        context.assertTrue(strider.getControllingPassenger() == null, "Carrot must not steer striders");
        player.getInventory().setItem(player.getInventory().selected, new ItemStack(OnAStick.ACACIA_WARPED_FUNGUS_ON_A_STICK));
        context.assertTrue(strider.getControllingPassenger() == player, "Variant fungus does not steer striders");
        player.stopRiding();
        strider.discard();
        context.succeed();
    }

    @GameTest(template = "empty")
    public void fuelsTagsAndTrades(GameTestHelper context) {
        Map<Item, Integer> fuels = Map.of(Sticks.ACACIA_STICK, 100, Axes.ACACIA_WOODEN_AXE, 200, Bows.ACACIA_BOW, 300, Ladders.ACACIA_LADDER.asItem(), 300);
        fuels.forEach((item, time) -> context.assertTrue(ForgeHooks.getBurnTime(new ItemStack(item), RecipeType.SMELTING) == time, "Burn time of " + item));
        Sticks.MOD_STICKS.values().forEach(i -> context.assertTrue(new ItemStack(i).is(Tags.Items.RODS_WOODEN), i + " missing from forge:rods/wooden"));
        Map<VillagerProfession, int[]> expected = Map.of(VillagerProfession.FLETCHER, new int[]{1, 20}, VillagerProfession.TOOLSMITH, new int[]{1, 40}, VillagerProfession.WEAPONSMITH, new int[]{1, 10});
        var trader = context.spawn(EntityType.VILLAGER, new BlockPos(1, 2, 1));
        expected.forEach((profession, e) -> {
            long count = Arrays.stream(net.minecraft.world.entity.npc.VillagerTrades.TRADES.get(profession).get(e[0]))
                    .map(t -> t.getOffer(trader, RandomSource.create(0))).filter(Objects::nonNull)
                    .filter(o -> ours(o.getResult().getItem()) || ours(o.getBaseCostA().getItem())).count();
            context.assertTrue(count == e[1], profession + " has " + count + " variant trades");
        });
        trader.discard();
        context.succeed();
    }

    @GameTest(template = "empty")
    public void lootTablesGiveVariantSticks(GameTestHelper context) {
        var level = context.getLevel();
        Map<String, Item> leaves = Map.of("acacia", Sticks.ACACIA_STICK, "birch", Sticks.BIRCH_STICK, "cherry", Sticks.CHERRY_STICK,
                "dark_oak", Sticks.DARK_OAK_STICK, "jungle", Sticks.JUNGLE_STICK, "mangrove", Sticks.MANGROVE_STICK, "spruce", Sticks.SPRUCE_STICK);
        leaves.forEach((wood, stick) -> {
            BlockState state = BuiltInRegistries.BLOCK.get(ResourceLocation.tryParse(wood + "_leaves")).defaultBlockState();
            boolean found = false;
            for (int i = 0; i < 2000 && !found; i++) {
                found = Block.getDrops(state, level, BlockPos.ZERO, null).stream().anyMatch(s -> s.is(stick));
            }
            context.assertTrue(found, wood + " leaves never drop their stick");
        });
        var params = new LootParams.Builder(level).withParameter(LootContextParams.ORIGIN, Vec3.ZERO).create(LootContextParamSets.CHEST);
        for (String chest : List.of("cartographer", "fletcher", "toolsmith")) {
            var table = level.getServer().getLootData().getLootTable(ResourceLocation.tryParse("chests/village/village_" + chest));
            Set<Item> seen = new HashSet<>();
            for (int i = 0; i < 200; i++) table.getRandomItems(params, s -> seen.add(s.getItem()));
            context.assertTrue(seen.containsAll(Sticks.MOD_STICKS.values()), chest + " chest is missing sticks");
        }
        context.succeed();
    }
}
