package net.crankedpvp.adminweapons.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class AbilityCooldown extends CurrentCooldown {
    public AbilityCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
