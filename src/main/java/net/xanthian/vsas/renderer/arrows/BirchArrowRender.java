package net.xanthian.vsas.renderer.arrows;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.xanthian.vsas.entity.arrows.BirchArrowEntity;
import net.xanthian.vsas.util.Ids;

public class BirchArrowRender extends ArrowRenderer<BirchArrowEntity> {
    public static final ResourceLocation TEXTURE = Ids.parse("vsas:textures/entity/arrows/birch_arrow.png");

    public BirchArrowRender(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(BirchArrowEntity entity) {
        return TEXTURE;
    }
}