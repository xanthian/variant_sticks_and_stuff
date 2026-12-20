package net.xanthian.vsas.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.TippedArrowRecipe;
import net.minecraft.world.level.Level;
import net.xanthian.vsas.items.Arrows;
import net.xanthian.vsas.items.itemtypes.VariantArrowItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Eight variant arrows of the same wood make tipped arrows of that wood. */
@Mixin(TippedArrowRecipe.class)
public class TippedArrowRecipeMixin {

    @WrapOperation(method = "matches(Lnet/minecraft/world/inventory/CraftingContainer;Lnet/minecraft/world/level/Level;)Z",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;is(Lnet/minecraft/world/item/Item;)Z"))
    private boolean vsas$acceptVariantArrows(ItemStack stack, Item item, Operation<Boolean> original) {
        return original.call(stack, item) || item == Items.ARROW && stack.getItem() instanceof VariantArrowItem;
    }

    @ModifyReturnValue(method = "matches(Lnet/minecraft/world/inventory/CraftingContainer;Lnet/minecraft/world/level/Level;)Z", at = @At("RETURN"))
    private boolean vsas$refuseMixedArrows(boolean matches, CraftingContainer container, Level level) {
        if (!matches) return false;
        Item arrow = container.getItem(0).getItem();
        for (int i = 1; i < container.getContainerSize(); i++) {
            Item item = container.getItem(i).getItem();
            if ((item == Items.ARROW || item instanceof VariantArrowItem) && item != arrow) return false;
        }
        return true;
    }

    @ModifyReturnValue(method = "assemble(Lnet/minecraft/world/inventory/CraftingContainer;Lnet/minecraft/core/RegistryAccess;)Lnet/minecraft/world/item/ItemStack;", at = @At("RETURN"))
    private ItemStack vsas$keepTheWood(ItemStack result, CraftingContainer container, RegistryAccess registries) {
        Item tipped = Arrows.MOD_TIPPED_ARROWS.get(container.getItem(0).getItem());
        if (tipped == null || result.isEmpty()) return result;
        ItemStack variant = new ItemStack(tipped, result.getCount());
        variant.setTag(result.getTag());
        return variant;
    }
}
