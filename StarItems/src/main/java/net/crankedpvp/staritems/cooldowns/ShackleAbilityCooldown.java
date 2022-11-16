package net.crankedpvp.staritems.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class ShackleAbilityCooldown extends CurrentCooldown {
    public ShackleAbilityCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
