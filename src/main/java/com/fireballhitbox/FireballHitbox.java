package com.fireballhitbox;

import net.fabricmc.api.ClientModInitializer;

public class FireballHitbox implements ClientModInitializer {
    public static FireballHitboxConfig config;

    @Override
    public void onInitializeClient() {
        config = FireballHitboxConfig.load();
    }
}
