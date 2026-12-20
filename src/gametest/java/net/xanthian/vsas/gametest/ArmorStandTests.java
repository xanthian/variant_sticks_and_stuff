package net.xanthian.vsas.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;
import net.minecraftforge.registries.ForgeRegistries;
import net.xanthian.vsas.entity.VariantArmorStandEntity;
import net.xanthian.vsas.items.ArmorStands;
import net.xanthian.vsas.items.Sticks;

import java.util.*;

@GameTestHolder("vsas_test")
@PrefixGameTestTemplate(false)
public class ArmorStandTests {

    private static void check(GameTestHelper context, Collection<String> problems) {
        context.assertTrue(problems.isEmpty(), problems.size() + " problems: " + problems);
        context.succeed();
    }

    private static List<Item> stands() {
        var stands = new ArrayList<>(ArmorStands.MOD_ARMOR_STANDS.values());
        stands.add(Items.ARMOR_STAND);
        return stands;
    }

    private static String name(Item item) {
        String path = ForgeRegistries.ITEMS.getKey(item).getPath();
        return path.substring(path.lastIndexOf('/') + 1);
    }

    @GameTest(template = "empty")
    public void armorStandRecipes(GameTestHelper context) {
        var problems = new TreeSet<String>();
        var level = context.getLevel();
        var sticks = new ArrayList<>(Sticks.MOD_STICKS.values());
        sticks.add(Items.STICK);
        for (Item a : sticks) for (Item b : sticks) {
            var grid = ForgePortTests.grid();
            Item[] items = {a, b, a, null, b, null, a, Items.SMOOTH_STONE_SLAB, b};
            for (int i = 0; i < 9; i++) if (items[i] != null) grid.setItem(i, new ItemStack(items[i]));
            var made = level.getRecipeManager().getRecipesFor(RecipeType.CRAFTING, grid, level).stream().map(r -> name(r.assemble(grid, level.registryAccess()).getItem())).toList();
            var expected = a != b ? List.of() : List.of(a == Items.STICK ? "armor_stand" : name(a).replace("stick", "armor_stand"));
            if (!made.equals(expected)) problems.add(a + " and " + b + " make " + made);
        }
        check(context, problems);
    }

    @GameTest(template = "empty", batch = "armorstands")
    public void armorStandsWork(GameTestHelper context) {
        var problems = new TreeSet<String>();
        var level = context.getLevel();
        for (int x = 0; x < 5; x++) for (int y = 1; y < 5; y++) for (int z = 0; z < 5; z++) context.setBlock(new BlockPos(x, y, z), y == 1 ? Blocks.STONE : Blocks.AIR);
        BlockPos pos = context.absolutePos(new BlockPos(2, 2, 2));
        var area = new AABB(pos).inflate(2);
        for (Item item : stands()) for (boolean byHand : new boolean[]{true, false}) {
            String name = name(item) + (byHand ? " by hand" : " by dispenser");
            var stack = new ItemStack(item, 2);
            Player player = context.makeMockPlayer();
            if (byHand) {
                player.setItemInHand(InteractionHand.MAIN_HAND, stack);
                stack.useOn(new UseOnContext(level, player, InteractionHand.MAIN_HAND, stack, new BlockHitResult(Vec3.atCenterOf(pos.below()), Direction.UP, pos.below(), false)));
            } else {
                BlockPos source = pos.north();
                level.setBlock(source, Blocks.DISPENSER.defaultBlockState().setValue(DispenserBlock.FACING, Direction.SOUTH), 3);
                var dispenser = (DispenserBlockEntity) level.getBlockEntity(source);
                dispenser.setItem(0, stack);
                level.getBlockState(source).tick(level, source, level.random);
                stack = dispenser.getItem(0).copy();
                dispenser.clearContent();
                level.removeBlock(source, false);
            }
            if (stack.getCount() != 1) problems.add(name + " left " + stack);
            var placed = level.getEntitiesOfClass(ArmorStand.class, area);
            if (placed.size() != 1) problems.add(name + " placed " + placed.size());
            for (ArmorStand stand : placed) {
                if (!ForgeRegistries.ENTITY_TYPES.getKey(stand.getType()).getPath().equals(name(item))) problems.add(name + " is a " + stand.getType());
                if (!stand.getPickResult().is(item)) problems.add(name + " is picked as " + stand.getPickResult());
                if (stand.getMaxHealth() != 20 || stand.getBbHeight() != 1.975F || stand.getBbWidth() != 0.5F) problems.add(name + " has the wrong size or health");
                if (stand instanceof VariantArmorStandEntity variant && !name(item).equals(ForgeRegistries.BLOCKS.getKey(variant.getPlanks()).getPath().replace("planks", "armor_stand"))) problems.add(name + " breaks into " + variant.getPlanks());

                player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.IRON_CHESTPLATE));
                stand.interactAt(player, new Vec3(0, 1.2, 0), InteractionHand.MAIN_HAND);
                if (!stand.getItemBySlot(EquipmentSlot.CHEST).is(Items.IRON_CHESTPLATE)) problems.add(name + " does not take armour");
                stand.setCustomName(Component.literal("Bob"));
                var copy = (ArmorStand) stand.getType().create(level);
                copy.load(stand.saveWithoutId(new CompoundTag()));
                if (!copy.getItemBySlot(EquipmentSlot.CHEST).is(Items.IRON_CHESTPLATE)) problems.add(name + " loses its armour on reload");

                for (int i = 0; i < 2; i++) stand.hurt(level.damageSources().playerAttack(player), 1);
                if (stand.isAlive()) problems.add(name + " does not break");
                var drops = level.getEntitiesOfClass(ItemEntity.class, area).stream().map(ItemEntity::getItem).toList();
                if (drops.size() != 2 || drops.stream().noneMatch(d -> d.is(item) && d.getHoverName().getString().equals("Bob")) || drops.stream().noneMatch(d -> d.is(Items.IRON_CHESTPLATE))) problems.add(name + " drops " + drops);
                stand.discard();
            }
            level.getEntitiesOfClass(ItemEntity.class, area).forEach(ItemEntity::discard);
        }
        for (Item item : ArmorStands.MOD_ARMOR_STANDS.values()) {
            var type = ((net.xanthian.vsas.items.itemtypes.VariantArmorStandItem) item).getEntityType();
            EntityType.ARMOR_STAND.getTags().filter(tag -> !type.is(tag)).forEach(tag -> problems.add(name(item) + " lacks " + tag.location()));
        }
        check(context, problems);
    }
}
