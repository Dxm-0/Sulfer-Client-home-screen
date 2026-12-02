package dev.sulfer.client;

import net.fabricmc.api.ClientModInitializer;

public class SulferClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("[Sulfer Client] loaded");
    }
}
