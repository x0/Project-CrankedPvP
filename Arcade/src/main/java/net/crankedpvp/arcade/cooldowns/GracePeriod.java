package net.crankedpvp.arcade.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class GracePeriod extends CurrentCooldown {
    public GracePeriod(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
