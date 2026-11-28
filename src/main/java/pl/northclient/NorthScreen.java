
package pl.northclient;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class NorthScreen extends Screen {

    private int selectedCategory = 0;

    private static final String[] CATEGORIES = {
            "Home",
            "HUD",
            "Visuals",
            "Settings"
    };

    public NorthScreen() {
        super(Component.literal("North Client"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {

        graphics.fill(0, 0, width, height, 0xCC080B12);

        int panelWidth = 500;
        int panelHeight = 310;

        int left = (width - panelWidth) / 2;
        int top = (height - panelHeight) / 2;

        graphics.fill(left, top, left + panelWidth, top + panelHeight, 0xF0141924);
        graphics.fill(left, top, left + panelWidth, top + 2, 0xFF55AAFF);

        // Sidebar
        graphics.fill(left, top, left + 135, top + panelHeight, 0xFF10151F);

        graphics.drawString(font, "NORTH", left + 20, top + 22, 0xFF55AAFF);
        graphics.drawString(font, "CLIENT", left + 64, top + 22, 0xFFFFFFFF);

        graphics.fill(left + 12, top + 42, left + 123, top + 43, 0x334A90C8);

        // Categories
        for (int i = 0; i < CATEGORIES.length; i++) {

            int categoryY = top + 60 + (i * 34);

            boolean selected = selectedCategory == i;
            boolean hovered = mouseX >= left + 10
                    && mouseX <= left + 125
                    && mouseY >= categoryY - 5
                    && mouseY <= categoryY + 22;

            if (selected) {
                graphics.fill(left + 10, categoryY - 5, left + 125, categoryY + 22, 0xFF20364D);
                graphics.fill(left + 10, categoryY - 5, left + 12, categoryY + 22, 0xFF55AAFF);
            } else if (hovered) {
                graphics.fill(left + 10, categoryY - 5, left + 125, categoryY + 22, 0x332D8BCB);
            }

            graphics.drawString(
                    font,
                    CATEGORIES[i],
                    left + 22,
                    categoryY + 4,
                    selected ? 0xFF55AAFF : 0xFFB8C5D6
            );
        }

        // Main content
        int contentLeft = left + 155;

        graphics.drawString(
                font,
                CATEGORIES[selectedCategory],
                contentLeft,
                top + 25,
                0xFFFFFFFF
        );

        graphics.fill(
                contentLeft, top + 43,
                left + panelWidth - 20, top + 44,
                0x334A90C8
        );

        if (selectedCategory == 1) {

            // HUD settings card
            graphics.fill(
                    contentLeft, top + 60,
                    left + panelWidth - 20, top + 145,
                    0xFF1B2432
            );

            graphics.drawString(
                    font,
                    "HUD DISPLAY",
                    contentLeft + 14,
                    top + 75,
                    0xFF55AAFF
            );

            graphics.drawString(
                    font,
                    "Show the North information panel",
                    contentLeft + 14,
                    top + 94,
                    0xFFB8C5D6
            );

            // Toggle button
            int buttonX = contentLeft + 14;
            int buttonY = top + 112;

            int buttonColor = NorthHud.enabled
                    ? 0xFF246B50
                    : 0xFF713D45;

            graphics.fill(
                    buttonX, buttonY,
                    buttonX + 90, buttonY + 22,
                    buttonColor
            );

            graphics.drawCenteredString(
                    font,
                    NorthHud.enabled ? "ON" : "OFF",
                    buttonX + 45,
                    buttonY + 7,
                    0xFFFFFFFF
            );

            graphics.drawString(
                    font,
                    "Status: " + (NorthHud.enabled ? "Enabled" : "Disabled"),
                    contentLeft + 115,
                    top + 119,
                    0xFFE0E8F0
            );

        } else {

            graphics.fill(
                    contentLeft, top + 60,
                    left + panelWidth - 20, top + 130,
                    0xFF1B2432
            );

            graphics.fill(
                    contentLeft, top + 60,
                    contentLeft + 2, top + 130,
                    0xFF55AAFF
            );

            graphics.drawString(
                    font,
                    "Welcome to North Client",
                    contentLeft + 14,
                    top + 75,
                    0xFFFFFFFF
            );

            graphics.drawString(
                    font,
                    "Customize your experience.",
                    contentLeft + 14,
                    top + 95,
                    0xFF9BAAC0
            );

            graphics.fill(
                    contentLeft, top + 145,
                    left + panelWidth - 20, top + 205,
                    0xFF1B2432
            );

            graphics.drawString(
                    font,
                    "CLIENT INFORMATION",
                    contentLeft + 14,
                    top + 158,
                    0xFF55AAFF
            );

            graphics.drawString(
                    font,
                    "North Client | Version 1.0.0",
                    contentLeft + 14,
                    top + 178,
                    0xFFB8C5D6
            );
        }

        graphics.drawString(
                font,
                "RIGHT SHIFT - CLOSE MENU",
                contentLeft,
                top + panelHeight - 22,
                0xFF71849B
        );

        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {

        int panelWidth = 500;
        int panelHeight = 310;

        int left = (width - panelWidth) / 2;
        int top = (height - panelHeight) / 2;

        // Sidebar category selection
        for (int i = 0; i < CATEGORIES.length; i++) {

            int categoryY = top + 60 + (i * 34);

            if (mouseX >= left + 10
                    && mouseX <= left + 125
                    && mouseY >= categoryY - 5
                    && mouseY <= categoryY + 22) {

                selectedCategory = i;
                return true;
            }
        }

        // HUD toggle
        if (selectedCategory == 1) {

            int buttonX = left + 155 + 14;
            int buttonY = top + 112;

            if (mouseX >= buttonX
                    && mouseX <= buttonX + 90
                    && mouseY >= buttonY
                    && mouseY <= buttonY + 22) {

                NorthHud.toggle();
                return true;
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
