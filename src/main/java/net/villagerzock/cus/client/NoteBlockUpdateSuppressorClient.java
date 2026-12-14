package net.villagerzock.cus.client;

import net.fabricmc.api.ClientModInitializer;
import net.villagerzock.cus.config.CusConfig;

public class NoteBlockUpdateSuppressorClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        CusConfig.load();
    }
}
