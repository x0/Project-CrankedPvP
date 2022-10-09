package net.crankedpvp.crankedcore.struct.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class GoldenAppleCooldown extends CurrentCooldown {
    public GoldenAppleCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
