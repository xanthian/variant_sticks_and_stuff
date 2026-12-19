package net.xanthian.vsas.mixin;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.GrindstoneMenu;
import net.xanthian.vsas.blocks.blocktypes.VariantGrindstoneBlock;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GrindstoneMenu.class)
public abstract class GrindstoneScreenHandlerMixin {

    @Shadow
    @Final
    private ContainerLevelAccess access;

    @Inject(method = "stillValid", at = @At("HEAD"), cancellable = true)
    private void canUse(Player player, CallbackInfoReturnable<Boolean> info) {
        if (access.evaluate((world, pos) -> world.getBlockState(pos).getBlock() instanceof VariantGrindstoneBlock, true)) {
            info.setReturnValue(true);
        }
    }
}