package net.xanthian.vsas.util;

import net.minecraft.core.BlockSource;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.dispenser.AbstractProjectileDispenseBehavior;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.xanthian.vsas.entity.VariantArmorStandEntity;
import net.xanthian.vsas.entity.arrows.*;
import net.xanthian.vsas.items.ArmorStands;
import net.xanthian.vsas.items.Arrows;
import net.xanthian.vsas.items.itemtypes.VariantArmorStandItem;

import java.util.Objects;
import java.util.function.Consumer;

/** Lets dispensers shoot the variant arrows and place the variant armor stands instead of dropping them. */
public class DispenserBehaviours {

    public static void registerDispenserBehaviours() {
        register(Arrows.ACACIA_ARROW_ITEM, AcaciaArrowEntity::new);
        register(Arrows.BAMBOO_ARROW_ITEM, BambooArrowEntity::new);
        register(Arrows.BIRCH_ARROW_ITEM, BirchArrowEntity::new);
        register(Arrows.CHERRY_ARROW_ITEM, CherryArrowEntity::new);
        register(Arrows.CRIMSON_ARROW_ITEM, CrimsonArrowEntity::new);
        register(Arrows.DARK_OAK_ARROW_ITEM, DarkOakArrowEntity::new);
        register(Arrows.JUNGLE_ARROW_ITEM, JungleArrowEntity::new);
        register(Arrows.MANGROVE_ARROW_ITEM, MangroveArrowEntity::new);
        register(Arrows.OAK_ARROW_ITEM, OakArrowEntity::new);
        register(Arrows.WARPED_ARROW_ITEM, WarpedArrowEntity::new);

        for (Item item : ArmorStands.MOD_ARMOR_STANDS.values()) {
            registerArmorStand((VariantArmorStandItem) item);
        }
    }

    private static void register(Item item, ArrowFactory factory) {
        AbstractProjectileDispenseBehavior behaviour = new AbstractProjectileDispenseBehavior() {
            @Override
            protected Projectile getProjectile(Level level, Position position, ItemStack stack) {
                VariantArrowEntity arrow = factory.create(level, position.x(), position.y(), position.z());
                arrow.setEffectsFromItem(stack);
                arrow.pickup = AbstractArrow.Pickup.ALLOWED;
                return arrow;
            }
        };
        DispenserBlock.registerBehavior(item, behaviour);
        DispenserBlock.registerBehavior(Objects.requireNonNull(Arrows.MOD_TIPPED_ARROWS.get(item)), behaviour);
    }

    private static void registerArmorStand(VariantArmorStandItem item) {
        DispenserBlock.registerBehavior(item, new DefaultDispenseItemBehavior() {
            @Override
            public ItemStack execute(BlockSource source, ItemStack stack) {
                Direction direction = source.getBlockState().getValue(DispenserBlock.FACING);
                ServerLevel level = source.getLevel();
                Consumer<VariantArmorStandEntity> setup = EntityType.appendDefaultStackConfig(stand -> stand.setYRot(direction.toYRot()), level, stack, null);
                if (item.getEntityType().spawn(level, stack.getTag(), setup, source.getPos().relative(direction), MobSpawnType.DISPENSER, false, false) != null) {
                    stack.shrink(1);
                }
                return stack;
            }
        });
    }

    private interface ArrowFactory {
        VariantArrowEntity create(Level level, double x, double y, double z);
    }
}
