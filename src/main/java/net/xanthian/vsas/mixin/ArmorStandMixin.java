package net.xanthian.vsas.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.xanthian.vsas.entity.VariantArmorStandEntity;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ArmorStand.class)
public class ArmorStandMixin {

    @ModifyExpressionValue(method = "brokenByPlayer", at = @At(value = "FIELD", opcode = Opcodes.GETSTATIC,
            target = "Lnet/minecraft/world/item/Items;ARMOR_STAND:Lnet/minecraft/world/item/Item;"))
    private Item vsas$dropVariant(Item original) {
        return (Object) this instanceof VariantArmorStandEntity stand ? stand.getItem() : original;
    }

    @ModifyExpressionValue(method = "showBreakingParticles", at = @At(value = "FIELD", opcode = Opcodes.GETSTATIC,
            target = "Lnet/minecraft/world/level/block/Blocks;OAK_PLANKS:Lnet/minecraft/world/level/block/Block;"))
    private Block vsas$variantParticles(Block original) {
        return (Object) this instanceof VariantArmorStandEntity stand ? stand.getPlanks() : original;
    }
}
