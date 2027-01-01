package com.fireballhitbox;

import cc.polyfrost.oneconfig.utils.commands.annotations.Command;
import cc.polyfrost.oneconfig.utils.commands.annotations.Main;

@Command(value = "fireballhitbox", aliases = {"fbhitbox", "fbh"}, description = "Opens Fireball Hitbox config")
public class FireballHitboxCommand {

    @Main
    public void main() {
        FireballHitbox.config.openGui();
    }
}
