package com.ursine;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.Properties;

public final class Features {
    public static final String[] NAMES = {"CPS", "FPS", "Coordinates"};
    private static final Properties SETTINGS = new Properties();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("ursine.properties");
    private static final ArrayDeque<Long> LEFT = new ArrayDeque<>(), RIGHT = new ArrayDeque<>();

    static {
        if (Files.exists(FILE)) {
            try (var in = Files.newInputStream(FILE)) { SETTINGS.load(in); }
            catch (IOException ignored) { }
        }
    }

    public static boolean on(String name) { return Boolean.parseBoolean(SETTINGS.getProperty(name)); }

    public static void toggle(String name) {
        SETTINGS.setProperty(name, String.valueOf(!on(name)));
        try (var out = Files.newOutputStream(FILE)) { SETTINGS.store(out, "Ursine Client"); }
        catch (IOException ignored) { }
    }

    public static void click(int button) {
        if (button == 0) LEFT.add(Util.getMeasuringTimeMs());
        if (button == 1) RIGHT.add(Util.getMeasuringTimeMs());
    }

    private static int cps(ArrayDeque<Long> clicks) {
        long cutoff = Util.getMeasuringTimeMs() - 1000;
        while (!clicks.isEmpty() && clicks.peek() < cutoff) clicks.poll();
        return clicks.size();
    }

    public static void renderHud(DrawContext c) {
        MinecraftClient mc = MinecraftClient.getInstance();
        int left = cps(LEFT), right = cps(RIGHT);
        if (mc.player == null || mc.options.hudHidden || mc.getDebugHud().shouldShowDebugHud()) return;
        int y = 4;
        if (on("CPS")) y = line(c, "CPS: " + left + " | " + right, y);
        if (on("FPS")) y = line(c, "FPS: " + mc.getCurrentFps(), y);
        if (on("Coordinates")) line(c, "XYZ: " + mc.player.getBlockPos().toShortString(), y);
    }

    private static int line(DrawContext c, String text, int y) {
        var font = MinecraftClient.getInstance().textRenderer;
        c.fill(4, y, 10 + font.getWidth(text), y + 13, 0xA0101018);
        c.fill(4, y, 5, y + 13, 0xFFE8552D);
        c.drawTextWithShadow(font, text, 8, y + 3, 0xFFFFFFFF);
        return y + 15;
    }
}
