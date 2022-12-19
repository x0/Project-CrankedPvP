package net.crankedpvp.bosses.struct;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class BossPlaceCooldown extends CurrentCooldown {

    public static int BOSS_PLACE_COOLDOWN_TIME = 10;
    public static String BOSS_PLACE_COOLDOWN_NAME = "boos-place-cooldown";

    public BossPlaceCooldown() {
        super(BOSS_PLACE_COOLDOWN_NAME, BOSS_PLACE_COOLDOWN_TIME);
    }
}
