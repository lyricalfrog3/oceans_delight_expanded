# Ocean's Delight: Expanded

A Fabric port of **Ocean's Delight** with extra content, for Minecraft 26.1 and 26.2. Ocean's Delight is a Farmer's Delight addon about cooking with the creatures of the ocean.

The original mod adds squid tentacles, guardian and elder guardian meals, fugu, cod, sea pickle, kelp and seagrass recipes, prepared with Farmer's Delight's cutting board and cooking pot. This version brings all of that up to the 26.x generation and adds new content on top:

- **Dolphin Treats**: cook cod, wheat and dried kelp into treats, then feed a dolphin to give it Speed and Regeneration
- **Salt**: boil kelp and seagrass in the cooking pot, then use it in new recipes
- **Fish and Chips**: cod, potato and salt
- **Turtle Egg Omelette**: turtle egg, egg, tomato and salt
- **Fishing**: squid tentacles can be caught while fishing
- **Advancements**: a new tree with six achievements

## Requirements

- Minecraft 26.2 (branch `main`) or 26.1 / 26.1.1 / 26.1.2 (branch `26.1`)
- Fabric Loader 0.19 or newer
- Fabric API (26.2: 0.156.0+26.2, 26.1: 0.155.2+26.1.2)
- Farmer's Delight (Refabricated) 26.2-3.6.15 or newer (26.1: 26.1-3.6.15 or newer)
- Java 25

## Building

Each branch is a complete project pinned to its Minecraft version.

```sh
JAVA_HOME=/path/to/jdk25 ./gradlew build
```

The mod jar is written to `build/libs/oceansdelight-expanded-<version>.jar`.

## Branches

- `main`: Minecraft 26.2
- `26.1`: Minecraft 26.1 / 26.1.1 / 26.1.2

## Credits

Ocean's Delight was created by [Scouter456](https://github.com/Scouter456/Oceans_Delight). The 26.x update, maintenance and expanded content are by lyricalfrog3.

## License

MIT. See [LICENSE](LICENSE).
