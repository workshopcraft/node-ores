package com.workshopcraft.nodeores.logic;

import java.util.Locale;

public final class Kinds {
    private Kinds() {}

    public static String ofBlockId(String blockId) {
        if (blockId == null) return "rocky";
        String path = blockId.toLowerCase(Locale.ROOT);
        if (path.contains("redstone")) return "redstone";
        if (path.contains("lapis")) return "lapis";
        if (path.contains("diamond")) return "diamond";
        if (path.contains("emerald")) return "emerald";
        if (path.contains("copper")) return "copper";
        if (path.contains("iron")) return "iron";
        if (prefersCrystal(blockId)) return "crystal";
        return "rocky";
    }

    public static boolean prefersCrystal(String blockId) {
        if (blockId == null) return false;
        String path = blockId.toLowerCase(Locale.ROOT);
        if (path.contains("diamond") || path.contains("emerald") || path.contains("redstone")
                || path.contains("lapis") || path.contains("iron") || path.contains("copper")) {
            return false;
        }
        return path.contains("crystal") || path.contains("amethyst") || path.contains("quartz");
    }
}
