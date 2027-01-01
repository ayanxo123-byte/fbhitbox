package com.fireballhitbox;

import cc.polyfrost.oneconfig.utils.commands.CommandManager;
import net.fabricmc.api.ClientModInitializer;

public class FireballHitbox implements ClientModInitializer {
    public static FireballHitboxConfig config;

    @Override
    public void onInitializeClient() {
        config = new FireballHitboxConfig();
        CommandManager.INSTANCE.registerCommand(new FireballHitboxCommand());
    }
}
