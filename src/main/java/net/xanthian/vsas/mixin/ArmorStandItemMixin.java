package net.xanthian.vsas.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ArmorStandItem;
import net.xanthian.vsas.items.itemtypes.VariantArmorStandItem;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ArmorStandItem.class)
public class ArmorStandItemMixin {

    @ModifyExpressionValue(method = "useOn", at = @At(value = "FIELD", opcode = Opcodes.GETSTATIC,
            target = "Lnet/minecraft/world/entity/EntityType;ARMOR_STAND:Lnet/minecraft/world/entity/EntityType;"))
    private EntityType<?> vsas$placeVariant(EntityType<?> original) {
        return (Object) this instanceof VariantArmorStandItem item ? item.getEntityType() : original;
    }
}
