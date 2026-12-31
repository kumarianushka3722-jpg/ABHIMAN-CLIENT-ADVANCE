package com.abhiman.anticheat.gui;

import com.abhiman.anticheat.ABHimanAntiCheat;
import com.abhiman.anticheat.config.ModConfig;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ToggleButtonWidget;
import net.minecraft.client.util.Window;
import net.minecraft.text.Text;

public class ABHimanConfigScreen extends Screen {
    private final Screen parent;
    private final ModConfig config = ABHimanAntiCheat.config;

    private ToggleButtonWidget autoMaceToggle;
    private ToggleButtonWidget autoCPvPToggle;

    public ABHimanConfigScreen(Screen parent) {
        super(Text.literal("ABHiman Anti-Cheat Config"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int centerX = width / 2;
        int buttonWidth = 200;
        int buttonHeight = 20;

        autoMaceToggle = new ToggleButtonWidget(centerX - buttonWidth / 2, 60, buttonWidth, buttonHeight,
            Text.literal("Auto Mace PvP: " + (config.autoMacePvPEnabled ? "ON" : "OFF")),
            (button, isOn) -> {
                config.autoMacePvPEnabled = isOn;
                button.setMessage(Text.literal("Auto Mace PvP: " + (isOn ? "ON" : "OFF")));
                config.save();
            });
        autoMaceToggle.setIsOn(config.autoMacePvPEnabled);

        autoCPvPToggle = new ToggleButtonWidget(centerX - buttonWidth / 2, 90, buttonWidth, buttonHeight,
            Text.literal("Auto CPvP: " + (config.autoCPvPEnabled ? "ON" : "OFF")),
            (button, isOn) -> {
                config.autoCPvPEnabled = isOn;
                button.setMessage(Text.literal("Auto CPvP: " + (isOn ? "ON" : "OFF")));
                config.save();
            });
        autoCPvPToggle.setIsOn(config.autoCPvPEnabled);

        ButtonWidget doneButton = ButtonWidget.builder(Text.literal("Done"), btn -> {
            client.setScreen(parent);
        }).dimensions(centerX - 100, height - 40, 200, 20).build();

        addDrawableChild(autoMaceToggle);
        addDrawableChild(autoCPvPToggle);
        addDrawableChild(doneButton);
    }

    @Override
    public void onClose() {
        config.save();
        client.setScreen(parent);
    }
}