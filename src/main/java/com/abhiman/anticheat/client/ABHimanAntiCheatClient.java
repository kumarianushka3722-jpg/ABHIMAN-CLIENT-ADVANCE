package com.abhiman.anticheat.client;

import com.abhiman.anticheat.ABHimanAntiCheat;
import com.abhiman.anticheat.gui.ABHimanConfigScreen;
import com.abhiman.anticheat.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class ABHimanAntiCheatClient implements ClientModInitializer {
    public static KeyBinding autoCPvPKeybind;

    @Override
    public void onInitializeClient() {
        autoCPvPKeybind = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.abhiman-anti-cheat.keybind.autocpvp",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_EQUAL,
            "category.abhiman-anti-cheat.category.pvp"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (autoCPvPKeybind.wasPressed()) {
                toggleAutoCPvP();
            }
            if (ABHimanAntiCheat.moduleManager != null) {
                ABHimanAntiCheat.moduleManager.onTick();
            }
        });
    }

    private void toggleAutoCPvP() {
        if (ABHimanAntiCheat.moduleManager != null) {
            var module = ABHimanAntiCheat.moduleManager.getModule("Auto CPvP");
            if (module != null) {
                module.toggle();
            }
        }
    }

    public static void openConfigScreen(Screen parent) {
        MinecraftClient.getInstance().setScreen(new ABHimanConfigScreen(parent));
    }
}