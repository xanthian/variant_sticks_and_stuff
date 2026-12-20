package net.xanthian.vsas.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.ItemFrameRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.GlowItemFrame;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.MapItem;
import net.xanthian.vsas.entity.VariantFrame;
import net.xanthian.vsas.renderer.VariantFrameModels;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemFrameRenderer.class)
public class ItemFrameRendererMixin {

    @ModifyExpressionValue(method = "render(Lnet/minecraft/world/entity/decoration/ItemFrame;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/resources/model/ModelManager;getModel(Lnet/minecraft/client/resources/model/ModelResourceLocation;)Lnet/minecraft/client/resources/model/BakedModel;"))
    private BakedModel vsas$variantModel(BakedModel original, @Local(argsOnly = true) ItemFrame frame) {
        if (!(frame instanceof VariantFrame variant)) return original;
        boolean map = frame.getItem().getItem() instanceof MapItem;
        return Minecraft.getInstance().getModelManager().getModel(VariantFrameModels.get(variant.getWood(), frame instanceof GlowItemFrame, map));
    }

    /** Vanilla only lights up its own glow item frame. */
    @ModifyExpressionValue(method = {
            "getBlockLightLevel(Lnet/minecraft/world/entity/decoration/ItemFrame;Lnet/minecraft/core/BlockPos;)I",
            "getLightVal(Lnet/minecraft/world/entity/decoration/ItemFrame;II)I"},
            at = @At(value = "FIELD", opcode = Opcodes.GETSTATIC, target = "Lnet/minecraft/world/entity/EntityType;GLOW_ITEM_FRAME:Lnet/minecraft/world/entity/EntityType;"))
    private EntityType<?> vsas$variantsGlow(EntityType<?> original, @Local(argsOnly = true) ItemFrame frame) {
        return frame instanceof VariantFrame && frame instanceof GlowItemFrame ? frame.getType() : original;
    }
}
