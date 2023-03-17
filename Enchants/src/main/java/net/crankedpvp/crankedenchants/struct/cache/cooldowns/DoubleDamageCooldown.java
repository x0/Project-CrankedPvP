package net.crankedpvp.crankedenchants.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class DoubleDamageCooldown extends CurrentCooldown {
    public DoubleDamageCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
