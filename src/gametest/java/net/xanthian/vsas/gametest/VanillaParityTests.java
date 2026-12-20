package net.xanthian.vsas.gametest;

import com.mojang.authlib.GameProfile;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.vehicle.Minecart;
import net.minecraft.world.entity.vehicle.MinecartTNT;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SmithingTransformRecipe;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.RailShape;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;
import net.minecraftforge.registries.ForgeRegistries;
import net.xanthian.vsas.Initialise;
import net.xanthian.vsas.blocks.*;
import net.xanthian.vsas.items.*;
import net.xanthian.vsas.util.ModItemGroup;

import java.util.*;
import java.util.stream.Collectors;

/** Compares every variant with the vanilla block or item it stands in for. */
@GameTestHolder("vsas_test")
@PrefixGameTestTemplate(false)
public class VanillaParityTests {

    private static final List<String> WOODS = List.of("dark_oak", "acacia", "bamboo", "birch", "cherry", "crimson", "jungle", "mangrove", "oak", "spruce", "warped");

    private static void check(GameTestHelper context, Collection<String> problems) {
        context.assertTrue(problems.isEmpty(), problems.size() + " problems: " + problems);
        context.succeed();
    }

    private static String woodOf(String path) {
        String name = path.substring(path.lastIndexOf('/') + 1).replace("stripped_", "").replace("wall_", "");
        return WOODS.stream().filter(w -> name.startsWith(w + "_")).findFirst().orElse(null);
    }

    /** acacia_iron_axe -> minecraft:iron_axe */
    static ResourceLocation vanilla(ResourceLocation id) {
        String name = id.getPath().substring(id.getPath().lastIndexOf('/') + 1);
        boolean wall = name.startsWith("wall_");
        if (wall) name = name.substring(5);
        name = name.substring(woodOf(id.getPath()).length() + 1);
        if (wall) name = name.equals("torch") ? "wall_torch" : name.replace("_torch", "_wall_torch");
        return ResourceLocation.tryParse(name);
    }

    private static List<Item> items() {
        return ForgeRegistries.ITEMS.getValues().stream().filter(i -> ForgeRegistries.ITEMS.getKey(i).getNamespace().equals(Initialise.MOD_ID)).toList();
    }

    private static List<Block> blocks() {
        return ForgeRegistries.BLOCKS.getValues().stream().filter(b -> ForgeRegistries.BLOCKS.getKey(b).getNamespace().equals(Initialise.MOD_ID)).toList();
    }

    private static void compare(Set<String> problems, Object subject, String what, Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) problems.add(subject + " " + what + " should be " + expected + " but is " + actual);
    }

    @GameTest(template = "empty")
    public void itemsMatchVanilla(GameTestHelper context) {
        var problems = new TreeSet<String>();
        for (Item item : items()) {
            ResourceLocation id = ForgeRegistries.ITEMS.getKey(item);
            if (!ForgeRegistries.ITEMS.containsKey(vanilla(id))) {
                problems.add("no vanilla item for " + id);
                continue;
            }
            Item vanilla = ForgeRegistries.ITEMS.getValue(vanilla(id));
            ItemStack ours = new ItemStack(item), theirs = new ItemStack(vanilla);
            compare(problems, id, "durability", theirs.getMaxDamage(), ours.getMaxDamage());
            compare(problems, id, "stack size", theirs.getMaxStackSize(), ours.getMaxStackSize());
            compare(problems, id, "fire resistance", vanilla.isFireResistant(), item.isFireResistant());
            compare(problems, id, "enchantability", vanilla.getEnchantmentValue(), item.getEnchantmentValue());
            compare(problems, id, "attributes", attributes(theirs), attributes(ours));
            for (Enchantment enchantment : ForgeRegistries.ENCHANTMENTS.getValues()) {
                compare(problems, id, enchantment.getDescriptionId(), enchantment.canEnchant(theirs), enchantment.canEnchant(ours));
            }
            for (Block block : List.of(Blocks.STONE, Blocks.DIAMOND_ORE, Blocks.OAK_LOG, Blocks.DIRT, Blocks.HAY_BLOCK, Blocks.COBWEB)) {
                BlockState state = block.defaultBlockState();
                compare(problems, id, "speed on " + block, theirs.getDestroySpeed(state), ours.getDestroySpeed(state));
                compare(problems, id, "harvest of " + block, theirs.isCorrectToolForDrops(state), ours.isCorrectToolForDrops(state));
            }
        }
        check(context, problems);
    }

    private static String attributes(ItemStack stack) {
        return stack.getAttributeModifiers(EquipmentSlot.MAINHAND).entries().stream()
                .map(e -> e.getKey().getDescriptionId() + "=" + e.getValue().getAmount()).sorted().collect(Collectors.joining(","));
    }

    @GameTest(template = "empty")
    public void blocksMatchVanilla(GameTestHelper context) {
        var problems = new TreeSet<String>();
        var level = context.getLevel();
        BlockPos pos = context.absolutePos(new BlockPos(1, 2, 1));
        for (Block block : blocks()) {
            ResourceLocation id = ForgeRegistries.BLOCKS.getKey(block);
            Block vanilla = ForgeRegistries.BLOCKS.getValue(vanilla(id));
            BlockState ours = block.defaultBlockState(), theirs = vanilla.defaultBlockState();
            compare(problems, id, "default state", theirs.getValues().toString(), ours.getValues().toString());
            compare(problems, id, "hardness", theirs.getDestroySpeed(level, pos), ours.getDestroySpeed(level, pos));
            compare(problems, id, "light", theirs.getLightEmission(level, pos), ours.getLightEmission(level, pos));
            compare(problems, id, "push reaction", theirs.getPistonPushReaction(), ours.getPistonPushReaction());
            compare(problems, id, "sound", theirs.getSoundType(), ours.getSoundType());
            compare(problems, id, "shape", theirs.getShape(level, pos).toAabbs(), ours.getShape(level, pos).toAabbs());
            compare(problems, id, "collision", theirs.getCollisionShape(level, pos).toAabbs(), ours.getCollisionShape(level, pos).toAabbs());
            compare(problems, id, "signal source", theirs.isSignalSource(), ours.isSignalSource());
            for (Item tool : List.of(Items.IRON_PICKAXE, Items.IRON_AXE, Items.IRON_SHOVEL, Items.IRON_HOE)) {
                compare(problems, id, "speed of " + tool, new ItemStack(tool).getDestroySpeed(theirs), new ItemStack(tool).getDestroySpeed(ours));
            }
            var vanillaTags = theirs.getTags().map(t -> t.location()).filter(t -> t.getNamespace().equals("minecraft")).collect(Collectors.toCollection(TreeSet::new));
            ours.getTags().forEach(t -> vanillaTags.remove(t.location()));
            compare(problems, id, "missing tags", new TreeSet<>(), vanillaTags);

            ItemStack silk = new ItemStack(Items.DIAMOND_PICKAXE);
            silk.enchant(Enchantments.SILK_TOUCH, 1);
            compare(problems, id, "drop", block.asItem(), Block.getDrops(ours, level, pos, null, null, silk).stream().map(ItemStack::getItem).findFirst().orElse(null));
        }
        check(context, problems);
    }

    /** Ingredients made of wood must be the same wood as the result. */
    @GameTest(template = "empty")
    public void recipesUseTheRightWood(GameTestHelper context) {
        var problems = new TreeSet<String>();
        var level = context.getLevel();
        var made = new HashSet<Item>();
        for (var recipe : level.getRecipeManager().getRecipes()) {
            if (!recipe.getId().getNamespace().equals(Initialise.MOD_ID) || recipe.getId().getPath().startsWith("compat")) continue;
            Item result = recipe.getResultItem(level.registryAccess()).getItem();
            made.add(result);
            String wood = woodOf(ForgeRegistries.ITEMS.getKey(result).getPath());
            for (Ingredient ingredient : recipe.getIngredients()) {
                if (ingredient.getItems().length != 1) continue;
                ResourceLocation used = ForgeRegistries.ITEMS.getKey(ingredient.getItems()[0].getItem());
                if (used.getPath().equals("warped_fungus")) continue;
                String other = woodOf(used.getPath());
                if (other != null && !other.equals(wood)) problems.add(recipe.getId() + " uses " + ingredient.getItems()[0]);
            }
        }
        items().stream().filter(i -> !made.contains(i) && !Arrows.MOD_TIPPED_ARROWS.containsValue(i)).forEach(i -> problems.add("not craftable: " + i));
        for (Item item : items()) {
            if (!(item instanceof TieredItem tiered) || tiered.getTier() != Tiers.NETHERITE) continue;
            ResourceLocation id = ForgeRegistries.ITEMS.getKey(item);
            ItemStack base = new ItemStack(ForgeRegistries.ITEMS.getValue(ResourceLocation.tryParse(id.toString().replace("netherite", "diamond"))));
            base.enchant(Enchantments.UNBREAKING, 2);
            var table = new SimpleContainer(new ItemStack(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE), base, new ItemStack(Items.NETHERITE_INGOT));
            var recipe = level.getRecipeManager().getRecipeFor(RecipeType.SMITHING, table, level).orElse(null);
            ItemStack result = recipe == null ? ItemStack.EMPTY : recipe.assemble(table, level.registryAccess());
            if (!result.is(item) || result.getEnchantmentLevel(Enchantments.UNBREAKING) != 2) problems.add("smithing " + id + " gives " + result);
        }
        check(context, problems);
    }

    private static Map<BlockPos, BlockState> base(GameTestHelper context) {
        for (int x = 0; x < 5; x++) for (int z = 0; z < 5; z++) {
            context.setBlock(new BlockPos(x, 2, z), Blocks.AIR);
            context.setBlock(new BlockPos(x, 1, z), Blocks.STONE);
        }
        return Map.of();
    }

    private static List<RailShape> junction(GameTestHelper context, Block rail) {
        base(context);
        BlockPos centre = new BlockPos(2, 2, 2);
        var shapes = new ArrayList<RailShape>();
        context.setBlock(centre, rail);
        context.setBlock(centre.north(), rail);
        context.setBlock(centre.east(), rail);
        shapes.add(context.getBlockState(centre).getValue(RailBlock.SHAPE));
        context.setBlock(centre.south(), rail);
        shapes.add(context.getBlockState(centre).getValue(RailBlock.SHAPE));
        context.setBlock(centre.west(), Blocks.REDSTONE_BLOCK);
        shapes.add(context.getBlockState(centre).getValue(RailBlock.SHAPE));
        context.setBlock(centre.west(), Blocks.AIR);
        shapes.add(context.getBlockState(centre).getValue(RailBlock.SHAPE));
        return shapes;
    }

    /** Curves form, and a T junction flips when redstone is applied and removed. */
    @GameTest(template = "empty", batch = "rails1")
    public void railJunctionsSwitch(GameTestHelper context) {
        var problems = new TreeSet<String>();
        var expected = junction(context, Blocks.RAIL);
        context.assertTrue(new HashSet<>(expected).size() > 1, "Vanilla junction did not switch, so this test proves nothing: " + expected);
        for (Block rail : Rails.MOD_RAILS.values()) compare(problems, rail, "junction", expected, junction(context, rail));
        for (RailShape shape : RailShape.values()) for (Rotation rotation : Rotation.values()) for (Mirror mirror : Mirror.values()) {
            BlockState vanilla = Blocks.RAIL.defaultBlockState().setValue(RailBlock.SHAPE, shape);
            BlockState ours = Rails.ACACIA_RAIL.defaultBlockState().setValue(RailBlock.SHAPE, shape);
            compare(problems, "rail " + shape, rotation + "/" + mirror, vanilla.rotate(rotation).mirror(mirror).getValue(RailBlock.SHAPE), ours.rotate(rotation).mirror(mirror).getValue(RailBlock.SHAPE));
        }
        check(context, problems);
    }

    @GameTest(template = "empty", batch = "rails2")
    public void detectorRailsDetect(GameTestHelper context) {
        var problems = new TreeSet<String>();
        base(context);
        var level = context.getLevel();
        BlockPos rail = new BlockPos(2, 2, 2);
        BlockPos pos = context.absolutePos(rail);
        for (Block block : DetectorRails.MOD_DETECTOR_RAILS.values()) {
            context.setBlock(rail, block);
            Minecart cart = new Minecart(level, pos.getX() + 0.5, pos.getY() + 0.0625, pos.getZ() + 0.5);
            level.addFreshEntity(cart);
            level.getBlockState(pos).entityInside(level, pos, cart);
            compare(problems, block, "powered with cart", true, level.getBlockState(pos).getValue(DetectorRailBlock.POWERED));
            compare(problems, block, "signal", 15, level.getSignal(pos, Direction.NORTH));
            cart.discard();
            level.getBlockState(pos).tick(level, pos, level.random);
            compare(problems, block, "powered without cart", false, level.getBlockState(pos).getValue(DetectorRailBlock.POWERED));
            context.setBlock(rail, Blocks.AIR);
        }
        check(context, problems);
    }

    @GameTest(template = "empty", batch = "rails3")
    public void poweredAndActivatorRailsActOnCarts(GameTestHelper context) {
        var problems = new TreeSet<String>();
        base(context);
        var level = context.getLevel();
        BlockPos rail = new BlockPos(2, 2, 2);
        BlockPos pos = context.absolutePos(rail);
        for (Block block : PoweredRails.MOD_POWERED_RAILS.values()) {
            for (boolean powered : new boolean[]{true, false}) {
                context.setBlock(rail.below(), powered ? Blocks.REDSTONE_BLOCK : Blocks.STONE);
                context.setBlock(rail, block);
                compare(problems, block, "powered", powered, level.getBlockState(pos).getValue(PoweredRailBlock.POWERED));
                Minecart cart = new Minecart(level, pos.getX() + 0.5, pos.getY() + 0.0625, pos.getZ() + 0.5);
                cart.setDeltaMovement(new Vec3(0, 0, 0.1));
                level.addFreshEntity(cart);
                cart.tick();
                double speed = cart.getDeltaMovement().horizontalDistance();
                if (powered ? speed <= 0.1 : speed >= 0.06) problems.add(block + (powered ? " does not boost: " : " does not brake: ") + speed);
                cart.discard();
                context.setBlock(rail, Blocks.AIR);
            }
        }
        for (Block block : ActivatorRails.MOD_ACTIVATOR_RAILS.values()) {
            context.setBlock(rail.below(), Blocks.REDSTONE_BLOCK);
            context.setBlock(rail, block);
            MinecartTNT cart = new MinecartTNT(level, pos.getX() + 0.5, pos.getY() + 0.0625, pos.getZ() + 0.5);
            level.addFreshEntity(cart);
            cart.tick();
            if (!cart.isPrimed()) problems.add(block + " does not prime TNT carts");
            cart.discard();
            context.setBlock(rail, Blocks.AIR);
        }
        check(context, problems);
    }

    private static Player player(GameTestHelper context) {
        Player player = context.makeMockPlayer();
        Vec3 spot = context.absoluteVec(new Vec3(2.5, 2, 2.5));
        player.setPos(spot);
        return player;
    }

    @GameTest(template = "empty", batch = "rods1")
    public void fishingRodsCastAndReel(GameTestHelper context) {
        var problems = new TreeSet<String>();
        var level = context.getLevel();
        base(context);
        for (Item rod : FishingRods.MOD_FISHING_RODS.values()) {
            // Reeling in a mob needs a real server player
            Player player = new FakePlayer(level, new GameProfile(UUID.randomUUID(), "test"));
            player.setPos(context.absoluteVec(new Vec3(2.5, 2, 2.5)));
            ItemStack stack = new ItemStack(rod);
            player.setItemInHand(InteractionHand.MAIN_HAND, stack);
            rod.use(level, player, InteractionHand.MAIN_HAND);
            var hook = player.fishing;
            if (hook == null) {
                problems.add(rod + " does not cast");
                continue;
            }
            for (int i = 0; i < 20; i++) hook.tick();
            if (hook.isRemoved()) problems.add(rod + " loses its bobber");
            var pig = context.spawn(EntityType.PIG, new BlockPos(2, 2, 2));
            hook.setPos(pig.position());
            var hooked = net.minecraftforge.fml.util.ObfuscationReflectionHelper.findMethod(net.minecraft.world.entity.projectile.FishingHook.class, "m_150157_", net.minecraft.world.entity.Entity.class);
            try {
                hooked.invoke(hook, pig);
            } catch (ReflectiveOperationException e) {
                throw new IllegalStateException(e);
            }
            rod.use(level, player, InteractionHand.MAIN_HAND);
            compare(problems, rod, "bobber after reeling", null, player.fishing);
            compare(problems, rod, "damage after hooking a mob", 5, stack.getDamageValue());
            pig.discard();

            rod.use(level, player, InteractionHand.MAIN_HAND);
            hook = player.fishing;
            player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.STICK));
            hook.tick();
            if (!hook.isRemoved()) problems.add(rod + " keeps its bobber after being put away");
        }
        check(context, problems);
    }

    @GameTest(template = "empty", batch = "rods2")
    public void rodsOnAStickBoostAndTempt(GameTestHelper context) {
        var problems = new TreeSet<String>();
        var level = context.getLevel();
        base(context);
        for (Item item : OnAStick.ONASTICK.values()) {
            boolean carrot = ForgeRegistries.ITEMS.getKey(item).getPath().contains("carrot");
            Player player = player(context);
            ItemStack stack = new ItemStack(item);
            player.setItemInHand(InteractionHand.MAIN_HAND, stack);
            var mount = carrot ? context.spawn(EntityType.PIG, new BlockPos(2, 2, 2)) : context.spawn(EntityType.STRIDER, new BlockPos(2, 2, 2));
            ((net.minecraft.world.entity.Saddleable) mount).equipSaddle(null);
            player.startRiding(mount, true);
            if (mount.getControllingPassenger() != player) problems.add(item + " does not steer");
            item.use(level, player, InteractionHand.MAIN_HAND);
            compare(problems, item, "damage after boosting", carrot ? 7 : 1, stack.getDamageValue());
            player.stopRiding();
            mount.discard();
            if (!stack.is(TagKey.create(Registries.ITEM, ResourceLocation.tryBuild("vsas", carrot ? "carrotonastick" : "fungusonastick")))) problems.add(item + " does not tempt mobs");
        }
        check(context, problems);
    }

    @GameTest(template = "empty", batch = "bows")
    public void bowsFireVariantArrows(GameTestHelper context) {
        var problems = new TreeSet<String>();
        var level = context.getLevel();
        var arrows = List.copyOf(Arrows.MOD_ARROWS.values());
        int i = 0;
        for (Item bow : Bows.MOD_BOWS.values()) {
            Item arrow = arrows.get(i++ % arrows.size());
            Player player = player(context);
            ItemStack stack = new ItemStack(bow);
            player.setItemInHand(InteractionHand.MAIN_HAND, stack);
            player.getInventory().setItem(9, new ItemStack(arrow, 2));
            bow.releaseUsing(stack, level, player, stack.getUseDuration() - 30);
            var shot = level.getEntitiesOfClass(AbstractArrow.class, new AABB(player.blockPosition()).inflate(5), a -> a.getOwner() == player);
            compare(problems, bow, "arrows fired", 1, shot.size());
            compare(problems, bow, "arrows left", 1, player.getInventory().getItem(9).getCount());
            shot.forEach(a -> {
                compare(problems, arrow, "entity", ForgeRegistries.ITEMS.getKey(arrow).getPath().replace("arrows/", ""), ForgeRegistries.ENTITY_TYPES.getKey(a.getType()).getPath().replaceAll(".*/", ""));
                a.discard();
            });
            if (!new ItemStack(arrow).is(ItemTags.ARROWS)) problems.add(arrow + " is not in minecraft:arrows");
        }
        for (Item crossbow : Crossbows.MOD_CROSSBOWS.values()) {
            Player player = player(context);
            ItemStack stack = new ItemStack(crossbow);
            player.setItemInHand(InteractionHand.MAIN_HAND, stack);
            player.getInventory().setItem(9, new ItemStack(arrows.get(0), 2));
            crossbow.releaseUsing(stack, level, player, 0);
            if (!CrossbowItem.isCharged(stack)) problems.add(crossbow + " does not load");
            crossbow.use(level, player, InteractionHand.MAIN_HAND);
            var shot = level.getEntitiesOfClass(AbstractArrow.class, new AABB(player.blockPosition()).inflate(5), a -> a.getOwner() == player);
            compare(problems, crossbow, "arrows fired", 1, shot.size());
            shot.forEach(AbstractArrow::discard);
        }
        check(context, problems);
    }

    @GameTest(template = "empty")
    public void creativeTabHasEverything(GameTestHelper context) {
        var level = context.getLevel();
        ModItemGroup.ITEM_GROUP.buildContents(new CreativeModeTab.ItemDisplayParameters(level.enabledFeatures(), true, level.registryAccess()));
        var shown = ModItemGroup.ITEM_GROUP.getSearchTabDisplayItems().stream().map(ItemStack::getItem).collect(Collectors.toSet());
        check(context, items().stream().filter(i -> !shown.contains(i)).map(i -> "not in tab: " + i).collect(Collectors.toCollection(TreeSet::new)));
    }
}
