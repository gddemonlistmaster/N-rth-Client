
package pl.northclient;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public class NorthClient implements ClientModInitializer {

    public static final String MOD_ID = "northclient";
    public static final String NAME = "North Client";
    public static final String VERSION = "1.0.0";

    private static KeyMapping openMenuKey;

    @Override
    public void onInitializeClient() {

        // Initialize custom HUD
        NorthHud.initialize();

        // Register menu key
        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(MOD_ID, "main")
        );

        openMenuKey = KeyBindingHelper.registerKeyBinding(
                new KeyMapping(
                        "key.northclient.open_menu",
                        InputConstants.Type.KEYSYM,
                        InputConstants.KEY_RIGHT_SHIFT,
                        category
                )
        );

        // Open GUI with Right Shift
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.consumeClick()) {
                Minecraft.getInstance().setScreen(new NorthScreen());
            }
        });

        System.out.println("================================");
        System.out.println("       NORTH CLIENT");
        System.out.println("       Version " + VERSION);
        System.out.println("       Initialized successfully!");
        System.out.println("================================");
    }
}
