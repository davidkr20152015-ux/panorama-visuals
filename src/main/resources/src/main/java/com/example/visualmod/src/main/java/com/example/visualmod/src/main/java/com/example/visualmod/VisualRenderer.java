package com.example.visualmod;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;

import java.util.HashSet;
import java.util.Set;

public class VisualRenderer {
    private static final Set<Identifier> activeVisuals = new HashSet<>();

    public static void init() {
        HudRenderCallback.EVENT.register(VisualRenderer::render);
    }

    public static void toggle(String path) {
        Identifier id = Identifier.of("visualmod", path);
        if (activeVisuals.contains(id)) {
            activeVisuals.remove(id);
        } else {
            activeVisuals.add(id);
        }
    }

    public static void clear() {
        activeVisuals.clear();
    }

    private static void render(DrawContext context, float tickDelta) {
        if (activeVisuals.isEmpty()) return;

        MinecraftClient client = MinecraftClient.getInstance();
        int screenWidth = client.getWindow().getScaledWidth();
        int screenHeight = client.getWindow().getScaledHeight();

        for (Identifier id : activeVisuals) {
            context.getMatrices().push();
            context.setShaderColor(1.0f, 1.0f, 1.0f, 0.8f);
            context.drawTexture(RenderLayer::getGuiTextured, id, 0, 0, 0, 0, screenWidth, screenHeight, screenWidth, screenHeight);
            context.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
            context.getMatrices().pop();
        }
    }
}
