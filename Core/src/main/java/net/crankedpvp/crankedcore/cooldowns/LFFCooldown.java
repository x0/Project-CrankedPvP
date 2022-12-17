package net.crankedpvp.crankedcore.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class LFFCooldown extends CurrentCooldown {
    public LFFCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
