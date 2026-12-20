package net.xanthian.vsas.renderer;

import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.xanthian.vsas.util.Ids;

public class VariantItemsClientRenderer {

    // Bows
    public static void registerBowPredicates(Item bowItem) {
        ItemProperties.register(bowItem, Ids.parse("pull"), (itemStack, world, livingEntity, i) -> {
            if (livingEntity == null) {
                return 0.0F;
            } else {
                return livingEntity.getUseItem() != itemStack ? 0.0F : (float) (itemStack.getUseDuration() - livingEntity.getUseItemRemainingTicks()) / 20.0F;
            }
        });
        ItemProperties.register(bowItem, Ids.parse("pulling"),
                (itemStack, clientWorld, livingEntity, i) -> livingEntity != null && livingEntity.isUsingItem() && livingEntity.getUseItem() == itemStack ? 1.0F : 0.0F);
    }

    public static void registerBrushPredicates(Item brushItem) {
        ItemProperties.register(brushItem, Ids.parse("brushing"), (stack, world, entity, seed) -> {
            if (entity == null || entity.getUseItem() != stack) {
                return 0.0f;
            }
            return (float) (entity.getUseItemRemainingTicks() % 10) / 10.0f;
        });
    }

    // Crossbow
    public static void registerCrossbowPredicates(Item crossbowItem) {
        ItemProperties.register(crossbowItem, Ids.parse("pull"), (itemStack, clientWorld, livingEntity, seed) -> {
            if (livingEntity == null) {
                return 0;
            } else
                return CrossbowItem.isCharged(itemStack) ? 0.0F : (float) (itemStack.getUseDuration() - livingEntity.getUseItemRemainingTicks()) /
                        (float) CrossbowItem.getChargeDuration(itemStack);
        });
        ItemProperties.register(crossbowItem, Ids.parse("pulling"), (itemStack, clientWorld1, livingEntity, seed)
                -> livingEntity != null && livingEntity.isUsingItem() && livingEntity.getUseItem() == itemStack && !CrossbowItem.isCharged(itemStack) ? 1.0F : 0.0F);
        ItemProperties.register(crossbowItem, Ids.parse("charged"), (itemStack, clientWorld, livingEntity, seed)
                -> livingEntity != null && CrossbowItem.isCharged(itemStack) ? 1.0F : 0.0F);
        ItemProperties.register(crossbowItem, Ids.parse("firework"), (itemStack, clientWorld, livingEntity, seed)
                -> livingEntity != null && CrossbowItem.isCharged(itemStack) && CrossbowItem.containsChargedProjectile(itemStack, Items.FIREWORK_ROCKET) ? 1.0F : 0.0F);
    }

    // Fishing Rod
    public static void registerRodPredicates(Item fishingRodItem) {
        ItemProperties.register(fishingRodItem, Ids.parse("cast"), (itemStack, clientWorld, livingEntity, i) -> {
            if (livingEntity == null) {
                return 0.0F;
            } else {
                boolean bl = livingEntity.getMainHandItem() == itemStack;
                boolean bl2 = livingEntity.getOffhandItem() == itemStack;
                if (livingEntity.getMainHandItem().getItem() instanceof FishingRodItem) {
                    bl2 = false;
                }
                return (bl || bl2) && livingEntity instanceof Player && ((Player) livingEntity).fishing != null ? 1.0F : 0.0F;
            }
        });
    }
}