package net.xanthian.vsas.renderer.arrows;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.xanthian.vsas.entity.arrows.JungleArrowEntity;
import net.xanthian.vsas.util.Ids;

public class JungleArrowRender extends ArrowRenderer<JungleArrowEntity> {
    public static final ResourceLocation TEXTURE = Ids.parse("vsas:textures/entity/arrows/jungle_arrow.png");

    public JungleArrowRender(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(JungleArrowEntity entity) {
        return TEXTURE;
    }
}