package dev.sulfer.client.mixin;

import dev.sulfer.client.SulferTitleScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin {
    @ModifyVariable(method = "setScreen", at = @At("HEAD"), argsOnly = true)
    private Screen sulfer$replaceTitle(Screen screen) {
        if (screen instanceof TitleScreen) {
            return new SulferTitleScreen();
        }
        return screen;
    }
}
