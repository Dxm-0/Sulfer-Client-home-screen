package dev.sulfer.client.mixin;

import dev.sulfer.client.SulferTheme;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public class ScreenBackgroundMixin {
    @Inject(method = "renderBackground", at = @At("HEAD"), cancellable = true)
    private void sulfer$background(DrawContext ctx, int mx, int my, float delta, CallbackInfo ci) {
        Screen self = (Screen) (Object) this;
        if (SulferTheme.isThemed(self)) {
            SulferTheme.drawBackground(ctx, self.width, self.height);
            ctx.fill(0, 0, self.width, self.height, 0x55000000);
            ci.cancel();
        }
    }
}
