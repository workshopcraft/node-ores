package com.workshopcraft.nodeores.logic;

public final class OreLooks {
    private OreLooks() {}

    public static String kind(String blockId, String shape, String texture, Integer tint) {
        boolean styled = (texture != null && !texture.isBlank()) || tint != null;
        boolean crystal = "crystal".equals(shape) || (shape == null && Kinds.prefersCrystal(blockId));
        if ("ore".equals(shape)) crystal = false;
        if (styled) return crystal ? "custom_crystal" : "custom";
        if (crystal) {
            String builtin = Kinds.ofBlockId(blockId);
            if (isBuiltin(builtin) && !"crystal".equals(shape)) return builtin;
            return "crystal";
        }
        String builtin = Kinds.ofBlockId(blockId);
        if ("crystal".equals(builtin)) return "rocky";
        return builtin;
    }

    public static boolean isBuiltin(String kind) {
        return switch (kind) {
            case "iron", "copper", "redstone", "lapis", "diamond", "emerald" -> true;
            default -> false;
        };
    }
}
