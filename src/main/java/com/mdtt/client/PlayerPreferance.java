
package com.mdtt.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class PlayerPreferences {

    private static final Gson GSON =
        new GsonBuilder().setPrettyPrinting().create();

    private static final Path FILE =
        FabricLoader.getInstance()
            .getConfigDir()
            .resolve("mdtt-preferences.json");

    public static class Preferences {
        public String preferredGamemode = "MACE";
    }

    public static Preferences load() {
        try {
            if (Files.exists(FILE)) {
                return GSON.fromJson(
                    Files.readString(FILE),
                    Preferences.class
                );
            }
        } catch (Exception e) {
            System.err.println("[MDTT] Could not load preferences: " + e);
        }

        return new Preferences();
    }

    public static void save(Preferences preferences) {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(preferences));
        } catch (IOException e) {
            System.err.println("[MDTT] Could not save preferences: " + e);
        }
    }
}
