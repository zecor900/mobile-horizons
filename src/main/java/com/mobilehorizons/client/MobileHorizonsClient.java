package com.mobilehorizons.client;

import com.mobilehorizons.core.LodCache;
import net.fabricmc.api.ClientModInitializer;

public class MobileHorizonsClient implements ClientModInitializer {
    private final LodCache lodCache = new LodCache();
    private final LodRenderer lodRenderer = new LodRenderer(lodCache);

    @Override
    public void onInitializeClient() {
        lodRenderer.renderWindow(0, 0);
    }
}
