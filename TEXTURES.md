# Textures

Every texture is a plain 16x16 PNG. Replace the file and restart the game. They live in `src/main/resources/assets/nodeores/textures/block/`.

| File | Use |
| --- | --- |
| `node_base.png` | Stone outcrop. All four corners, every face. |
| `cluster_iron.png` | Iron mound, all three growth stages. |
| `cluster_copper.png` | Copper mound. |
| `cluster_redstone.png` | Redstone mound. |
| `cluster_lapis.png` | Lapis mound. |
| `cluster_diamond.png` | Diamond mound. |
| `cluster_emerald.png` | Emerald mound. |
| `cluster_rocky.png` | Other rocky ores, such as coal and gold. |
| `cluster_crystal.png` | Crystal shape for amethyst, quartz, and other crystal ids that do not set a tint or texture. |
| `cluster_custom.png` | Generic mound used when an entry sets a texture or a tint and the shape is ore. White flecks so a tint stays readable. |
| `cluster_custom_crystal.png` | Generic crystal shape for a tinted or custom-textured crystal, including the warp-crystal example. |

Built-in ores use the simple mound models. `cluster_crystal` and `cluster_custom_crystal` use the taller shard models. A config entry can override the texture or the tint; see `CONFIG.md`. The node still stores the real block id, and that block controls the drops.
