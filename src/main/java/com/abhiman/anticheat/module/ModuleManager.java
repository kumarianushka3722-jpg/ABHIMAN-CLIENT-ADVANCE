package com.abhiman.anticheat.module;

import com.abhiman.anticheat.ABHimanAntiCheat;
import java.util.HashMap;
import java.util.Map;

public class ModuleManager {
    private final Map<String, Module> modules = new HashMap<>();

    public void registerModule(Module module) {
        modules.put(module.getName(), module);
    }

    public Module getModule(String name) {
        return modules.get(name);
    }

    public void registerModules() {
        registerModule(new AutoMacePvP());
        registerModule(new AutoCPvP());
        ABHimanAntiCheat.LOGGER.info("Registered {} modules", modules.size());
    }

    public void onTick() {
        for (Module module : modules.values()) {
            if (module.isEnabled()) {
                module.onTick();
            }
        }
    }
}