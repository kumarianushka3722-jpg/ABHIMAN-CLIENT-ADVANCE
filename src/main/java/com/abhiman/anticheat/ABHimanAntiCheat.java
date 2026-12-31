package com.abhiman.anticheat;

import com.abhiman.anticheat.config.ModConfig;
import com.abhiman.anticheat.module.ModuleManager;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ABHimanAntiCheat implements ModInitializer {
    public static final String MOD_ID = "abhiman-anti-cheat";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static ModuleManager moduleManager;
    public static ModConfig config;

    @Override
    public void onInitialize() {
        LOGGER.info("ABHiman Anti-Cheat Client initializing...");
        config = new ModConfig();
        config.load();
        moduleManager = new ModuleManager();
        moduleManager.registerModules();
        LOGGER.info("ABHiman Anti-Cheat Client initialized successfully.");
    }
}