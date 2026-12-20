package net.xanthian.vsas.clientsmoke;

import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexSorting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.xanthian.vsas.Initialise;
import org.joml.Matrix4f;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

/** Checks every model and texture once the title screen is up, saves a picture of all items, then quits. */
@Mod("vsas_client_smoke")
@Mod.EventBusSubscriber(modid = "vsas_client_smoke", value = Dist.CLIENT)
public class ClientSmokeTest {

    private static boolean finished;

    @SubscribeEvent
    public static void render(TickEvent.RenderTickEvent event) throws Exception {
        Minecraft client = Minecraft.getInstance();
        if (event.phase != TickEvent.Phase.END || finished || client.getOverlay() != null || client.screen == null) return;
        finished = true;

        var problems = new TreeSet<String>();
        BakedModel missing = client.getModelManager().getMissingModel();
        List<ItemStack> stacks = new ArrayList<>();
        ForgeRegistries.ITEMS.getEntries().stream().filter(e -> e.getKey().location().getNamespace().equals(Initialise.MOD_ID))
                .sorted(java.util.Comparator.comparing(e -> e.getKey().location())).forEach(e -> {
                    ItemStack stack = new ItemStack(e.getValue());
                    stacks.add(stack);
                    check(problems, "item " + e.getKey().location(), client.getItemRenderer().getItemModelShaper().getItemModel(stack), missing, null);
                    if (!I18n.exists(stack.getDescriptionId())) problems.add("untranslated " + stack.getDescriptionId());
                });
        ForgeRegistries.BLOCKS.getEntries().stream().filter(e -> e.getKey().location().getNamespace().equals(Initialise.MOD_ID))
                .forEach(e -> e.getValue().getStateDefinition().getPossibleStates().forEach(state ->
                        check(problems, "block " + e.getKey().location(), client.getBlockRenderer().getBlockModel(state), missing, state)));
        ForgeRegistries.ENTITY_TYPES.getEntries().stream().filter(e -> e.getKey().location().getNamespace().equals(Initialise.MOD_ID)).forEach(e -> {
            if (!client.getEntityRenderDispatcher().renderers.containsKey(e.getValue())) problems.add("no renderer " + e.getKey().location());
        });
        net.xanthian.vsas.renderer.VariantFrameModels.forEach(model -> check(problems, "frame " + model, client.getModelManager().getModel(model), missing, null));
        net.xanthian.vsas.entity.EntityInit.ARMOR_STANDS.keySet().forEach(wood -> {
            var texture = net.xanthian.vsas.renderer.VariantArmorStandRenderer.texture(wood);
            if (client.getResourceManager().getResource(texture).isEmpty()) problems.add("missing texture " + texture);
        });
        if (!I18n.get("item.minecraft.bow").equals("Spruce Bow")) problems.add("vanilla renames not applied: " + I18n.get("item.minecraft.bow"));
        Class.forName(AbstractClientPlayer.class.getName()); // applies the FOV mixin

        draw(client, stacks);
        Files.writeString(Path.of("smoke-result.txt"), problems.isEmpty() ? "passed " + stacks.size() + " items" : String.join("\n", problems));
        client.stop();
    }

    private static void check(TreeSet<String> problems, String name, BakedModel model, BakedModel missing,
                              net.minecraft.world.level.block.state.BlockState state) {
        if (model == missing) {
            problems.add("missing model " + name);
            return;
        }
        var random = RandomSource.create(0);
        for (Direction side : new Direction[]{null, Direction.UP, Direction.DOWN, Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST}) {
            model.getQuads(state, side, random).forEach(quad -> {
                if (quad.getSprite().contents().name().equals(MissingTextureAtlasSprite.getLocation())) problems.add("missing texture " + name);
            });
        }
    }

    private static void draw(Minecraft client, List<ItemStack> stacks) throws Exception {
        client.getMainRenderTarget().bindWrite(true);
        RenderSystem.clearColor(0.15F, 0.19F, 0.24F, 1);
        RenderSystem.clear(16640, false);
        RenderSystem.setProjectionMatrix(new Matrix4f().setOrtho(0, 640, 480, 0, 1000, 21000), VertexSorting.ORTHOGRAPHIC_Z);
        var modelView = RenderSystem.getModelViewStack();
        modelView.pushPose();
        modelView.setIdentity();
        modelView.translate(0, 0, -11000);
        RenderSystem.applyModelViewMatrix();
        Lighting.setupFor3DItems();
        var graphics = new GuiGraphics(client, client.renderBuffers().bufferSource());
        for (int i = 0; i < stacks.size(); i++) graphics.renderItem(stacks.get(i), 4 + (i % 32) * 20, 4 + (i / 32) * 20);
        graphics.flush();
        modelView.popPose();
        RenderSystem.applyModelViewMatrix();
        try (var screenshot = Screenshot.takeScreenshot(client.getMainRenderTarget())) {
            screenshot.writeToFile(Path.of("items.png"));
        }
    }
}
