package com.mobilehorizons.client;

import com.mobilehorizons.core.LodCache;
import com.mobilehorizons.core.LodConfig;

public class LodRenderer {
    private final LodCache cache;

    public LodRenderer(LodCache cache) {
        this.cache = cache;
    }

    public void renderWindow(int centerChunkX, int centerChunkZ) {
        if (!LodConfig.enableFogBlend && !LodConfig.enableSkirts) {
            return;
        }
        cache.size();
    }
}
