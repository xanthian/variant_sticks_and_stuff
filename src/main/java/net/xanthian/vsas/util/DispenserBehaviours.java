package net.xanthian.vsas.util;

import net.minecraft.core.Position;
import net.minecraft.core.dispenser.AbstractProjectileDispenseBehavior;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.xanthian.vsas.entity.arrows.*;
import net.xanthian.vsas.items.Arrows;

/** Lets dispensers shoot the variant arrows instead of dropping them. */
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
        DispenserBlock.registerBehavior(Arrows.MOD_TIPPED_ARROWS.get(item), behaviour);
    }

    private interface ArrowFactory {
        VariantArrowEntity create(Level level, double x, double y, double z);
    }
}
