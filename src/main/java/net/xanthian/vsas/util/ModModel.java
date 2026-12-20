package net.xanthian.vsas.util;

import java.util.Optional;
import net.minecraft.data.models.model.ModelTemplate;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.data.models.model.TextureSlot;
import net.minecraft.resources.ResourceLocation;

public class ModModel extends ModelTemplates {

    public static final ModelTemplate BOW;
    public static final ModelTemplate CAMPFIRE;
    public static final ModelTemplate CAMPFIRE_OFF;
    public static final ModelTemplate GRINDSTONE;
    public static final ModelTemplate LADDER;
    public static final ModelTemplate LEVER;
    public static final ModelTemplate LEVER_ON;

    static {
        BOW = createBowModel("bow", TextureSlot.LAYER0);
        CAMPFIRE = createCampfireModel("campfire", TextureSlot.PARTICLE, TextureSlot.FIRE, TextureSlot.LIT_LOG, ModTextureKey.LOG);
        CAMPFIRE_OFF = createCampfireModel("campfire_off", TextureSlot.PARTICLE, ModTextureKey.LOG);
        GRINDSTONE = createGrindstoneModel(ModTextureKey.PIVOT, TextureSlot.SIDE, ModTextureKey.ROUND, ModTextureKey.LEG, TextureSlot.PARTICLE);
        LADDER = createLadderModel(TextureSlot.PARTICLE, TextureSlot.TEXTURE);
        LEVER = createLeverModel("lever", TextureSlot.PARTICLE, ModTextureKey.BASE, ModTextureKey.LEVER);
        LEVER_ON = createLeverModel("lever_on", TextureSlot.PARTICLE, ModTextureKey.BASE, ModTextureKey.LEVER);
    }

    public static ResourceLocation getBowItem(String id) {
        return ResourceLocation.tryBuild("vsas", "item/bows/" + id);
    }

    public static ResourceLocation getCampfireBlock(String id) {
        return ResourceLocation.tryBuild("vsas", "block/campfires/" + id);
    }

    public static ResourceLocation getGrindstoneBlockId(String id) {
        return ResourceLocation.tryBuild("vsas", "block/grindstones/" + id);
    }

    public static ResourceLocation getLadderBlockId(String id) {
        return ResourceLocation.tryBuild("vsas", "block/ladders/" + id);
    }

    public static ResourceLocation getLeverBlockId(String id) {
        return ResourceLocation.tryBuild("vsas", "block/levers/" + id);
    }

    private static ModelTemplate createBowModel(String parent, TextureSlot... requiredTextures) {
        return new ModelTemplate(Optional.of(getBowItem(parent)), Optional.empty(), requiredTextures);
    }

    private static ModelTemplate createCampfireModel(String parent, TextureSlot... requiredTextures) {
        return new ModelTemplate(Optional.of(getCampfireBlock(parent)), Optional.empty(), requiredTextures);
    }

    private static ModelTemplate createGrindstoneModel(TextureSlot... requiredTextures) {
        return new ModelTemplate(Optional.of(getGrindstoneBlockId("grindstone")), Optional.empty(), requiredTextures);
    }

    private static ModelTemplate createLadderModel(TextureSlot... requiredTextures) {
        return new ModelTemplate(Optional.of(getLadderBlockId("ladder")), Optional.empty(), requiredTextures);
    }

    private static ModelTemplate createLeverModel(String parent, TextureSlot... requiredTextures) {
        return new ModelTemplate(Optional.of(getLeverBlockId(parent)), Optional.empty(), requiredTextures);
    }
}