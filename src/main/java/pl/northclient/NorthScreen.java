
package pl.northclient;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class NorthScreen extends Screen {

    public NorthScreen() {
        super(Component.literal("North Client"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        // Background overlay
        graphics.fill(0, 0, width, height, 0x99000000);

        // Main window dimensions
        int panelWidth = 420;
        int panelHeight = 260;

        int left = (width - panelWidth) / 2;
        int top = (height - panelHeight) / 2;

        // Main panel
        graphics.fill(
                left, top,
                left + panelWidth, top + panelHeight,
                0xEE151922
        );

        // Blue accent
        graphics.fill(
                left, top,
                left + panelWidth, top + 3,
                0xFF55AAFF
        );

        // Title
        graphics.drawString(
                font,
                "NORTH CLIENT",
                left + 20,
                top + 20,
                0xFFFFFFFF
        );

        // Subtitle
        graphics.drawString(
                font,
                "Visual customization",
                left + 20,
                top + 40,
                0xFF9BAAC0
        );

        // Divider
        graphics.fill(
                left + 15, top + 65,
                left + panelWidth - 15, top + 66,
                0x443FFFFF
        );

        // Main text
        graphics.drawString(
                font,
                "Welcome to North.",
                left + 20,
                top + 90,
                0xFFE0E8F0
        );

        graphics.drawString(
                font,
                "Your interface is being built.",
                left + 20,
                top + 110,
                0xFF9BAAC0
        );

        // Footer
        graphics.drawString(
                font,
                "GUI | HUD | COLORS | ANIMATIONS",
                left + 20,
                top + panelHeight - 30,
                0xFF55AAFF
        );

        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
