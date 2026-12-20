package net.xanthian.vsas.gametest;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegisterEvent;

@Mod("vsas_test")
@Mod.EventBusSubscriber(modid = "vsas_test", bus = Mod.EventBusSubscriber.Bus.MOD)
public final class TestMod {

    /** Stands in for a stick added by another mod. */
    public static Item otherStick;

    @SubscribeEvent
    public static void register(RegisterEvent event) {
        event.register(Registries.ITEM, ResourceLocation.tryBuild("vsas_test", "other_stick"), () -> otherStick = new Item(new Item.Properties()));
    }
}
