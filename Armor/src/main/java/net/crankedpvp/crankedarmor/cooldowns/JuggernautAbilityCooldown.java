package net.crankedpvp.crankedarmor.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class JuggernautAbilityCooldown extends CurrentCooldown {
    public JuggernautAbilityCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
