package net.crankedpvp.crankedarmor.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class LucidAbilityCooldown extends CurrentCooldown {
    public LucidAbilityCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
