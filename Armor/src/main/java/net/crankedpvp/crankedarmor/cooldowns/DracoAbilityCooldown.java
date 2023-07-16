package net.crankedpvp.crankedarmor.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class DracoAbilityCooldown extends CurrentCooldown {
    public DracoAbilityCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
