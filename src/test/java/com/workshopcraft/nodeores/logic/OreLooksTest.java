package com.workshopcraft.nodeores.logic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OreLooksTest {
    @Test
    void picksBuiltinMoundsCrystalShardsOrATintedShape() {
        assertEquals("diamond", OreLooks.kind("minecraft:diamond_ore", null, null, null));
        assertEquals("emerald", OreLooks.kind("minecraft:emerald_ore", null, null, null));
        assertEquals("redstone", OreLooks.kind("minecraft:redstone_ore", null, null, null));
        assertEquals("lapis", OreLooks.kind("minecraft:lapis_ore", null, null, null));
        assertEquals("crystal", OreLooks.kind("minecraft:amethyst_block", null, null, null));
        assertEquals("crystal", OreLooks.kind("homebound:warp_crystal_ore", null, null, null));
        assertEquals("custom_crystal", OreLooks.kind("homebound:warp_crystal_ore", "crystal", null, 0x7F5CFF));
        assertEquals("rocky", OreLooks.kind("minecraft:amethyst_block", "ore", null, null));
        assertEquals("crystal", OreLooks.kind("minecraft:iron_ore", "crystal", null, null));
        assertEquals("custom", OreLooks.kind("minecraft:iron_ore", null, "nodeores:block/cluster_custom", null));
        assertEquals("diamond", OreLooks.kind("minecraft:deepslate_diamond_ore", "ore", null, null));
        assertEquals("custom_crystal", OreLooks.kind("minecraft:diamond_ore", "crystal", "a:block/gem", null));
    }
}
