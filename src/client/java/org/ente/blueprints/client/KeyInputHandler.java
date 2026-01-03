package org.ente.blueprints.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

public class KeyInputHandler {
    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (KeyBindings.CONFIG_KEY.wasPressed()) {
                onKeyPressed(client);
            }
        });
    }

    private static void onKeyPressed(MinecraftClient client) {
        client.setScreen(new BlueprintMenuScreen());
    }
}
