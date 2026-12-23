package com.lowrender;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class LowRender {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("lowrender.txt");
    // 0 = only the player's chunk, 1 = 3x3 chunks, -1 = off
    private static volatile int radius = load();

    private static int load() {
        try {
            int value = Integer.parseInt(Files.readString(FILE).trim());
            return value == 0 || value == 1 ? value : -1;
        } catch (IOException | NumberFormatException e) {
            return -1;
        }
    }

    // Vanilla stays at 2 underneath; if it was changed elsewhere, the mod steps aside
    private static boolean active() {
        return radius >= 0 && Minecraft.getInstance().options.renderDistance().get() == 2;
    }

    public static int getDistance() {
        return active() ? radius : Minecraft.getInstance().options.renderDistance().get();
    }

    public static void setDistance(int value) {
        radius = value < 2 ? value : -1;
        Minecraft.getInstance().options.renderDistance().set(Math.max(value, 2));
    }

    public static void apply() {
        try {
            Files.writeString(FILE, Integer.toString(radius));
        } catch (IOException e) {
            e.printStackTrace();
        }
        Minecraft mc = Minecraft.getInstance();
        mc.options.save();
        mc.levelRenderer.allChanged();
    }

    public static boolean isHidden(int chunkX, int chunkZ) {
        if (!active()) return false;
        Entity camera = Minecraft.getInstance().getCameraEntity();
        if (camera == null) return false;
        return Math.abs(chunkX - (camera.getBlockX() >> 4)) > radius
                || Math.abs(chunkZ - (camera.getBlockZ() >> 4)) > radius;
    }
}
