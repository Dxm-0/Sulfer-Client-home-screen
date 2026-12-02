package dev.sulfer.client.mixin;

import dev.sulfer.client.SulferTheme;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.EntryListWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Replaces the dirt/stone list panel + separators with a translucent dark panel. */
@Mixin(EntryListWidget.class)
public abstract class ListBackgroundMixin {
    @Inject(method = "drawMenuListBackground", at = @At("HEAD"), cancellable = true, require = 0)
    private void sulfer$panel(DrawContext ctx, CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.currentScreen != null && SulferTheme.isThemed(mc.currentScreen)) {
            EntryListWidget<?> l = (EntryListWidget<?>) (Object) this;
            ctx.fill(l.getX(), l.getY(), l.getRight(), l.getBottom(), 0x990A0A0A);
            ci.cancel();
        }
    }

    @Inject(method = "drawHeaderAndFooterSeparators", at = @At("HEAD"), cancellable = true, require = 0)
    private void sulfer$noSeparators(DrawContext ctx, CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.currentScreen != null && SulferTheme.isThemed(mc.currentScreen)) ci.cancel();
    }
}
