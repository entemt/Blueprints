package org.ente.blueprints.client;

import net.fabricmc.api.ClientModInitializer;

public class BlueprintsClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        KeyBindings.register();
        KeyInputHandler.register();
    }
}
