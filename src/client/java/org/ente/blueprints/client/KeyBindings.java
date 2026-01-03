package org.ente.blueprints.client;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class KeyBindings {
    public static KeyBinding.Category category = KeyBinding.Category.create(Identifier.of("blueprints"));

    public static KeyBinding CONFIG_KEY;
    public static KeyBinding COPY_PASTE_MAIN_KEY;

    public static void register() {
        CONFIG_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.blueprints.config_key",
                GLFW.GLFW_KEY_B,
                category
                ));

        COPY_PASTE_MAIN_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.blueprints.copy_paste_main_key",
                GLFW.GLFW_KEY_LEFT_CONTROL,
                category
                ));
    }
}
