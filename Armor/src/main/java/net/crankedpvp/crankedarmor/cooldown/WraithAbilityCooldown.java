package net.crankedpvp.crankedarmor.cooldown;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class WraithAbilityCooldown extends CurrentCooldown {
    public WraithAbilityCooldown(int durationInSeconds) {
        super("WraithAbilityCooldown", durationInSeconds);
    }
}
