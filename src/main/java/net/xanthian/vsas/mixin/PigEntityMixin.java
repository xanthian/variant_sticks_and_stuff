package net.xanthian.vsas.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.xanthian.vsas.items.itemtypes.VariantCarrotOnAStickItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static net.xanthian.vsas.items.itemtypes.VariantCarrotOnAStickItem.PIG_FEEDER_INGREDIENT_TAG;

@Mixin(Pig.class)

public abstract class PigEntityMixin extends AgeableMob {
    public PigEntityMixin(EntityType<? extends Pig> entityType, Level world) {
        super(entityType, world);
    }

    @WrapOperation(method = "getControllingPassenger", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;is(Lnet/minecraft/world/item/Item;)Z"))
    private boolean vsas$customRodsCanControlPigs(ItemStack stack, Item item, Operation<Boolean> original) {
        return original.call(stack, item) || stack.getItem() instanceof VariantCarrotOnAStickItem;
    }

    @Inject(method = "registerGoals", at = @At("TAIL"))
    private void addFeederGoal(CallbackInfo ci) {
        this.goalSelector.addGoal(4, new TemptGoal(this, 1.2, Ingredient.of(PIG_FEEDER_INGREDIENT_TAG), false));
    }
}