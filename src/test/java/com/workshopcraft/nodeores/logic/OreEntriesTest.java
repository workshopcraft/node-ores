package com.workshopcraft.nodeores.logic;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class OreEntriesTest {
    @Test
    void weightedPickWrapsAcrossTheTotal() {
        OreLook iron = new OreLook("minecraft:iron_ore", "iron", "", -1, 1, "c:ores/iron");
        OreLook copper = new OreLook("minecraft:copper_ore", "copper", "", -1, 3, "c:ores/copper");
        List<OreLook> looks = List.of(iron, copper);
        assertEquals("minecraft:iron_ore", OreEntries.pick(looks, 0).blockId());
        assertEquals("minecraft:copper_ore", OreEntries.pick(looks, 1).blockId());
        assertEquals("minecraft:copper_ore", OreEntries.pick(looks, 3).blockId());
        assertEquals("minecraft:iron_ore", OreEntries.pick(looks, 4).blockId());
        assertEquals("", OreEntries.pick(List.of(), 3).blockId());
    }

    @Test
    void spriteIdsDropTheTexturesFolderAndThePngSuffix() {
        assertEquals("homebound:block/warp_crystal", OreEntries.spriteId("homebound:textures/block/warp_crystal.png"));
        assertEquals("nodeores:block/cluster_custom", OreEntries.spriteId("nodeores:block/cluster_custom"));
        assertNull(OreEntries.spriteId("warp_crystal"));
        assertNull(OreEntries.spriteId(" "));
        assertNull(OreEntries.spriteId(null));
    }
}
