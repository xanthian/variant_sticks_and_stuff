package net.xanthian.vsas.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.decoration.GlowItemFrame;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.HangingEntityItem;
import net.xanthian.vsas.items.itemtypes.VariantItemFrameItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(HangingEntityItem.class)
public class HangingEntityItemMixin {

    @ModifyExpressionValue(method = "useOn", at = @At(value = "NEW",
            target = "(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Lnet/minecraft/world/entity/decoration/ItemFrame;"))
    private ItemFrame vsas$placeVariant(ItemFrame original) {
        return (Object) this instanceof VariantItemFrameItem item ? item.createVariant(original) : original;
    }

    @ModifyExpressionValue(method = "useOn", at = @At(value = "NEW",
            target = "(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Lnet/minecraft/world/entity/decoration/GlowItemFrame;"))
    private GlowItemFrame vsas$placeGlowingVariant(GlowItemFrame original) {
        return (Object) this instanceof VariantItemFrameItem item ? (GlowItemFrame) item.createVariant(original) : original;
    }
}
