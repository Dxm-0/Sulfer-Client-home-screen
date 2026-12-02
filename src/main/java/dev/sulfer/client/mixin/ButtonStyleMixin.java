package dev.sulfer.client.mixin;

import dev.sulfer.client.SulferTheme;
import dev.sulfer.client.SulferTitleScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.PressableWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PressableWidget.class)
public abstract class ButtonStyleMixin {
    @Inject(method = "renderWidget", at = @At("HEAD"), cancellable = true)
    private void sulfer$button(DrawContext ctx, int mx, int my, float delta, CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.currentScreen == null || !SulferTheme.isThemed(mc.currentScreen)) return;

        PressableWidget w = (PressableWidget) (Object) this;
        int x = w.getX(), y = w.getY(), bw = w.getWidth(), bh = w.getHeight();
        boolean hover = w.isHovered() || w.isFocused();
        int accent = SulferTitleScreen.accent();
        int border = !w.active ? 0x66777777 : hover ? accent : (accent & 0x00FFFFFF) | 0xAA000000;

        SulferTheme.roundedFill(ctx, x, y, bw, bh, 5, border);
        SulferTheme.roundedFill(ctx, x + 1, y + 1, bw - 2, bh - 2, 4, hover && w.active ? 0xE61A1A1A : 0xD90A0A0A);
        ctx.drawCenteredTextWithShadow(mc.textRenderer, w.getMessage(), x + bw / 2, y + (bh - 8) / 2,
                w.active ? 0xFFFFFFFF : 0xFF777777);
        ci.cancel();
    }
}
