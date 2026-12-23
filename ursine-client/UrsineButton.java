package com.ursine;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.PressableWidget;
import net.minecraft.text.Text;

public class UrsineButton extends PressableWidget {
    private final Runnable action;

    public UrsineButton(int x, int y, int w, String label, Runnable action) {
        super(x, y, w, 20, Text.literal(label));
        this.action = action;
    }

    @Override
    public void onPress() { action.run(); }

    @Override
    protected void renderWidget(DrawContext c, int mouseX, int mouseY, float delta) {
        boolean on = isSelected();
        c.fill(getX(), getY(), getX() + width, getY() + height, on ? 0xE0E8552D : 0xA0101018);
        c.fill(getX(), getY() + height - 1, getX() + width, getY() + height, 0xFFE8552D);
        c.drawCenteredTextWithShadow(MinecraftClient.getInstance().textRenderer,
                getMessage(), getX() + width / 2, getY() + 6, 0xFFFFFFFF);
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {
        appendDefaultNarrations(builder);
    }
}
