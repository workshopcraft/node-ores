package com.workshopcraft.nodeores.logic;

public record OreLook(String blockId, String kind, String texture, int tint, int weight, String spec) {
    public static final OreLook NONE = new OreLook("", "rocky", "", -1, 1, "");

    public OreLook {
        blockId = blockId == null ? "" : blockId;
        kind = kind == null || kind.isBlank() ? "rocky" : kind;
        texture = texture == null ? "" : texture;
        spec = spec == null ? "" : spec;
        if (weight <= 0) weight = 1;
    }

    public boolean present() {
        return !blockId.isEmpty();
    }

    public static OreLook auto(String blockId) {
        return new OreLook(blockId, OreLooks.kind(blockId, null, null, null), "", -1, 1, blockId);
    }
}
