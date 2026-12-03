package dev.sulfer.client;

import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.AddServerScreen;
import net.minecraft.client.gui.screen.multiplayer.DirectConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.world.CreateWorldScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.util.Identifier;

public final class SulferTheme {
    public static final Identifier BG = Identifier.of("sulferclient", "textures/gui/background.png");

    private SulferTheme() {}

    /** Screens that get the Sulfer look. */
    public static boolean isThemed(Screen s) {
        return s instanceof SelectWorldScreen || s instanceof MultiplayerScreen
                || s instanceof CreateWorldScreen || s instanceof AddServerScreen
                || s instanceof DirectConnectScreen;
    }

    public static void drawBackground(DrawContext ctx, int w, int h) {
        ctx.drawTexture(RenderPipelines.GUI_TEXTURED, BG, 0, 0, 0f, 0f, w, h, 1920, 1080);
    }

    public static void roundedFill(DrawContext ctx, int x, int y, int w, int h, int r, int color) {
        ctx.fill(x, y + r, x + w, y + h - r, color);
        for (int i = 0; i < r; i++) {
            double dy = r - i - 0.5;
            int inset = (int) Math.round(r - Math.sqrt(r * r - dy * dy));
            ctx.fill(x + inset, y + i, x + w - inset, y + i + 1, color);
            ctx.fill(x + inset, y + h - i - 1, x + w - inset, y + h - i, color);
        }
    }
}
