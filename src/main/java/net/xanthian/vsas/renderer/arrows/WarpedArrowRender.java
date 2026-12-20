package net.xanthian.vsas.renderer.arrows;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.xanthian.vsas.entity.arrows.WarpedArrowEntity;
import net.xanthian.vsas.util.Ids;

public class WarpedArrowRender extends ArrowRenderer<WarpedArrowEntity> {
    public static final ResourceLocation TEXTURE = Ids.parse("vsas:textures/entity/arrows/warped_arrow.png");

    public WarpedArrowRender(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(WarpedArrowEntity entity) {
        return TEXTURE;
    }
}