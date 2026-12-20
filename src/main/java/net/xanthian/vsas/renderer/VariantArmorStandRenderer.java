package net.xanthian.vsas.renderer;

import net.minecraft.client.renderer.entity.ArmorStandRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.xanthian.vsas.util.Ids;

public class VariantArmorStandRenderer extends ArmorStandRenderer {

    private final ResourceLocation texture;

    public VariantArmorStandRenderer(EntityRendererProvider.Context context, String wood) {
        super(context);
        this.texture = texture(wood);
    }

    public static ResourceLocation texture(String wood) {
        return Ids.mod("textures/entity/armorstands/" + wood + "_armor_stand.png");
    }

    @Override
    public ResourceLocation getTextureLocation(ArmorStand entity) {
        return this.texture;
    }
}
