package net.xanthian.vsas.util;

import net.minecraft.data.models.model.TextureSlot;

public class ModTextureKey {

    public static final TextureSlot SIDES;
    public static final TextureSlot BASE;
    public static final TextureSlot PIVOT;
    public static final TextureSlot ROUND;
    public static final TextureSlot LEG;
    public static final TextureSlot LEVER;
    public static final TextureSlot LOG;

    static {
        SIDES = TextureSlot.create("sides");
        BASE = TextureSlot.create("base");
        PIVOT = TextureSlot.create("pivot");
        ROUND = TextureSlot.create("round");
        LEG = TextureSlot.create("leg");
        LEVER = TextureSlot.create("lever");
        LOG = TextureSlot.create("log");
    }
}