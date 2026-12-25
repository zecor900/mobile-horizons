package com.mobilehorizons.core;

public class SurfaceLod {
    public final int chunkX;
    public final int chunkZ;
    public final int height;
    public final int colorRgb;

    public SurfaceLod(int chunkX, int chunkZ, int height, int colorRgb) {
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
        this.height = height;
        this.colorRgb = colorRgb;
    }
}
