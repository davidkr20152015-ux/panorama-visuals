package com.example.visualmod;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class VisualMenuScreen extends Screen {
    public VisualMenuScreen() {
        super(Text.literal("Phantom Visuals Menu"));
    }

    @Override
    protected void init() {
        addDrawableChild(new ButtonWidget.Builder(Text.literal("Toggle Visual 1"), button -> VisualRenderer.toggle("visuals/visual1.png"))
            .dimensions(width / 2 - 100, height / 2 - 40, 200, 20).build());

        addDrawableChild(new ButtonWidget.Builder(Text.literal("Toggle Visual 2"), button -> VisualRenderer.toggle("visuals/visual2.png"))
            .dimensions(width / 2 - 100, height / 2 - 10, 200, 20).build());

        addDrawableChild(new ButtonWidget.Builder(Text.literal("Disable All"), button -> VisualRenderer.clear())
            .dimensions(width / 2 - 100, height / 2 + 20, 200, 20).build());
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        drawCenteredTextWithShadow(context, textRenderer, title, width / 2, 20, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }
}
