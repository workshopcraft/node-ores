package com.workshopcraft.nodeores.logic;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NodeSettingsTest {
    @Test
    void emptyObjectUsesDefaults() {
        NodeSettings.Data data = NodeSettings.parse("{}");
        assertEquals(List.of("c:ores/iron", "c:ores/copper"), data.specs());
        assertEquals(600, data.spawnIntervalSeconds);
        assertEquals(600, data.growthSeconds);
        assertEquals(1, data.clustersPerSpawnMin);
        assertEquals(2, data.clustersPerSpawnMax);
        assertEquals(4, data.maxClusters);
        assertEquals(32, data.worldgenOneIn);
        assertEquals(NodeSettings.DEFAULT_BASE_HARDNESS, data.baseHardness, 0.001F);
        assertEquals(List.of("minecraft:cobblestone|4"), data.baseBonus);
    }

    @Test
    void baseHardnessClampsBrokenValues() {
        assertEquals(16.0F, NodeSettings.parse("{\"baseHardness\":16}").baseHardness, 0.001F);
        assertEquals(15.5F, NodeSettings.parse("{\"baseHardness\":15.5}").baseHardness, 0.001F);
        assertEquals(NodeSettings.DEFAULT_BASE_HARDNESS, NodeSettings.parse("{\"baseHardness\":0}").baseHardness, 0.001F);
        assertEquals(NodeSettings.DEFAULT_BASE_HARDNESS, NodeSettings.parse("{\"baseHardness\":-4}").baseHardness, 0.001F);
        assertEquals(1000.0F, NodeSettings.parse("{\"baseHardness\":5000}").baseHardness, 0.001F);
    }

    @Test
    void secondsClampAndBlankOresStayEmpty() {
        NodeSettings.Data data = NodeSettings.parse("{\"growthSeconds\":5,\"spawnIntervalSeconds\":100000,\"ores\":[\"  \",\"minecraft:coal_ore\"]}");
        assertEquals(10, data.growthSeconds);
        assertEquals(86400, data.spawnIntervalSeconds);
        assertEquals(List.of("minecraft:coal_ore"), data.specs());
        assertTrue(NodeSettings.parse("{\"ores\":[]}").entries().isEmpty());
    }

    @Test
    void invalidJsonFallsBack() {
        assertEquals(600, NodeSettings.parse("{").growthSeconds);
    }

    @Test
    void objectEntriesKeepWeightShapeTintAndSkipBrokenRows() {
        String json = """
                {"ores":[
                  "c:ores/iron",
                  {"id":"minecraft:diamond_ore","weight":3},
                  {"block":"homebound:warp_crystal_ore","weight":2,"shape":"crystal","tint":"#7F5CFF","texture":"homebound:textures/block/warp_crystal.png"},
                  {"id":"minecraft:coal_ore","weight":0},
                  {"weight":4},
                  {"id":"minecraft:gold_ore","tint":"nope","shape":"shard"}
                ]}
                """;
        List<OreEntry> entries = NodeSettings.parse(json).entries();
        assertEquals(4, entries.size());
        assertEquals("c:ores/iron", entries.get(0).spec());
        assertEquals(1, entries.get(0).weight());
        assertEquals("minecraft:diamond_ore", entries.get(1).spec());
        assertEquals(3, entries.get(1).weight());
        assertEquals("homebound:warp_crystal_ore", entries.get(2).spec());
        assertEquals(2, entries.get(2).weight());
        assertEquals("crystal", entries.get(2).shape());
        assertEquals(0x7F5CFF, entries.get(2).tint());
        assertEquals("homebound:block/warp_crystal", entries.get(2).texture());
        assertEquals("minecraft:gold_ore", entries.get(3).spec());
        assertNull(entries.get(3).tint());
        assertNull(entries.get(3).shape());
    }

    @Test
    void bonusesParseCountAndSkipBrokenLines() {
        List<NodeSettings.Bonus> bonuses = NodeSettings.bonuses(List.of("minecraft:stone|2", "bad", "minecraft:dirt", "minecraft:sand|0", "minecraft:gravel|10000"));
        assertEquals(3, bonuses.size());
        assertEquals("minecraft:stone", bonuses.get(0).itemId());
        assertEquals(2, bonuses.get(0).count());
        assertEquals(1, bonuses.get(1).count());
        assertEquals(64 * 16, bonuses.get(2).count());
        assertTrue(NodeSettings.bonuses(List.of()).isEmpty());
    }
}
