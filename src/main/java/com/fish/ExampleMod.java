package com.fish;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class ExampleMod implements ClientModInitializer {

    public static KeyBinding openMenuKey;
    public static boolean isVisible = false;

    @Override
    public void onInitializeClient() {
        // Регистрируем Левый Shift
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.fish.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_LEFT_SHIFT,
                "category.fish.main"
        ));

        // Обработка нажатия
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                isVisible = !isVisible;
            }
        });

        // Отрисовка меню
        HudRenderCallback.EVENT.register(ExampleMod::renderMenu);
    }

    // Метод для рисования прямоугольника
    public static void renderMenu(DrawContext context, RenderTickCounter tickCounter) {
        if (!isVisible) return;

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
