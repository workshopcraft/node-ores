# Config

`config/nodeores.json` is created the first time the game starts. The written file has no comments. The examples below are documentation, not the default file. The default list is iron and copper only.

```json
{
  "ores": ["c:ores/iron", "c:ores/copper"],
  "spawnIntervalSeconds": 600,
  "growthSeconds": 600,
  "clustersPerSpawnMin": 1,
  "clustersPerSpawnMax": 2,
  "maxClusters": 4,
  "worldgenOneIn": 32,
  "baseHardness": 18,
  "baseBonus": ["minecraft:cobblestone|4"]
}
```

## Ore entries

Each `ores` entry is either a string or an object. A string is a block id (`minecraft:diamond_ore`) or a block tag (`c:ores/iron`, `#minecraft:iron_ores`). A tag uses the first block that is not deepslate, nether, or end. If `c:ores/<material>` is missing, the mod falls back to `minecraft:<material>_ore` (`quartz` falls back to `minecraft:nether_quartz_ore`).

An object can name any block, including a block from another mod:

| Field | Meaning |
| --- | --- |
| `id` or `block` | Block id or tag. Required. |
| `weight` | Relative chance among entries that resolve to a real block. Default 1. Zero and negative weights are skipped. |
| `shape` | `ore` for the mound, or `crystal` for the tall shard cluster. Omit it and the mod chooses: amethyst, quartz, and ids containing `crystal` use the shard; diamond, emerald, redstone, lapis, iron, copper, and other ores use the mound. |
| `texture` | Block sprite, such as `homebound:block/warp_crystal` or `homebound:textures/block/warp_crystal.png`. A missing sprite uses the generic cluster texture. |
| `tint` | `#RRGGBB` (or a 0–16777215 number). Multiplies the cluster texture. A bad tint is ignored and the entry is kept. |

A texture or a tint switches that cluster to the generic model so the override can be applied in game. Without either, a built-in ore keeps its own PNG: iron, copper, redstone, lapis, diamond, and emerald. Anything else uses the rocky mound, unless the shape is crystal.

An unknown or unloaded block id is skipped with one log warning. It does not crash the game, and the other entries still work. An empty `ores` list places a node that never grows clusters.

Built-in gem ores are not in the default file. Add them when you want them:

```json
{
  "ores": [
    "c:ores/iron",
    "c:ores/copper",
    "c:ores/redstone",
    "c:ores/lapis",
    {"id": "c:ores/diamond", "weight": 1},
    {"id": "c:ores/emerald", "weight": 1}
  ]
}
```

A cluster mines and drops like the block it copies. The pickaxe tier, mining speed, Fortune, Silk Touch, and experience all come from that block. Node Ores does not add a drop of its own. A finished redstone cluster also lights the block for a few seconds when a player hits it or steps on it.

`/nodeores reload` rereads this file. A node that has already chosen an ore keeps that ore, shape, texture, and tint.

## Warp crystal

Homebound can grow a warp crystal on a node without a code change in Node Ores. Node Ores does not own the warp drive or the item. Point an entry at the mod's ore block. The cluster uses the crystal shape, tints the generic crystal texture, and drops whatever that block drops:

```json
{
  "id": "homebound:warp_crystal_ore",
  "weight": 1,
  "shape": "crystal",
  "tint": "#7F5CFF"
}
```

Add `"texture": "homebound:block/warp_crystal"` when that sprite exists. If `homebound:warp_crystal_ore` is not loaded, the entry is skipped and the log says so. `/nodeores place homebound:warp_crystal_ore` only works once that block exists.
