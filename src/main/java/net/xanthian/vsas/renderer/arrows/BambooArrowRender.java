package net.xanthian.vsas.renderer.arrows;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.xanthian.vsas.entity.arrows.BambooArrowEntity;
import net.xanthian.vsas.util.Ids;

public class BambooArrowRender extends ArrowRenderer<BambooArrowEntity> {
    public static final ResourceLocation TEXTURE = Ids.parse("vsas:textures/entity/arrows/bamboo_arrow.png");

    public BambooArrowRender(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(BambooArrowEntity entity) {
        return TEXTURE;
    }
}