package net.xanthian.vsas.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;
import net.minecraftforge.registries.ForgeRegistries;
import net.xanthian.vsas.Initialise;
import net.xanthian.vsas.blocks.*;
import net.xanthian.vsas.items.*;

import java.util.*;

/** How the mod's items and blocks work with vanilla recipes, dispensers and redstone. */
@GameTestHolder("vsas_test")
@PrefixGameTestTemplate(false)
public class InteractionTests {

    private static final BlockPos CENTRE = new BlockPos(2, 2, 2);

    private static void check(GameTestHelper context, Collection<String> problems) {
        context.assertTrue(problems.isEmpty(), problems.size() + " problems: " + problems);
        context.succeed();
    }

    private static void floor(GameTestHelper context) {
        for (int x = 0; x < 5; x++) for (int y = 1; y < 5; y++) for (int z = 0; z < 5; z++) {
            context.setBlock(new BlockPos(x, y, z), y == 1 ? Blocks.STONE : Blocks.AIR);
        }
    }

    private static List<Item> craft(GameTestHelper context, CraftingContainer grid) {
        var level = context.getLevel();
        return level.getRecipeManager().getRecipesFor(RecipeType.CRAFTING, grid, level).stream()
                .map(r -> r.assemble(grid, level.registryAccess()).getItem()).distinct().toList();
    }

    private static CraftingContainer grid(Item... items) {
        var grid = ForgePortTests.grid();
        for (int i = 0; i < items.length; i++) if (items[i] != null) grid.setItem(i, new ItemStack(items[i]));
        return grid;
    }

    private static void expect(GameTestHelper context, Set<String> problems, Item result, Object with, CraftingContainer grid) {
        var made = craft(context, grid);
        if (!made.equals(List.of(result))) problems.add(result + " with " + with + " makes " + made);
    }

    private static List<Item> with(Item vanilla, Collection<? extends ItemLike> variants) {
        var items = new ArrayList<Item>();
        variants.forEach(v -> items.add(v.asItem()));
        items.add(vanilla);
        return items;
    }

    private static List<Item> sticks() {
        var sticks = with(Items.STICK, Sticks.MOD_STICKS.values());
        sticks.add(TestMod.otherStick);
        return sticks;
    }

    @GameTest(template = "empty")
    public void sticksUncraftAndSwap(GameTestHelper context) {
        var problems = new TreeSet<String>();
        for (Item stick : Sticks.MOD_STICKS.values()) {
            expect(context, problems, Items.STICK, stick, grid(stick));
            for (Item centre : List.of(stick, Items.STICK)) {
                var grid = grid();
                for (int i = 0; i < 9; i++) grid.setItem(i, new ItemStack(i == 4 ? centre : sticks().get(i % 5)));
                expect(context, problems, centre, "8 mixed sticks around it", grid);
            }
        }
        check(context, problems);
    }

    /** Vanilla recipes that take a vanilla item must also take its variants. */
    @GameTest(template = "empty")
    public void vanillaRecipesAcceptVariants(GameTestHelper context) {
        var problems = new TreeSet<String>();
        var level = context.getLevel();
        Item n = Items.IRON_NUGGET, s = Items.STONE, c = Items.COBBLESTONE, g = Items.GLOWSTONE_DUST;
        for (Item torch : with(Items.TORCH, Torches.MOD_TORCHES.values())) {
            expect(context, problems, Items.JACK_O_LANTERN, torch, grid(Items.CARVED_PUMPKIN, null, null, torch));
            expect(context, problems, Items.LANTERN, torch, grid(n, n, n, n, torch, n, n, n, n));
        }
        for (Item torch : with(Items.SOUL_TORCH, SoulTorches.MOD_SOUL_TORCHES.values())) {
            expect(context, problems, Items.SOUL_LANTERN, torch, grid(n, n, n, n, torch, n, n, n, n));
        }
        var redstoneTorches = with(Items.REDSTONE_TORCH, RedstoneTorches.MOD_REDSTONE_TORCHES.values());
        for (Item a : redstoneTorches) for (Item b : redstoneTorches) {
            expect(context, problems, Items.REPEATER, a + " and " + b, grid(a, Items.REDSTONE, b, s, s, s));
            expect(context, problems, Items.COMPARATOR, a + " and " + b, grid(null, a, null, b, Items.QUARTZ, a, s, s, s));
        }
        for (Item bow : with(Items.BOW, Bows.MOD_BOWS.values())) {
            expect(context, problems, Items.DISPENSER, bow, grid(c, c, c, c, bow, c, c, Items.REDSTONE, c));
        }
        for (Item arrow : with(Items.ARROW, Arrows.MOD_ARROWS.values())) {
            expect(context, problems, Items.SPECTRAL_ARROW, arrow, grid(null, g, null, g, arrow, g, null, g, null));
        }
        for (Item a : sticks()) for (Item b : sticks()) {
            expect(context, problems, Items.ITEM_FRAME, a + " and " + b, grid(a, b, a, b, Items.LEATHER, b, a, b, a));
            expect(context, problems, Items.PAINTING, a + " and " + b, grid(a, b, a, b, Items.WHITE_WOOL, b, a, b, a));
            expect(context, problems, Items.ARMOR_STAND, a + " and " + b, grid(a, b, a, null, b, null, a, Items.SMOOTH_STONE_SLAB, b));
        }
        for (Item item : ForgeRegistries.ITEMS.getValues()) {
            if (!ForgeRegistries.ITEMS.getKey(item).getNamespace().equals(Initialise.MOD_ID) || !(item instanceof TieredItem tiered)) continue;
            Item nugget = tiered.getTier() == Tiers.IRON ? Items.IRON_NUGGET : tiered.getTier() == Tiers.GOLD ? Items.GOLD_NUGGET : null;
            if (nugget == null) continue;
            var furnace = new SimpleContainer(new ItemStack(item));
            if (level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, furnace, level).filter(r -> r.getResultItem(level.registryAccess()).is(nugget)).isEmpty()) problems.add(item + " does not smelt");
            if (level.getRecipeManager().getRecipeFor(RecipeType.BLASTING, furnace, level).filter(r -> r.getResultItem(level.registryAccess()).is(nugget)).isEmpty()) problems.add(item + " does not blast");
        }
        check(context, problems);
    }

    /** Items carry the same vanilla and Forge tags as the item they stand in for. */
    @GameTest(template = "empty")
    public void itemTagsMatchVanilla(GameTestHelper context) {
        var problems = new TreeSet<String>();
        for (Item item : ForgeRegistries.ITEMS.getValues()) {
            ResourceLocation id = ForgeRegistries.ITEMS.getKey(item);
            if (!id.getNamespace().equals(Initialise.MOD_ID)) continue;
            ResourceLocation vanilla = VanillaParityTests.vanilla(id);
            var tags = new TreeSet<String>();
            new ItemStack(ForgeRegistries.ITEMS.getValue(vanilla)).getTags().filter(t -> t.location().getNamespace().matches("minecraft|forge")).forEach(t -> tags.add(t.location().toString()));
            new ItemStack(item).getTags().forEach(t -> tags.remove(t.location().toString()));
            if (!tags.isEmpty()) problems.add(id.getPath().replaceAll("/.*", "") + "/" + vanilla.getPath() + " lacks " + tags);
        }
        check(context, problems);
    }

    private static DispenserBlockEntity dispenser(GameTestHelper context, BlockPos pos, ItemStack stack) {
        var level = context.getLevel();
        level.setBlock(pos, Blocks.DISPENSER.defaultBlockState().setValue(DispenserBlock.FACING, Direction.SOUTH), 3);
        var dispenser = (DispenserBlockEntity) level.getBlockEntity(pos);
        dispenser.setItem(0, stack);
        level.getBlockState(pos).tick(level, pos, level.random);
        return dispenser;
    }

    @GameTest(template = "empty", batch = "dispensers")
    public void dispensersShootArrows(GameTestHelper context) throws Exception {
        var problems = new TreeSet<String>();
        var level = context.getLevel();
        var getPickupItem = AbstractArrow.class.getDeclaredMethod("getPickupItem");
        getPickupItem.setAccessible(true);
        for (Item item : with(Items.ARROW, Arrows.MOD_ARROWS.values())) {
            floor(context);
            BlockPos pos = context.absolutePos(new BlockPos(2, 2, 0));
            var dispenser = dispenser(context, pos, new ItemStack(item, 2));
            var area = new AABB(pos).inflate(4);
            var shot = level.getEntitiesOfClass(AbstractArrow.class, area);
            var dropped = level.getEntitiesOfClass(ItemEntity.class, area);
            if (shot.size() != 1 || !dropped.isEmpty() || dispenser.getItem(0).getCount() != 1) problems.add(item + " shot " + shot + " dropped " + dropped);
            for (AbstractArrow arrow : shot) {
                if (!((ItemStack) getPickupItem.invoke(arrow)).is(item)) problems.add(item + " is picked up as something else");
                if (arrow.pickup != AbstractArrow.Pickup.ALLOWED) problems.add(item + " cannot be picked up");
                if (arrow.getDeltaMovement().z <= 0.5) problems.add(item + " is slow: " + arrow.getDeltaMovement());
                var pig = EntityType.PIG.create(level);
                pig.setPos(arrow.getX(), arrow.getY() - 0.4, arrow.getZ() + 1);
                level.addFreshEntity(pig);
                for (int i = 0; i < 5 && !arrow.isRemoved(); i++) arrow.tick();
                if (pig.getHealth() >= pig.getMaxHealth()) problems.add(item + " does not hurt mobs");
                pig.discard();
            }
            shot.forEach(AbstractArrow::discard);
            dropped.forEach(ItemEntity::discard);
            dispenser.clearContent();
        }
        check(context, problems);
    }

    private static Item tipped(Item arrow) {
        return arrow == Items.ARROW ? Items.TIPPED_ARROW : Arrows.MOD_TIPPED_ARROWS.get(arrow);
    }

    private static boolean isPoison(ItemStack stack, Item item) {
        return stack.is(item) && PotionUtils.getPotion(stack) == Potions.POISON;
    }

    @GameTest(template = "empty")
    public void tippedArrowsKeepTheirWood(GameTestHelper context) {
        var problems = new TreeSet<String>();
        var level = context.getLevel();
        var arrows = with(Items.ARROW, Arrows.MOD_ARROWS.values());
        for (Item a : arrows) for (Item b : arrows) {
            var grid = grid(a, b, a, b, Items.LINGERING_POTION, b, a, b, a);
            PotionUtils.setPotion(grid.getItem(4), Potions.POISON);
            var made = level.getRecipeManager().getRecipeFor(RecipeType.CRAFTING, grid, level).map(r -> r.assemble(grid, level.registryAccess())).orElse(ItemStack.EMPTY);
            if (a == b ? !isPoison(made, tipped(a)) || made.getCount() != 8 : !made.isEmpty()) problems.add(a + " and " + b + " make " + made);
        }
        check(context, problems);
    }

    @GameTest(template = "empty", batch = "tipped")
    public void tippedArrowsPoisonAndComeBack(GameTestHelper context) throws Exception {
        var problems = new TreeSet<String>();
        var level = context.getLevel();
        var getPickupItem = AbstractArrow.class.getDeclaredMethod("getPickupItem");
        getPickupItem.setAccessible(true);
        for (Item plain : with(Items.ARROW, Arrows.MOD_ARROWS.values())) for (boolean bow : new boolean[]{true, false}) {
            floor(context);
            Item item = tipped(plain);
            String name = item + (bow ? " from a bow" : " from a dispenser");
            var ammo = PotionUtils.setPotion(new ItemStack(item, 2), Potions.POISON);
            BlockPos pos = context.absolutePos(new BlockPos(2, 2, 0));
            int left;
            if (bow) {
                Player player = context.makeMockPlayer();
                player.setPos(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
                var stack = new ItemStack(Bows.ACACIA_BOW);
                stack.enchant(Enchantments.INFINITY_ARROWS, 1);
                player.setItemInHand(InteractionHand.MAIN_HAND, stack);
                player.getInventory().setItem(9, ammo);
                stack.releaseUsing(level, player, stack.getUseDuration() - 30);
                left = player.getInventory().getItem(9).getCount();
            } else {
                var dispenser = dispenser(context, pos, ammo);
                left = dispenser.getItem(0).getCount();
                dispenser.clearContent();
            }
            var shot = level.getEntitiesOfClass(AbstractArrow.class, new AABB(pos).inflate(5));
            if (shot.size() != 1 || left != 1) problems.add(name + " shot " + shot + ", left " + left);
            for (AbstractArrow arrow : shot) {
                var path = plain == Items.ARROW ? "arrow" : ForgeRegistries.ITEMS.getKey(plain).getPath().replace("arrows/", "");
                if (!ForgeRegistries.ENTITY_TYPES.getKey(arrow.getType()).getPath().equals(path)) problems.add(name + " is a " + arrow.getType());
                if (arrow.pickup != AbstractArrow.Pickup.ALLOWED) problems.add(name + " cannot be picked up");
                if (!isPoison((ItemStack) getPickupItem.invoke(arrow), item)) problems.add(name + " is picked up as " + getPickupItem.invoke(arrow));
                var reloaded = (AbstractArrow) arrow.getType().create(level);
                reloaded.load(arrow.saveWithoutId(new net.minecraft.nbt.CompoundTag()));
                if (!isPoison((ItemStack) getPickupItem.invoke(reloaded), item)) problems.add(name + " is lost on reload");
                var pig = EntityType.PIG.create(level);
                pig.setPos(arrow.getX(), arrow.getY() - 0.4, arrow.getZ() + 1);
                level.addFreshEntity(pig);
                for (int i = 0; i < 5 && !arrow.isRemoved(); i++) arrow.tick();
                if (!pig.hasEffect(MobEffects.POISON)) problems.add(name + " does not poison");
                pig.discard();
                arrow.discard();
            }
        }
        check(context, problems);
    }
    @GameTest(template = "empty", batch = "infinity")
    public void infinityKeepsVariantArrows(GameTestHelper context) {
        var problems = new TreeSet<String>();
        var level = context.getLevel();
        for (Item item : with(Items.ARROW, Arrows.MOD_ARROWS.values())) for (Item bow : List.of(Items.BOW, Bows.ACACIA_BOW)) for (boolean infinity : new boolean[]{true, false}) {
            Player player = context.makeMockPlayer();
            player.setPos(context.absoluteVec(new Vec3(2.5, 2, 2.5)));
            var stack = new ItemStack(bow);
            if (infinity) stack.enchant(Enchantments.INFINITY_ARROWS, 1);
            player.setItemInHand(InteractionHand.MAIN_HAND, stack);
            player.getInventory().setItem(9, new ItemStack(item, 2));
            stack.releaseUsing(level, player, stack.getUseDuration() - 30);
            var shot = level.getEntitiesOfClass(AbstractArrow.class, new AABB(player.blockPosition()).inflate(5), a -> a.getOwner() == player);
            int left = player.getInventory().getItem(9).getCount();
            var pickup = infinity ? AbstractArrow.Pickup.CREATIVE_ONLY : AbstractArrow.Pickup.ALLOWED;
            if (shot.size() != 1 || left != (infinity ? 2 : 1) || shot.get(0).pickup != pickup) problems.add(item + " from " + bow + ", infinity " + infinity + ": shot " + shot.size() + ", left " + left);
            shot.forEach(AbstractArrow::discard);
        }
        check(context, problems);
    }
    @GameTest(template = "empty", batch = "minecarts")
    public void minecartsCanBePlacedOnRails(GameTestHelper context) {
        var problems = new TreeSet<String>();
        var level = context.getLevel();
        floor(context);
        var rails = new ArrayList<>(Rails.MOD_RAILS.values());
        rails.addAll(PoweredRails.MOD_POWERED_RAILS.values());
        rails.addAll(DetectorRails.MOD_DETECTOR_RAILS.values());
        rails.addAll(ActivatorRails.MOD_ACTIVATOR_RAILS.values());
        BlockPos pos = context.absolutePos(CENTRE);
        for (Block rail : rails) {
            level.setBlock(pos, rail.defaultBlockState(), 3);
            for (boolean byHand : new boolean[]{false, true}) {
                if (byHand) {
                    Player player = context.makeMockPlayer();
                    var stack = new ItemStack(Items.MINECART);
                    player.setItemInHand(InteractionHand.MAIN_HAND, stack);
                    stack.useOn(new UseOnContext(level, player, InteractionHand.MAIN_HAND, stack, new BlockHitResult(Vec3.atCenterOf(pos), Direction.UP, pos, false)));
                } else {
                    dispenser(context, pos.north(), new ItemStack(Items.MINECART));
                }
                var carts = level.getEntitiesOfClass(AbstractMinecart.class, new AABB(pos).inflate(1));
                if (carts.size() != 1) problems.add(rail + " got " + carts.size() + " carts, by hand: " + byHand);
                carts.forEach(AbstractMinecart::discard);
            }
        }
        check(context, problems);
    }

    @GameTest(template = "empty", batch = "redstone")
    public void leversAndRedstoneTorches(GameTestHelper context) {
        var problems = new TreeSet<String>();
        var level = context.getLevel();
        BlockPos pos = context.absolutePos(CENTRE);
        for (Block lever : Levers.MOD_LEVERS.values()) {
            floor(context);
            level.setBlock(pos.below(), Blocks.REDSTONE_LAMP.defaultBlockState(), 3);
            level.setBlock(pos, lever.defaultBlockState().setValue(LeverBlock.FACE, AttachFace.FLOOR), 3);
            level.getBlockState(pos).use(level, context.makeMockPlayer(), InteractionHand.MAIN_HAND, new BlockHitResult(Vec3.atCenterOf(pos), Direction.UP, pos, false));
            if (!level.getBlockState(pos.below()).getValue(RedstoneLampBlock.LIT)) problems.add(lever + " does not power");
        }
        for (Block torch : RedstoneTorches.MOD_REDSTONE_TORCHES.values()) {
            floor(context);
            level.setBlock(pos.above(), Blocks.REDSTONE_LAMP.defaultBlockState(), 3);
            level.setBlock(pos, torch.defaultBlockState(), 3);
            if (!level.getBlockState(pos.above()).getValue(RedstoneLampBlock.LIT)) problems.add(torch + " does not power");
            level.setBlock(pos.below(), Blocks.REDSTONE_BLOCK.defaultBlockState(), 3);
            level.getBlockState(pos).tick(level, pos, level.random);
            if (level.getBlockState(pos).getValue(RedstoneTorchBlock.LIT)) problems.add(torch + " does not switch off");
        }
        check(context, problems);
    }

    @GameTest(template = "empty", batch = "placing")
    public void torchesStandAndHang(GameTestHelper context) {
        var problems = new TreeSet<String>();
        var level = context.getLevel();
        var torches = new ArrayList<>(Torches.MOD_TORCHES.values());
        torches.addAll(SoulTorches.MOD_SOUL_TORCHES.values());
        torches.addAll(RedstoneTorches.MOD_REDSTONE_TORCHES.values());
        BlockPos pos = context.absolutePos(CENTRE);
        for (Block torch : torches) {
            var item = (BlockItem) torch.asItem();
            for (boolean wall : new boolean[]{false, true}) {
                floor(context);
                BlockPos target = wall ? pos.north() : pos.below();
                level.setBlock(target, Blocks.STONE.defaultBlockState(), 3);
                Player player = context.makeMockPlayer();
                player.setYRot(180);
                player.setXRot(wall ? 0 : 90);
                item.place(new BlockPlaceContext(player, InteractionHand.MAIN_HAND, new ItemStack(item), new BlockHitResult(Vec3.atCenterOf(target), wall ? Direction.SOUTH : Direction.UP, target, false)));
                BlockState placed = level.getBlockState(pos);
                if (placed.getBlock().asItem() != item || placed.hasProperty(BlockStateProperties.HORIZONTAL_FACING) != wall) problems.add(torch + (wall ? " on a wall" : " on the floor") + " gives " + placed);
            }
        }
        check(context, problems);
    }

    @GameTest(template = "empty", batch = "campfires")
    public void campfiresCookAndLight(GameTestHelper context) {
        var problems = new TreeSet<String>();
        var level = context.getLevel();
        BlockPos pos = context.absolutePos(CENTRE);
        var hit = new BlockHitResult(Vec3.atCenterOf(pos), Direction.UP, pos, false);
        var campfires = new ArrayList<>(Campfires.MOD_CAMPFIRES.values());
        campfires.addAll(SoulCampfires.MOD_SOUL_CAMPFIRES.values());
        for (Block campfire : campfires) {
            floor(context);
            level.setBlock(pos, campfire.defaultBlockState(), 3);
            Player player = context.makeMockPlayer();
            player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.BEEF));
            level.getBlockState(pos).use(level, player, InteractionHand.MAIN_HAND, hit);
            var entity = (CampfireBlockEntity) level.getBlockEntity(pos);
            if (!entity.getItems().get(0).is(Items.BEEF)) problems.add(campfire + " does not take food");
            for (int i = 0; i < 601; i++) CampfireBlockEntity.cookTick(level, pos, level.getBlockState(pos), entity);
            var food = level.getEntitiesOfClass(ItemEntity.class, new AABB(pos).inflate(2));
            if (food.stream().noneMatch(f -> f.getItem().is(Items.COOKED_BEEF))) problems.add(campfire + " does not cook");
            food.forEach(ItemEntity::discard);
            if (!CampfireBlock.isSmokeyPos(level, pos.above())) problems.add(campfire + " does not calm bees");
            var shovel = new ItemStack(Items.IRON_SHOVEL);
            player.setItemInHand(InteractionHand.MAIN_HAND, shovel);
            shovel.useOn(new UseOnContext(level, player, InteractionHand.MAIN_HAND, shovel, hit));
            if (level.getBlockState(pos).getValue(CampfireBlock.LIT)) problems.add(campfire + " cannot be put out with a shovel");
            dispenser(context, pos.north(), new ItemStack(Items.FLINT_AND_STEEL));
            if (!level.getBlockState(pos).getValue(CampfireBlock.LIT)) problems.add(campfire + " cannot be lit by a dispenser");
        }
        check(context, problems);
    }
}
