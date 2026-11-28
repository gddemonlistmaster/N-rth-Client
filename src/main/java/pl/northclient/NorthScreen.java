
package pl.northclient;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class NorthScreen extends Screen {

    private int selectedCategory = 0;

    private static final String[] CATEGORIES = {
            "Home", "HUD", "Visuals", "Settings"
    };

    private static final String[] COLOR_NAMES = {
            "Blue", "Purple", "Red", "Green", "White"
    };

    private static final int[] COLORS = {
            0xFF55AAFF,
            0xFFB36BFF,
            0xFFFF6262,
            0xFF55DD99,
            0xFFFFFFFF
    };

    public NorthScreen() {
        super(Component.literal("North Client"));
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {

        g.fill(0, 0, width, height, 0xCC080B12);

        int pw = 500;
        int ph = 310;
        int left = (width - pw) / 2;
        int top = (height - ph) / 2;

        g.fill(left, top, left + pw, top + ph, 0xF0141924);
        g.fill(left, top, left + pw, top + 2, NorthHud.accentColor);

        g.fill(left, top, left + 135, top + ph, 0xFF10151F);

        g.drawString(font, "NORTH", left + 20, top + 22, NorthHud.accentColor);
        g.drawString(font, "CLIENT", left + 64, top + 22, 0xFFFFFFFF);

        g.fill(left + 12, top + 42, left + 123, top + 43, 0x334A90C8);

        for (int i = 0; i < CATEGORIES.length; i++) {
            int cy = top + 60 + i * 34;

            boolean selected = selectedCategory == i;
            boolean hovered = mouseX >= left + 10 && mouseX <= left + 125
                    && mouseY >= cy - 5 && mouseY <= cy + 22;

            if (selected) {
                g.fill(left + 10, cy - 5, left + 125, cy + 22, 0xFF20364D);
                g.fill(left + 10, cy - 5, left + 12, cy + 22, NorthHud.accentColor);
            } else if (hovered) {
                g.fill(left + 10, cy - 5, left + 125, cy + 22, 0x332D8BCB);
            }

            g.drawString(font, CATEGORIES[i], left + 22, cy + 4,
                    selected ? NorthHud.accentColor : 0xFFB8C5D6);
        }

        int cx = left + 155;

        g.drawString(font, CATEGORIES[selectedCategory], cx, top + 25, 0xFFFFFFFF);
        g.fill(cx, top + 43, left + pw - 20, top + 44, 0x334A90C8);

        if (selectedCategory == 1) {

            g.fill(cx, top + 60, left + pw - 20, top + 115, 0xFF1B2432);

            g.drawString(font, "HUD DISPLAY", cx + 14, top + 70, NorthHud.accentColor);
            g.drawString(font, "Status: " + (NorthHud.enabled ? "ON" : "OFF"),
                    cx + 14, top + 88, 0xFFFFFFFF);

            drawButton(g, cx + 300, top + 76, 65, 24,
                    NorthHud.enabled ? "ON" : "OFF",
                    NorthHud.enabled ? 0xFF246B50 : 0xFF713D45);

            g.fill(cx, top + 125, left + pw - 20, top + 245, 0xFF1B2432);

            g.drawString(font, "ACCENT COLOR", cx + 14, top + 137, 0xFFFFFFFF);
            g.drawString(font, "Choose your HUD color:",
                    cx + 14, top + 153, 0xFF9BAAC0);

            for (int i = 0; i < COLORS.length; i++) {
                int bx = cx + 14 + i * 58;
                int by = top + 180;

                g.fill(bx, by, bx + 46, by + 30, 0xFF303A49);
                g.fill(bx + 4, by + 4, bx + 42, by + 26, COLORS[i]);

                if (NorthHud.accentColor == COLORS[i]) {
                    g.fill(bx, by + 29, bx + 46, by + 31, 0xFFFFFFFF);
                }

                g.drawCenteredString(font, COLOR_NAMES[i],
                        bx + 23, by + 36, 0xFFB8C5D6);
            }

        } else {
            g.fill(cx, top + 60, left + pw - 20, top + 130, 0xFF1B2432);
            g.drawString(font, "Welcome to North Client",
                    cx + 14, top + 75, 0xFFFFFFFF);
            g.drawString(font, "Customize your experience.",
                    cx + 14, top + 95, 0xFF9BAAC0);
        }

        g.drawString(font, "RIGHT SHIFT - CLOSE MENU",
                cx, top + ph - 22, 0xFF71849B);

        super.render(g, mouseX, mouseY, delta);
    }

    private void drawButton(GuiGraphics g, int x, int y,
                            int w, int h, String text, int color) {
        g.fill(x, y, x + w, y + h, color);
        g.drawCenteredString(font, text, x + w / 2, y + 8, 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {

        double mouseX = event.x();
        double mouseY = event.y();

        if (event.button() != 0) {
            return super.mouseClicked(event, doubleClick);
        }

        int left = (width - 500) / 2;
        int top = (height - 310) / 2;

        for (int i = 0; i < CATEGORIES.length; i++) {
            int cy = top + 60 + i * 34;

            if (mouseX >= left + 10 && mouseX <= left + 125
                    && mouseY >= cy - 5 && mouseY <= cy + 22) {
                selectedCategory = i;
                return true;
            }
        }

        if (selectedCategory == 1) {

            int cx = left + 155;

            if (mouseX >= cx + 300 && mouseX <= cx + 365
                    && mouseY >= top + 76 && mouseY <= top + 100) {
                NorthHud.toggle();
                return true;
            }

            for (int i = 0; i < COLORS.length; i++) {
                int bx = cx + 14 + i * 58;
                int by = top + 180;

                if (mouseX >= bx && mouseX <= bx + 46
                        && mouseY >= by && mouseY <= by + 66) {
                    NorthHud.accentColor = COLORS[i];
                    return true;
                }
            }
        }

        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
               }
