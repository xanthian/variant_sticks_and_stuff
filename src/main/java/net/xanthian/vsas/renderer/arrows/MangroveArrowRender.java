package net.xanthian.vsas.renderer.arrows;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.xanthian.vsas.entity.arrows.MangroveArrowEntity;
import net.xanthian.vsas.util.Ids;

public class MangroveArrowRender extends ArrowRenderer<MangroveArrowEntity> {
    public static final ResourceLocation TEXTURE = Ids.parse("vsas:textures/entity/arrows/mangrove_arrow.png");

    public MangroveArrowRender(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(MangroveArrowEntity entity) {
        return TEXTURE;
    }
}