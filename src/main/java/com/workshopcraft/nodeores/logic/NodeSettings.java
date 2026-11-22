package com.workshopcraft.nodeores.logic;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.workshopcraft.nodeores.NodeOres;
import com.workshopcraft.nodeores.node.NodeLogic;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class NodeSettings {
    public static final float DEFAULT_BASE_HARDNESS = 18.0F;
    private static final float MAX_BASE_HARDNESS = 1000.0F;
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static Path configDir = Path.of("config");
    private static volatile Data current = new Data().normalized();

    private NodeSettings() {}

    public static final class Data {
        public JsonElement ores = OreEntries.defaultJson();
        private transient List<OreEntry> parsed = OreEntries.defaults();
        public int spawnIntervalSeconds = 600;
        public int growthSeconds = 600;
        public int clustersPerSpawnMin = 1;
        public int clustersPerSpawnMax = 2;
        public int maxClusters = 4;
        public int worldgenOneIn = 32;
        public float baseHardness = DEFAULT_BASE_HARDNESS;
        public List<String> baseBonus = new ArrayList<>(List.of("minecraft:cobblestone|4"));

        public Data normalized() {
            if (ores == null || ores.isJsonNull()) ores = OreEntries.defaultJson();
            parsed = OreEntries.parse(ores);
            if (baseBonus == null) baseBonus = new ArrayList<>(List.of("minecraft:cobblestone|4"));
            else {
                List<String> cleaned = new ArrayList<>();
                for (String line : baseBonus) {
                    if (line != null && !line.isBlank()) cleaned.add(line.trim());
                }
                baseBonus = cleaned;
            }
            spawnIntervalSeconds = seconds(spawnIntervalSeconds, 600);
            growthSeconds = seconds(growthSeconds, 600);
            if (clustersPerSpawnMin <= 0) clustersPerSpawnMin = 1;
            if (clustersPerSpawnMax <= 0) clustersPerSpawnMax = 2;
            clustersPerSpawnMin = Math.min(4, clustersPerSpawnMin);
            clustersPerSpawnMax = Math.min(4, clustersPerSpawnMax);
            if (clustersPerSpawnMin > clustersPerSpawnMax) {
                int swap = clustersPerSpawnMin;
                clustersPerSpawnMin = clustersPerSpawnMax;
                clustersPerSpawnMax = swap;
            }
            if (maxClusters <= 0) maxClusters = 4;
            maxClusters = Math.min(4, Math.max(1, maxClusters));
            if (worldgenOneIn <= 0) worldgenOneIn = 32;
            worldgenOneIn = Math.min(100000, worldgenOneIn);
            if (!Float.isFinite(baseHardness) || baseHardness <= 0.0F) baseHardness = DEFAULT_BASE_HARDNESS;
            if (baseHardness > MAX_BASE_HARDNESS) baseHardness = MAX_BASE_HARDNESS;
            return this;
        }

        public List<OreEntry> entries() {
            return parsed == null ? List.of() : parsed;
        }

        public List<String> specs() {
            List<String> out = new ArrayList<>();
            for (OreEntry entry : entries()) out.add(entry.spec());
            return out;
        }
    }

    public record Bonus(String itemId, int count) {}

    public static Data get() {
        return current;
    }

    public static void init(Path dir) {
        configDir = dir == null ? Path.of("config") : dir;
        reload();
    }

    public static void reload() {
        try {
            Files.createDirectories(configDir);
            Path file = configDir.resolve("nodeores.json");
            if (Files.notExists(file)) {
                current = new Data().normalized();
                Files.writeString(file, GSON.toJson(current));
            } else {
                current = parse(Files.readString(file));
            }
        } catch (IOException ex) {
            NodeOres.LOG.warn("Could not read config/nodeores.json, using defaults");
            current = new Data().normalized();
        } finally {
            NodeLogic.invalidateOreCache();
        }
    }

    public static Data parse(String json) {
        if (json == null || json.isBlank()) return new Data().normalized();
        try {
            Data parsed = GSON.fromJson(json, Data.class);
            if (parsed == null) return new Data().normalized();
            return parsed.normalized();
        } catch (RuntimeException ex) {
            return new Data().normalized();
        }
    }

    public static List<Bonus> bonuses(List<String> raw) {
        List<Bonus> out = new ArrayList<>();
        if (raw == null) return out;
        for (String line : raw) {
            if (line == null || line.isBlank()) continue;
            String[] parts = line.split("\\|", 2);
            String id = parts[0].trim();
            if (!id.contains(":")) continue;
            int count = 1;
            if (parts.length == 2) {
                try {
                    count = Integer.parseInt(parts[1].trim());
                } catch (NumberFormatException ex) {
                    continue;
                }
            }
            if (count <= 0) continue;
            if (count > 64 * 16) count = 64 * 16;
            out.add(new Bonus(id, count));
        }
        return out;
    }

    private static int seconds(int value, int fallback) {
        if (value <= 0) return fallback;
        return Math.min(86400, Math.max(10, value));
    }
}
