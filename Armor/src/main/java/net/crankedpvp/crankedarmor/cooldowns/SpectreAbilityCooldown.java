package net.crankedpvp.crankedarmor.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class SpectreAbilityCooldown extends CurrentCooldown {
    public SpectreAbilityCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
