package net.crankedpvp.staritems.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class DirtyBombCooldown extends CurrentCooldown {
    public DirtyBombCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
