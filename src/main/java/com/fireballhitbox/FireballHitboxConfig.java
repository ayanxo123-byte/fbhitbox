package com.fireballhitbox;

import cc.polyfrost.oneconfig.config.Config;
import cc.polyfrost.oneconfig.config.annotations.Color;
import cc.polyfrost.oneconfig.config.annotations.Slider;
import cc.polyfrost.oneconfig.config.annotations.Switch;
import cc.polyfrost.oneconfig.config.core.OneColor;
import cc.polyfrost.oneconfig.config.data.Mod;
import cc.polyfrost.oneconfig.config.data.ModType;

public class FireballHitboxConfig extends Config {

    @Switch(name = "Enabled")
    public static boolean enabled = true;

    @Switch(name = "Show Large Fireballs (Ghast / Bedwars)")
    public static boolean largeFireballs = true;

    @Switch(name = "Show Small Fireballs (Blaze / Fire Charge)")
    public static boolean smallFireballs = false;

    @Switch(name = "Through Walls (Disable Depth Test)")
    public static boolean throughWalls = true;

    @Color(name = "Hitbox Color")
    public static OneColor hitboxColor = new OneColor(255, 85, 85, 255);

    @Slider(name = "Line Width", min = 1.0f, max = 6.0f)
    public static float lineWidth = 4.6f;

    @Slider(name = "Extra Hitbox Inflation", min = 0.0f, max = 1.0f)
    public static float inflation = 0.0f;

    public FireballHitboxConfig() {
        super(new Mod("Fireball Hitbox", ModType.PVP), "fireballhitbox.json");
        initialize();
    }
}
