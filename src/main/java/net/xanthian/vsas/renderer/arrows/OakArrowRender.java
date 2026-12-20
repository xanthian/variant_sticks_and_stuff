package net.xanthian.vsas.renderer.arrows;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.xanthian.vsas.entity.arrows.OakArrowEntity;
import net.xanthian.vsas.util.Ids;

public class OakArrowRender extends ArrowRenderer<OakArrowEntity> {
    public static final ResourceLocation TEXTURE = Ids.parse("vsas:textures/entity/arrows/oak_arrow.png");

    public OakArrowRender(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(OakArrowEntity entity) {
        return TEXTURE;
    }
}