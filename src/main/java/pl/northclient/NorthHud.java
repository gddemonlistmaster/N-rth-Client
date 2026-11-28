
package pl.northclient;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class NorthHud {

    public static boolean enabled = true;

    public static int accentColor = 0xFF55AAFF;

    private static final DateTimeFormatter CLOCK_FORMAT =
            DateTimeFormatter.ofPattern("HH:mm");

    public static void initialize() {

        HudRenderCallback.EVENT.register((graphics, tickCounter) -> {

            Minecraft minecraft = Minecraft.getInstance();

            if (!enabled) return;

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

        // Background
        graphics.fill(
                x, y,
                x + 120, y + 44,
                0xCC111722
        );

        // Accent bar
        graphics.fill(
                x, y,
                x + 3, y + 44,
                accentColor
        );

        // Client name
        graphics.drawString(
                minecraft.font,
                "NORTH CLIENT",
                x + 11,
                y + 7,
                accentColor
        );

        // FPS
        graphics.drawString(
                minecraft.font,
                "FPS: " + minecraft.getFps(),
                x + 11,
                y + 23,
                0xFFFFFFFF
        );

        // Clock
        String time = LocalTime.now().format(CLOCK_FORMAT);

        graphics.drawString(
                minecraft.font,
                time,
                x + 75,
                y + 23,
                0xFFB8C5D6
        );
    }

    public static void toggle() {
        enabled = !enabled;
    }
}
