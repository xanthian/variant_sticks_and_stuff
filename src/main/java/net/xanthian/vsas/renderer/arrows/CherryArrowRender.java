package net.xanthian.vsas.renderer.arrows;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.xanthian.vsas.entity.arrows.CherryArrowEntity;

public class CherryArrowRender extends ArrowRenderer<CherryArrowEntity> {
    public static final ResourceLocation TEXTURE = ResourceLocation.tryParse("vsas:textures/entity/arrows/cherry_arrow.png");

    public CherryArrowRender(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(CherryArrowEntity entity) {
        return TEXTURE;
    }
}