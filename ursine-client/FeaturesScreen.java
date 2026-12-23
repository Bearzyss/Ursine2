package com.ursine;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class FeaturesScreen extends Screen {
    public FeaturesScreen() { super(Text.literal("Ursine Features")); }

    @Override
    protected void init() {
        int y = height / 4 + 24;
        for (String name : Features.NAMES) {
            String label = name + (Features.on(name) ? ": ON" : ": OFF");
            addDrawableChild(new UrsineButton(width / 2 - 75, y, 150, label, () -> {
                Features.toggle(name);
                clearAndInit();
            }));
            y += 24;
        }
    }

    @Override
    public void renderBackground(DrawContext c, int mouseX, int mouseY, float delta) {
        c.fill(0, 0, width, height, 0x90080705);
        c.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 4, 0xFFE8552D);
    }

    @Override
    public boolean keyPressed(int key, int scanCode, int modifiers) {
        if (key == GLFW.GLFW_KEY_RIGHT_SHIFT) {
            close();
            return true;
        }
        return super.keyPressed(key, scanCode, modifiers);
    }

    @Override
    public boolean shouldPause() { return false; }
}
