package net.crankedpvp.staritems.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class EyeBandageHealCooldown extends CurrentCooldown {
    public EyeBandageHealCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
