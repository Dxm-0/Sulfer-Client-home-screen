package dev.sulfer.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class SulferTitleScreen extends Screen {
    private static final Identifier BG = Identifier.of("sulferclient", "textures/gui/background.png");

    // Theme colours (white, purple, blue, red) - shown as the circles bottom-right
    private static final int[] THEMES = {0xFFE6E6E6, 0xFF7B2FBE, 0xFF1F5FD0, 0xFFB01818};
    private static int theme = 0; // persists while the game is running

    public static int accent() { return THEMES[theme]; }

    private static final String[] LABELS = {"Singleplayer", "Multiplayer", "Options", "Quit Game"};

    public SulferTitleScreen() {
        super(Text.literal("Sulfer Client"));
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }

    // ---- layout helpers (proportions taken from the mockup) ----
    private int btnW() { return (int) (width * 0.377); }
    private int btnH() { return (int) (height * 0.072); }
    private int btnX() { return (width - btnW()) / 2; }
    private int btnY(int i) { return (int) (height * 0.464) + i * (int) (height * 0.0915); }
    private int circR() { return Math.max(5, (int) (width * 0.010)); }
    private int circX(int i) { return (int) (width * (1456.0 / 1672.0)) + i * (int) (width * (50.0 / 1672.0)); }
    private int circY() { return (int) (height * (875.0 / 941.0)); }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        // background
        ctx.drawTexture(RenderPipelines.GUI_TEXTURED, BG, 0, 0, 0f, 0f, width, height, 1920, 1080);

        int accent = THEMES[theme];

        // title
        Text title = Text.literal("SULFER CLIENT").setStyle(Style.EMPTY.withBold(true).withItalic(true));
        int tw = textRenderer.getWidth(title);
        float scale = (width * 0.58f) / tw;
        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().translate(width / 2f, height * 0.31f);
        ctx.getMatrices().scale(scale, scale);
        ctx.drawText(textRenderer, title, -tw / 2, -textRenderer.fontHeight / 2, 0xFFEDEDED, true);
        ctx.getMatrices().popMatrix();

        // buttons
        for (int i = 0; i < LABELS.length; i++) {
            int x = btnX(), y = btnY(i), w = btnW(), h = btnH();
            boolean hover = inRect(mouseX, mouseY, x, y, w, h);
            int border = hover ? accent : (accent & 0x00FFFFFF) | 0xAA000000;
            roundedFill(ctx, x, y, w, h, 5, border);
            roundedFill(ctx, x + 1, y + 1, w - 2, h - 2, 4, hover ? 0xE61A1A1A : 0xD90A0A0A);
            ctx.drawCenteredTextWithShadow(textRenderer, LABELS[i], x + w / 2, y + (h - 8) / 2, 0xFFFFFFFF);
        }

        // theme circles
        for (int i = 0; i < THEMES.length; i++) {
            int r = circR();
            ring(ctx, circX(i), circY(), r, i == theme ? 2 : 1, THEMES[i]);
            if (inCircle(mouseX, mouseY, circX(i), circY(), r) && i != theme) {
                ring(ctx, circX(i), circY(), r + 2, 1, 0x55FFFFFF);
            }
        }
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() != 0) return super.mouseClicked(click, doubled);
        double mx = click.x();
        double my = click.y();
        MinecraftClient mc = MinecraftClient.getInstance();

        for (int i = 0; i < THEMES.length; i++) {
            if (inCircle(mx, my, circX(i), circY(), circR() + 2)) {
                theme = i;
                return true;
            }
        }
        for (int i = 0; i < LABELS.length; i++) {
            if (inRect(mx, my, btnX(), btnY(i), btnW(), btnH())) {
                switch (i) {
                    case 0 -> mc.setScreen(new SelectWorldScreen(this));
                    case 1 -> mc.setScreen(new MultiplayerScreen(this));
                    case 2 -> mc.setScreen(new OptionsScreen(this, mc.options));
                    case 3 -> mc.scheduleStop();
                }
                return true;
            }
        }
        return super.mouseClicked(click, doubled);
    }

    // ---- drawing utilities ----
    private static boolean inRect(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }

    private static boolean inCircle(double mx, double my, int cx, int cy, int r) {
        double dx = mx - cx, dy = my - cy;
        return dx * dx + dy * dy <= r * r;
    }

    private static void roundedFill(DrawContext ctx, int x, int y, int w, int h, int r, int color) {
        ctx.fill(x, y + r, x + w, y + h - r, color);
        for (int i = 0; i < r; i++) {
            double dy = r - i - 0.5;
            int inset = (int) Math.round(r - Math.sqrt(r * r - dy * dy));
            ctx.fill(x + inset, y + i, x + w - inset, y + i + 1, color);
            ctx.fill(x + inset, y + h - i - 1, x + w - inset, y + h - i, color);
        }
    }

    private static void ring(DrawContext ctx, int cx, int cy, int r, int thick, int color) {
        for (int dy = -r; dy <= r; dy++) {
            int outer = (int) Math.round(Math.sqrt(Math.max(0, r * r - dy * dy)));
            int ir = r - thick;
            if (Math.abs(dy) < ir) {
                int inner = (int) Math.round(Math.sqrt(ir * ir - dy * dy));
                ctx.fill(cx - outer, cy + dy, cx - inner, cy + dy + 1, color);
                ctx.fill(cx + inner, cy + dy, cx + outer, cy + dy + 1, color);
            } else {
                ctx.fill(cx - outer, cy + dy, cx + outer, cy + dy + 1, color);
            }
        }
    }
}
