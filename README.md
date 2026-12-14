[![](https://cdn.modrinth.com/data/cached_images/1bffca6484c864e8d6e3b2c35a5983ec367b6a29.png)](https://discord.gg/tUBAaKPut4)
[![](https://cdn.modrinth.com/data/cached_images/48679661883a8572b1d51d0ffea02c3c45d68126.png)](https://patreon.com/village_of_mods)                                                          
[![](https://cdn.modrinth.com/data/cached_images/62fa91ce9990762a42bf1b6ff2e7afee6e8c2be1.png)](https://www.youtube.com/channel/UCMqkL-SySug592UKcv8r29Q)
[![](https://cdn.modrinth.com/data/cached_images/b14d7eab6d9231b70c42707a205298b62dcdca7e.png)](https://modrinth.com/mod/client-update-suppressor-cus/versions)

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
