package com.fireballhitbox;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FireballHitboxConfig {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File FILE = new File("config/fireballhitbox.json");

    public static boolean enabled = true;
    public static boolean largeFireballs = true;
    public static boolean smallFireballs = false;
    public static boolean throughWalls = true;
    public static int colorR = 255;
    public static int colorG = 85;
    public static int colorB = 85;
    public static int colorA = 255;
    public static float lineWidth = 4.6f;
    public static float inflation = 0.0f;

    private static class Data {
        boolean enabled = FireballHitboxConfig.enabled;
        boolean largeFireballs = FireballHitboxConfig.largeFireballs;
        boolean smallFireballs = FireballHitboxConfig.smallFireballs;
        boolean throughWalls = FireballHitboxConfig.throughWalls;
        int colorR = FireballHitboxConfig.colorR;
        int colorG = FireballHitboxConfig.colorG;
        int colorB = FireballHitboxConfig.colorB;
        int colorA = FireballHitboxConfig.colorA;
        float lineWidth = FireballHitboxConfig.lineWidth;
        float inflation = FireballHitboxConfig.inflation;
    }

    public static FireballHitboxConfig load() {
        FireballHitboxConfig cfg = new FireballHitboxConfig();
        if (FILE.exists()) {
            try (FileReader reader = new FileReader(FILE)) {
                Data d = GSON.fromJson(reader, Data.class);
                if (d != null) {
                    enabled = d.enabled;
                    largeFireballs = d.largeFireballs;
                    smallFireballs = d.smallFireballs;
                    throughWalls = d.throughWalls;
                    colorR = d.colorR;
                    colorG = d.colorG;
                    colorB = d.colorB;
                    colorA = d.colorA;
                    lineWidth = d.lineWidth;
                    inflation = d.inflation;
                }
            } catch (IOException ignored) {
            }
        } else {
            save();
        }
        return cfg;
    }

    public static void save() {
        File parent = FILE.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
        try (FileWriter writer = new FileWriter(FILE)) {
            GSON.toJson(new Data(), writer);
        } catch (IOException ignored) {
        }
    }
}
