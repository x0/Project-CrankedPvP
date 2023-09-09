package net.crankedpvp.crankedcore.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class EnderPearlCooldown extends CurrentCooldown {

    public static final String ENDERPEARL_COOLDOWN_KEY = "enderpearl-cooldown";

    public EnderPearlCooldown(int durationInSeconds) {
        super(ENDERPEARL_COOLDOWN_KEY, durationInSeconds);
    }
}
