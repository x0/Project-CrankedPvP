package net.crankedpvp.crankedcore.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class LootProtectCooldown extends CurrentCooldown {
    public LootProtectCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
