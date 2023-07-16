package net.crankedpvp.crankedarmor.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class HeadlessAbilityCooldown extends CurrentCooldown {
    public HeadlessAbilityCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
