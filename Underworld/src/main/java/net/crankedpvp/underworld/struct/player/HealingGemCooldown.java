package net.crankedpvp.underworld.struct.player;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class HealingGemCooldown extends CurrentCooldown {

    public static final String COOLDOWN_NAME = "underworld-healing-gem-cooldown";

    public HealingGemCooldown(int cooldown) {
        super(COOLDOWN_NAME, cooldown);
    }
}
