package com.workshopcraft.nodeores.logic;

public record OreEntry(String spec, int weight, String shape, String texture, Integer tint) {
    public OreEntry {
        spec = spec == null ? "" : spec.trim();
        if (weight <= 0) weight = 1;
        if (weight > 10000) weight = 10000;
        if (shape != null) {
            shape = shape.trim().toLowerCase(java.util.Locale.ROOT);
            if (!shape.equals("ore") && !shape.equals("crystal")) shape = null;
        }
        texture = OreEntries.spriteId(texture);
        if (tint != null && (tint < 0 || tint > 0xFFFFFF)) tint = null;
    }
}
