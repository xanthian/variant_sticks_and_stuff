package net.xanthian.vsas.renderer.arrows;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.xanthian.vsas.entity.arrows.DarkOakArrowEntity;
import net.xanthian.vsas.util.Ids;

public class DarkOakArrowRender extends ArrowRenderer<DarkOakArrowEntity> {
    public static final ResourceLocation TEXTURE = Ids.parse("vsas:textures/entity/arrows/dark_oak_arrow.png");

    public DarkOakArrowRender(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(DarkOakArrowEntity entity) {
        return TEXTURE;
    }
}