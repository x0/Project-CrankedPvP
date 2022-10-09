package net.crankedpvp.crankedcore.struct.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class HealCooldown extends CurrentCooldown {
    public HealCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
