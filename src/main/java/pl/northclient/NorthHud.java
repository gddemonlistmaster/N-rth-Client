
package pl.northclient;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class NorthHud {

    private static final DateTimeFormatter CLOCK_FORMAT =
            DateTimeFormatter.ofPattern("HH:mm");

    public static void initialize() {

        HudRenderCallback.EVENT.register((graphics, tickCounter) -> {

            Minecraft minecraft = Minecraft.getInstance();

            if (minecraft.player == null || minecraft.options.hideGui) {
                return;
            }

            renderHud(graphics, minecraft);
        });
    }

    private static void renderHud(
            GuiGraphics graphics,
            Minecraft minecraft
    ) {

        int x = 10;
        int y = 10;

        // Background panel
        graphics.fill(
                x, y,
                x + 110, y + 42,
                0xAA111722
        );

        // Accent
        graphics.fill(
                x, y,
                x + 2, y + 42,
                0xFF55AAFF
        );

        // Client name
        graphics.drawString(
                minecraft.font,
                "NORTH",
                x + 10,
                y + 7,
                0xFF55AAFF
        );

        // FPS
        graphics.drawString(
                minecraft.font,
                "FPS: " + minecraft.getFps(),
                x + 10,
                y + 20,
                0xFFFFFFFF
        );

        // Clock
        String time = LocalTime.now().format(CLOCK_FORMAT);

        graphics.drawString(
                minecraft.font,
                time,
                x + 65,
                y + 20,
                0xFFB8C5D6
        );
    }
}
