package net.xanthian.vsas.renderer.arrows;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.xanthian.vsas.entity.arrows.CherryArrowEntity;
import net.xanthian.vsas.util.Ids;

public class CherryArrowRender extends ArrowRenderer<CherryArrowEntity> {
    public static final ResourceLocation TEXTURE = Ids.parse("vsas:textures/entity/arrows/cherry_arrow.png");

    public CherryArrowRender(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(CherryArrowEntity entity) {
        return TEXTURE;
    }
}