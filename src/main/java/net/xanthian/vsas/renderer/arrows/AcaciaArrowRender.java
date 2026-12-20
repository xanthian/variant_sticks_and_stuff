package net.xanthian.vsas.renderer.arrows;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.xanthian.vsas.entity.arrows.AcaciaArrowEntity;
import net.xanthian.vsas.util.Ids;

public class AcaciaArrowRender extends ArrowRenderer<AcaciaArrowEntity> {
    public static final ResourceLocation TEXTURE = Ids.parse("vsas:textures/entity/arrows/acacia_arrow.png");

    public AcaciaArrowRender(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(AcaciaArrowEntity entity) {
        return TEXTURE;
    }
}