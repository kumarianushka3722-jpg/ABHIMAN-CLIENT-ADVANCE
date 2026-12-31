package com.abhiman.anticheat.config;

import com.abhiman.anticheat.ABHimanAntiCheat;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ModConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final Path configDir;
    private final Path configFile;

    public boolean autoMacePvPEnabled = true;
    public boolean autoCPvPEnabled = false;
    public double maceReach = 3.0;
    public double cpvpReach = 3.0;
    public int cpvpDetonateDelay = 1000;
    public boolean preciseAiming = true;

    public ModConfig() {
        this.configDir = Paths.get("config", ABHimanAntiCheat.MOD_ID);
        this.configFile = configDir.resolve("config.json");
    }

    public void load() {
        try {
            if (!Files.exists(configDir)) {
                Files.createDirectories(configDir);
            }
            if (Files.exists(configFile)) {
                try (FileReader reader = new FileReader(configFile.toFile())) {
                    JsonObject obj = JsonParser.parseReader(reader).getAsJsonObject();
                    this.autoMacePvPEnabled = obj.has("autoMacePvPEnabled") && obj.get("autoMacePvPEnabled").getAsBoolean();
                    this.autoCPvPEnabled = obj.has("autoCPvPEnabled") && obj.get("autoCPvPEnabled").getAsBoolean();
                    this.maceReach = obj.has("maceReach") && obj.get("maceReach").isJsonPrimitive() ? obj.get("maceReach").getAsDouble() : 3.0;
                    this.cpvpReach = obj.has("cpvpReach") && obj.get("cpvpReach").isJsonPrimitive() ? obj.get("cpvpReach").getAsDouble() : 3.0;
                    this.cpvpDetonateDelay = obj.has("cpvpDetonateDelay") ? obj.get("cpvpDetonateDelay").getAsInt() : 1000;
                    this.preciseAiming = obj.has("preciseAiming") && obj.get("preciseAiming").getAsBoolean();
                }
            } else {
                save();
            }
        } catch (IOException e) {
            ABHimanAntiCheat.LOGGER.error("Failed to load config", e);
        }
    }

    public void save() {
        try {
            if (!Files.exists(configDir)) {
                Files.createDirectories(configDir);
            }
            JsonObject obj = new JsonObject();
            obj.addProperty("autoMacePvPEnabled", autoMacePvPEnabled);
            obj.addProperty("autoCPvPEnabled", autoCPvPEnabled);
            obj.addProperty("maceReach", maceReach);
            obj.addProperty("cpvpReach", cpvpReach);
            obj.addProperty("cpvpDetonateDelay", cpvpDetonateDelay);
            obj.addProperty("preciseAiming", preciseAiming);
            try (FileWriter writer = new FileWriter(configFile.toFile())) {
                GSON.toJson(obj, writer);
            }
        } catch (IOException e) {
            ABHimanAntiCheat.LOGGER.error("Failed to save config", e);
        }
    }
}