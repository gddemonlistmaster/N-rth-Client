
package pl.northclient;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class NorthScreen extends Screen {

    private int selectedTab = 0;

    private static final String[] TABS = {
            "Home", "HUD", "Visuals", "Theme", "Configs", "Settings"
    };

    private static final String[][] MODULES = {
            {},
            {"HUD Overlay", "FPS Counter", "Clock", "Coordinates",
                    "Watermark", "Status Panel"},
            {"Dark Background", "Blue Glow", "Glass Panels",
                    "Smooth Animations"},
            {},
            {},
            {}
    };

    private static final boolean[][] ENABLED = {
            {},
            {true, true, true, false, true, false},
            {true, true, true, true},
            {}, {}, {}
    };

    private static final int[] COLORS = {
            0xFF55AAFF,
            0xFF9B78FF,
            0xFF35D6C8,
            0xFFFF719B,
            0xFFFFFFFF
    };

    private static final String[] COLOR_NAMES = {
            "Blue", "Purple", "Aqua", "Pink", "White"
    };

    private int accent = 0xFF55AAFF;

    public NorthScreen() {
        super(Component.literal("North Client"));
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {

        int panelW = Math.min(560, width - 24);
        int panelH = Math.min(350, height - 24);

        int left = (width - panelW) / 2;
        int top = (height - panelH) / 2;
        int sidebar = 142;

        // Background overlay
        g.fill(0, 0, width, height, 0x99030A15);

        // Outer glass panel
        g.fill(left - 2, top - 2, left + panelW + 2,
                top + panelH + 2, 0x553F83C8);

        g.fill(left, top, left + panelW, top + panelH,
                0xD91A2948);

        // Sidebar
        g.fill(left, top, left + sidebar, top + panelH,
                0xCC101D35);

        // Header
        g.fill(left + sidebar, top, left + panelW,
                top + 55, 0x553C67A0);

        g.fill(left, top, left + panelW, top + 2, accent);

        // Brand
        g.drawString(font, "NORTH", left + 18, top + 18,
                accent);
        g.drawString(font, "CLIENT", left + 66, top + 18,
                0xFFFFFFFF);

        g.drawString(font, "VISUAL EXPERIENCE",
                left + 18, top + 36, 0xFF829CBF);

        // Sidebar separator
        g.fill(left + 12, top + 53, left + sidebar - 12,
                top + 54, 0x445C91C8);

        // Navigation
        for (int i = 0; i < TABS.length; i++) {

            int y = top + 70 + i * 39;

            boolean selected = selectedTab == i;
            boolean hovered = mouseX >= left + 9
                    && mouseX <= left + sidebar - 9
                    && mouseY >= y - 6
                    && mouseY <= y + 23;

            if (selected) {
                g.fill(left + 9, y - 6,
                        left + sidebar - 9, y + 23,
                        0xAA38649C);

                g.fill(left + 9, y - 6,
                        left + 12, y + 23, accent);

            } else if (hovered) {
                g.fill(left + 9, y - 6,
                        left + sidebar - 9, y + 23,
                        0x333C83C8);
            }

            g.drawString(font, TABS[i],
                    left + 23, y + 4,
                    selected ? 0xFFFFFFFF : 0xFFB5C5DD);
        }

        // Sidebar footer
        g.fill(left + 14, top + panelH - 43,
                left + sidebar - 14, top + panelH - 42,
                0x445C91C8);

        g.drawString(font, "NORTH CLIENT",
                left + 18, top + panelH - 30, accent);

        g.drawString(font, "Version 1.0.0",
                left + 18, top + panelH - 17, 0xFF829CBF);

        // Main content
        int contentX = left + sidebar + 18;
        int contentW = panelW - sidebar - 36;

        g.drawString(font, TABS[selectedTab],
                contentX, top + 18, 0xFFFFFFFF);

        g.drawString(font, "Customize your experience",
                contentX, top + 34, 0xFFB3C5DC);

        // Search-style header decoration
        int searchX = left + panelW - 125;

        g.fill(searchX, top + 16,
                left + panelW - 14, top + 38,
                0x554F70AA);

        g.drawString(font, "Search modules",
                searchX + 9, top + 23, 0xFFB7C7DD);

        g.fill(contentX, top + 55,
                left + panelW - 16, top + 56,
                0x445C91C8);

        if (selectedTab == 1 || selectedTab == 2) {
            renderModules(g, mouseX, mouseY, contentX,
                    top + 68, contentW, selectedTab);
        }

        else if (selectedTab == 3) {
            renderTheme(g, contentX, top + 76, contentW);
        }

        else if (selectedTab == 0) {
            renderHome(g, contentX, top + 75, contentW);
        }

        else if (selectedTab == 4) {
            drawCard(g, contentX, top + 75,
                    contentW, 75, "CONFIG PROFILES",
                    "Profile saving will be added next.");
        }

        else {
            drawCard(g, contentX, top + 75,
                    contentW, 75, "CLIENT SETTINGS",
                    "More customization options coming soon.");
        }

        g.drawString(font, "RIGHT SHIFT - CLOSE",
                contentX, top + panelH - 17,
                0xFF829CBF);

        super.render(g, mouseX, mouseY, delta);
    }

    private void renderModules(GuiGraphics g, int mouseX,
                               int mouseY, int x, int y,
                               int contentW, int tab) {

        String[] names = MODULES[tab];
        int gap = 9;
        int cardW = (contentW - gap) / 2;
        int cardH = 43;

        for (int i = 0; i < names.length; i++) {

            int col = i % 2;
            int row = i / 2;

            int bx = x + col * (cardW + gap);
            int by = y + row * (cardH + 9);

            boolean hovered = mouseX >= bx && mouseX <= bx + cardW
                    && mouseY >= by && mouseY <= by + cardH;

            g.fill(bx, by, bx + cardW, by + cardH,
                    hovered ? 0xAA405C8D : 0x77405278);

            g.fill(bx, by, bx + cardW, by + 1,
                    0x447FA9E8);

            g.drawString(font, names[i],
                    bx + 10, by + 16, 0xFFE0EAF8);

            int switchX = bx + cardW - 27;
            int switchY = by + 13;

            int switchColor = ENABLED[tab][i]
                    ? accent : 0xFF53627A;

            g.fill(switchX, switchY,
                    switchX + 17, switchY + 10,
                    switchColor);

            int dotX = ENABLED[tab][i]
                    ? switchX + 10 : switchX + 2;

            g.fill(dotX, switchY + 2,
                    dotX + 6, switchY + 8,
                    0xFFFFFFFF);
        }
    }

    private void renderHome(GuiGraphics g, int x, int y,
                            int contentW) {

        drawCard(g, x, y, contentW, 75,
                "WELCOME TO NORTH",
                "Your Minecraft visual client.");

        drawCard(g, x, y + 88, contentW, 55,
                "CLIENT VERSION",
                "North Client 1.0.0");
    }

    private void renderTheme(GuiGraphics g, int x, int y,
                             int contentW) {

        drawCard(g, x, y, contentW, 45,
                "ACCENT COLOR",
                "Choose your interface color");

        for (int i = 0; i < COLORS.length; i++) {

            int bx = x + i * 57;
            int by = y + 65;

            g.fill(bx, by, bx + 45, by + 35,
                    0xFF273B59);

            g.fill(bx + 4, by + 4,
                    bx + 41, by + 31, COLORS[i]);

            if (accent == COLORS[i]) {
                g.fill(bx, by + 33,
                        bx + 45, by + 36, 0xFFFFFFFF);
            }

            g.drawCenteredString(font, COLOR_NAMES[i],
                    bx + 22, by + 42, 0xFFDCE8F7);
        }
    }

    private void drawCard(GuiGraphics g, int x, int y,
                          int w, int h, String title,
                          String description) {

        g.fill(x, y, x + w, y + h, 0x88405278);

        g.fill(x, y, x + 2, y + h, accent);

        g.drawString(font, title,
                x + 12, y + 13, 0xFFFFFFFF);

        g.drawString(font, description,
                x + 12, y + 32, 0xFFB4C7E0);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event,
                                boolean doubleClick) {

        double mouseX = event.x();
        double mouseY = event.y();

        if (event.button() != 0) {
            return super.mouseClicked(event, doubleClick);
        }

        int panelW = Math.min(560, width - 24);
        int panelH = Math.min(350, height - 24);

        int left = (width - panelW) / 2;
        int top = (height - panelH) / 2;
        int sidebar = 142;

        for (int i = 0; i < TABS.length; i++) {

            int y = top + 70 + i * 39;

            if (mouseX >= left + 9
                    && mouseX <= left + sidebar - 9
                    && mouseY >= y - 6
                    && mouseY <= y + 23) {

                selectedTab = i;
                return true;
            }
        }

        int contentX = left + sidebar + 18;
        int contentW = panelW - sidebar - 36;

        if (selectedTab == 1 || selectedTab == 2) {

            String[] names = MODULES[selectedTab];

            int gap = 9;
            int cardW = (contentW - gap) / 2;
            int cardH = 43;
            int startY = top + 68;

            for (int i = 0; i < names.length; i++) {

                int col = i % 2;
                int row = i / 2;

                int bx = contentX + col * (cardW + gap);
                int by = startY + row * (cardH + 9);

                if (mouseX >= bx && mouseX <= bx + cardW
                        && mouseY >= by && mouseY <= by + cardH) {

                    ENABLED[selectedTab][i] =
                            !ENABLED[selectedTab][i];

                    if (selectedTab == 1 && i == 0) {
                        NorthHud.enabled = ENABLED[1][0];
                    }

                    return true;
                }
            }
        }

        if (selectedTab == 3) {

            int y = top + 76 + 65;

            for (int i = 0; i < COLORS.length; i++) {

                int bx = contentX + i * 57;

                if (mouseX >= bx && mouseX <= bx + 45
                        && mouseY >= y && mouseY <= y + 50) {

                    accent = COLORS[i];
                    NorthHud.accentColor = accent;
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
