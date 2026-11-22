package com.workshopcraft.nodeores.logic;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class OreEntries {
    private OreEntries() {}

    public static JsonArray defaultJson() {
        JsonArray array = new JsonArray();
        array.add("c:ores/iron");
        array.add("c:ores/copper");
        return array;
    }

    public static List<OreEntry> defaults() {
        return parse(defaultJson());
    }

    public static List<OreEntry> parse(JsonElement element) {
        List<OreEntry> out = new ArrayList<>();
        if (element == null || element.isJsonNull()) return defaults();
        if (element.isJsonArray()) {
            for (JsonElement child : element.getAsJsonArray()) add(out, child);
            return out;
        }
        add(out, element);
        return out;
    }

    public static OreLook pick(List<OreLook> looks, int roll) {
        if (looks == null || looks.isEmpty()) return OreLook.NONE;
        int total = 0;
        for (OreLook look : looks) total += look.weight();
        if (total <= 0) return looks.get(0);
        int cursor = Math.floorMod(roll, total);
        for (OreLook look : looks) {
            cursor -= look.weight();
            if (cursor < 0) return look;
        }
        return looks.get(looks.size() - 1);
    }

    public static String spriteId(String texture) {
        if (texture == null) return null;
        String trimmed = texture.trim();
        if (trimmed.isEmpty()) return null;
        if (trimmed.endsWith(".png")) trimmed = trimmed.substring(0, trimmed.length() - 4);
        int colon = trimmed.indexOf(':');
        if (colon <= 0 || colon == trimmed.length() - 1) return null;
        String path = trimmed.substring(colon + 1);
        if (path.startsWith("textures/")) path = path.substring("textures/".length());
        if (path.isEmpty() || path.indexOf(' ') >= 0 || path.indexOf(':') >= 0) return null;
        return trimmed.substring(0, colon).toLowerCase(Locale.ROOT) + ":" + path;
    }

    private static void add(List<OreEntry> out, JsonElement element) {
        if (element == null || element.isJsonNull()) return;
        if (element.isJsonPrimitive()) {
            JsonPrimitive primitive = element.getAsJsonPrimitive();
            if (!primitive.isString()) return;
            String spec = primitive.getAsString().trim();
            if (!spec.isEmpty()) out.add(new OreEntry(spec, 1, null, null, null));
            return;
        }
        if (!element.isJsonObject()) return;
        JsonObject object = element.getAsJsonObject();
        String spec = text(object, "id");
        if (spec == null) spec = text(object, "block");
        if (spec == null) return;
        int weight = 1;
        if (object.has("weight") && object.get("weight").isJsonPrimitive()) {
            try {
                weight = object.get("weight").getAsInt();
            } catch (RuntimeException ex) {
                return;
            }
        }
        if (weight <= 0) return;
        String shape = text(object, "shape");
        String texture = text(object, "texture");
        Integer tint = tint(object.get("tint"));
        out.add(new OreEntry(spec, weight, shape, texture, tint));
    }

    private static String text(JsonObject object, String key) {
        if (!object.has(key) || object.get(key).isJsonNull() || !object.get(key).isJsonPrimitive()) return null;
        String value = object.get(key).getAsString().trim();
        return value.isEmpty() ? null : value;
    }

    private static Integer tint(JsonElement element) {
        if (element == null || element.isJsonNull() || !element.isJsonPrimitive()) return null;
        JsonPrimitive primitive = element.getAsJsonPrimitive();
        if (primitive.isNumber()) {
            int value = primitive.getAsInt();
            if (value < 0 || value > 0xFFFFFF) return null;
            return value;
        }
        if (!primitive.isString()) return null;
        String text = primitive.getAsString().trim();
        if (text.startsWith("#")) text = text.substring(1);
        if (text.length() == 8) text = text.substring(2);
        if (text.length() != 6) return null;
        try {
            return Integer.parseInt(text, 16);
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}
