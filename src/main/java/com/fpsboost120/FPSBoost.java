package com.fpsboost120;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.Minecraft;

public class FPSBoost implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        Minecraft.getInstance().options
            .framerateLimit().set(120);
    }
}
