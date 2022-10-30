package net.crankedpvp.staritems.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class HotPotatoCooldown extends CurrentCooldown {
    public HotPotatoCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
