# Ocean's Delight: Expanded

An extended and updated Fabric port of **Ocean's Delight** — the Farmer's Delight addon that brings the ocean to the table.

> Original mod by [Scouter456](https://github.com/Scouter456/Oceans_Delight) (MIT). This project updates the original Fabric port to Minecraft 26.1/26.2 and expands it with new content. See [Credits](#credits).

## Description

Ocean's Delight adds culinary content based on the creatures of the ocean: squid tentacles, guardian meals, elder guardian roasts, fugu, cod dishes, sea pickle, kelp and seagrass treats — all cooked and prepared through Farmer's Delight's cutting board and cooking pot.

This expanded version updates the original port to the 26.x generation (Fabric Loader 0.19.x, Fabric API, Java 25, data-driven items/advancements) and adds entirely new content on top.

## What's new in the Expanded version

Compared to the original Ocean's Delight:

- **Dolphin Treats** — cook cod, wheat and dried kelp into treats; feed a dolphin to grant it Speed and Regeneration
- **Salt** — boil kelp and seagrass in the cooking pot; used as an ingredient in new recipes
- **Squid Ink Pasta** — raw pasta, cut tentacles and an ink sac
- **Fish and Chips** — cod, potato and salt
- **Turtle Egg Omelette** — turtle egg, egg and tomato (now with salt)
- **Fishing loot** — squid tentacles can be caught while fishing (about 1 in 8 catches)
- **Advancements** — a full Ocean's Delight advancement tree: Squid on the Line, Making a Splash, Sea Salt, Ink-credible Pasta, Ocean's Takeaway, Turtle Power
- Updated for MC **26.1** and **26.2** (separate builds/branches), Java 25, modern recipe JSON format, client item definitions, data-driven render types

## Requirements

- Minecraft **26.2** (branch `main`/`26.2`) or **26.1 / 26.1.1 / 26.1.2** (branch `26.1`)
- Fabric Loader >= 0.19
- Fabric API (26.2: 0.156.0+26.2, 26.1: 0.155.2+26.1.2)
- Farmer's Delight (Refabricated) >= 26.2-3.6.15 / >= 26.1-3.6.15
- Java 25

## Building

Each branch is a standalone project pinned to its Minecraft version.

```sh
# on the branch you want to build
JAVA_HOME=/path/to/jdk25 ./gradlew build
```

The mod jar lands in `build/libs/oceansdelight-expanded-<version>.jar`.

## Branches

- `main` / `26.2` — Minecraft 26.2
- `26.1` — Minecraft 26.1 / 26.1.1 / 26.1.2

## Credits

- **Scouter456** — original Ocean's Delight mod ([source](https://github.com/Scouter456/Oceans_Delight)), MIT licensed
- **lyricalfrog3** — 26.x update, port maintenance and expanded content

## License

MIT. See [LICENSE](LICENSE).
