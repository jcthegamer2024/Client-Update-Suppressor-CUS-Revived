package net.villagerzock.cus.modmenu;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;
import net.villagerzock.cus.config.CusConfig;

import java.util.ArrayList;
import java.util.List;

public class NoteBlockUpdateSuppressorModMenu implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        if (!FabricLoader.getInstance().isModLoaded("cloth-config")) {
            return ModMenuApi.super.getModConfigScreenFactory();
        }

        return parent -> {
            CusConfig.Settings settings = CusConfig.settings();
            ConfigBuilder builder = ConfigBuilder.create()
                    .setParentScreen(parent)
                    .setTitle(Component.translatable("title.cus.config"));
            var entries = builder.entryBuilder();
            var general = builder.getOrCreateCategory(Component.translatable("category.cus.general"));

            var servers = entries.startStrList(Component.translatable("entry.cus.servers"),
                            new ArrayList<>(settings.serverList()))
                    .setDefaultValue(List.of())
                    .setTooltip(Component.translatable("entry.cus.servers.desc"))
                    .build();
            var blocks = entries.startStrList(Component.translatable("entry.cus.blocks"),
                            new ArrayList<>(settings.blockList()))
                    .setDefaultValue(CusConfig.DEFAULT_BLOCKS)
                    .setTooltip(Component.translatable("entry.cus.blocks.desc"))
                    .build();
            general.addEntry(servers);
            general.addEntry(blocks);
            builder.setSavingRunnable(() -> CusConfig.save(new CusConfig.Settings(servers.getValue(), blocks.getValue())));
            return builder.build();
        };
    }
}
