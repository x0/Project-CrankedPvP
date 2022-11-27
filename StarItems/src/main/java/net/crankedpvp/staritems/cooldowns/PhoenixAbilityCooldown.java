package net.crankedpvp.staritems.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class PhoenixAbilityCooldown extends CurrentCooldown {
    public PhoenixAbilityCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
