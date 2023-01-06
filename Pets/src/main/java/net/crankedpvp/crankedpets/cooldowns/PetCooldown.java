package net.crankedpvp.crankedpets.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class PetCooldown extends CurrentCooldown {
    public PetCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
