package net.crankedpvp.staritems.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class SolarAbilityCooldown extends CurrentCooldown {
    public SolarAbilityCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
