package net.crankedpvp.underworld.struct.player;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class UnderworldWarpCooldown extends CurrentCooldown {

    public static final String COOLDOWN_NAME = "underworld-warp-cooldown";

    public UnderworldWarpCooldown() {
        super(COOLDOWN_NAME, 5);
    }
}
