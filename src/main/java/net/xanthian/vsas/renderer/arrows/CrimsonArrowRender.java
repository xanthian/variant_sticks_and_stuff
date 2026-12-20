package net.xanthian.vsas.renderer.arrows;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.xanthian.vsas.entity.arrows.CrimsonArrowEntity;

public class CrimsonArrowRender extends ArrowRenderer<CrimsonArrowEntity> {
    public static final ResourceLocation TEXTURE = ResourceLocation.tryParse("vsas:textures/entity/arrows/crimson_arrow.png");

    public CrimsonArrowRender(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(CrimsonArrowEntity entity) {
        return TEXTURE;
    }
}