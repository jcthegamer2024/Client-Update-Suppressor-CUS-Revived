package net.villagerzock.cus.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

public final class CusConfig {
    public static final List<String> DEFAULT_BLOCKS = List.of("minecraft:note_block", "minecraft:tripwire");

    private static final Logger LOGGER = LoggerFactory.getLogger("CUS Revived");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("cus.json");

    private static Settings settings = new Settings(List.of(), DEFAULT_BLOCKS);
    private static Set<Block> blocks = Set.of(Blocks.NOTE_BLOCK, Blocks.TRIPWIRE);
    private static Set<String> servers = Set.of();

    private CusConfig() {
    }

    public static void load() {
        if (Files.notExists(FILE)) {
            return;
        }
        try (Reader reader = Files.newBufferedReader(FILE)) {
            Settings saved = GSON.fromJson(reader, Settings.class);
            if (saved != null) {
                apply(new Settings(
                        saved.serverList() == null ? List.of() : saved.serverList(),
                        saved.blockList() == null ? DEFAULT_BLOCKS : saved.blockList()
                ));
            }
        } catch (IOException | JsonParseException e) {
            LOGGER.warn("Could not read CUS Revived settings from {}", FILE, e);
        }
    }

    public static Settings settings() {
        return settings;
    }

    public static void save(Settings updated) {
        apply(updated);
        try {
            Files.createDirectories(FILE.getParent());
            try (Writer writer = Files.newBufferedWriter(FILE)) {
                GSON.toJson(settings, writer);
            }
        } catch (IOException e) {
            LOGGER.warn("Could not save CUS Revived settings to {}", FILE, e);
        }
    }

    private static void apply(Settings updated) {
        settings = new Settings(normalizeEntries(updated.serverList()), normalizeEntries(updated.blockList()));
        servers = Set.copyOf(settings.serverList());
        Set<String> blockIds = Set.copyOf(settings.blockList());
        blocks = BuiltInRegistries.BLOCK.stream()
                .filter(block -> {
                    var id = BuiltInRegistries.BLOCK.getKey(block);
                    return blockIds.contains(id.toString()) || blockIds.contains(id.getPath())
                            && id.getNamespace().equals("minecraft");
                })
                .collect(Collectors.toUnmodifiableSet());
    }

    private static List<String> normalizeEntries(List<String> entries) {
        return entries.stream()
                .filter(entry -> entry != null && !entry.isBlank())
                .map(CusConfig::normalize)
                .distinct()
                .toList();
    }

    private static String normalize(String value) {
        return value.strip().toLowerCase(Locale.ROOT);
    }

    public static boolean suppresses(Block block) {
        if (!blocks.contains(block)) {
            return false;
        }

        ServerData server = Minecraft.getInstance().getCurrentServer();
        return server != null && (block == Blocks.NOTE_BLOCK || servers.contains(normalize(server.ip)));
    }

    public record Settings(List<String> serverList, List<String> blockList) {
    }
}
