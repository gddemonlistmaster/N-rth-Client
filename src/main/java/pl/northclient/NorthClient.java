
package pl.northclient;

import net.fabricmc.api.ClientModInitializer;

public class NorthClient implements ClientModInitializer {

    public static final String MOD_ID = "northclient";
    public static final String NAME = "North Client";
    public static final String VERSION = "1.0.0";

    @Override
    public void onInitializeClient() {
        System.out.println("================================");
        System.out.println("       NORTH CLIENT");
        System.out.println("       Version " + VERSION);
        System.out.println("       Initialized successfully!");
        System.out.println("================================");
    }
}
