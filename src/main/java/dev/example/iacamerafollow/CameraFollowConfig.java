package dev.example.iacamerafollow;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class CameraFollowConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("ia_camera_follow.json");

    public static boolean aircraftEnabled = true;
    public static boolean boatsEnabled = true;

    private CameraFollowConfig() {}

    public static void load() {
        if (Files.exists(FILE)) {
            try {
                Data data = GSON.fromJson(Files.readString(FILE), Data.class);
                if (data != null) {
                    aircraftEnabled = data.aircraftEnabled;
                    boatsEnabled = data.boatsEnabled;
                }
            } catch (Exception exception) {
                System.err.println("[IA Camera Follow] Could not read config: " + exception.getMessage());
            }
        } else {
            save();
        }
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(new Data(aircraftEnabled, boatsEnabled)));
        } catch (IOException exception) {
            System.err.println("[IA Camera Follow] Could not save config: " + exception.getMessage());
        }
    }

    private record Data(boolean aircraftEnabled, boolean boatsEnabled) {}
}
