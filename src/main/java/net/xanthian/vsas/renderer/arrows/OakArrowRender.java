package net.xanthian.vsas.renderer.arrows;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.xanthian.vsas.entity.arrows.OakArrowEntity;

public class OakArrowRender extends ArrowRenderer<OakArrowEntity> {
    public static final ResourceLocation TEXTURE = ResourceLocation.tryParse("vsas:textures/entity/arrows/oak_arrow.png");

    public OakArrowRender(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(OakArrowEntity entity) {
        return TEXTURE;
    }
}