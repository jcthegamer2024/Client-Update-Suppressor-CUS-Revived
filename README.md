# CUS Revived

CUS Revived keeps client-side neighbor updates from changing the block states used by custom blocks on servers running plugins such as Nexo, ItemsAdder, and Oraxen. Server block updates and interactions work normally.

## Install

Use the CUS Revived jar that matches your Minecraft version and install it in your Fabric client's `mods` folder. Builds are available for Minecraft 1.21.4, 1.21.10, 1.21.11, 26.1, 26.2, 26.3, and 26.4. Use Fabric Loader 0.20.1 or newer.

Note block suppression is enabled by default on multiplayer servers. Tripwire suppression is enabled for addresses in the server list. With Mod Menu and Cloth Config installed, edit server addresses and block IDs in the CUS Revived settings screen. You can also edit `config/cus.json` while the game is closed. Use the same address (including any port) that you enter when connecting.

```json
{
  "serverList": ["example.org"],
  "blockList": ["minecraft:note_block", "minecraft:tripwire"]
}
```

## Build

Use JDK 25 to run Gradle. The wrapper defaults to Minecraft 26.4. Pass the exact version to build a jar for a different release.

```sh
./gradlew build -Pminecraft_version=1.21.11
```

Find the matching `cus-revived-1.2+mc<VERSION>.jar` under `build/libs`. Minecraft 1.21.x builds target Java 21 and Minecraft 26.x builds target Java 25.
