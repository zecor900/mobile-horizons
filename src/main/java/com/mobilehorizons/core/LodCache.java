package com.mobilehorizons.core;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LodCache {
    private final Map<Long, SurfaceLod> entries = new ConcurrentHashMap<>();

    public static long key(int chunkX, int chunkZ) {
        return (((long) chunkX) << 32) ^ (chunkZ & 0xffffffffL);
    }

    public void put(SurfaceLod lod) {
        if (!LodConfig.enableCache || lod == null) {
            return;
        }
        entries.put(key(lod.chunkX, lod.chunkZ), lod);
    }

    public SurfaceLod get(int chunkX, int chunkZ) {
        if (!LodConfig.enableCache) {
            return null;
        }
        return entries.get(key(chunkX, chunkZ));
    }

    public void clear() {
        entries.clear();
    }

    public int size() {
        return entries.size();
    }
}
