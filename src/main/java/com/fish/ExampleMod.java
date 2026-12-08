package com.fish;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

public class FishMenu {
    public static boolean isVisible = false;

    public static void render(DrawContext context, RenderTickCounter tickCounter) {
        if (!isVisible) return; // Если меню выключено - ничего не рисуем

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.currentScreen != null) return;

        int screenWidth = client.getWindow().getScaledWidth();
        int screenHeight = client.getWindow().getScaledHeight();

        int width = 200;
        int height = 150;
        int x = (screenWidth - width) / 2;
        int y = (screenHeight - height) / 2;

        context.fill(x, y, x + width, y + height, 0xCC000000);
    }
}
