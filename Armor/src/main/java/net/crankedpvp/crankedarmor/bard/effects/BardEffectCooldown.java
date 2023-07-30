package net.crankedpvp.crankedarmor.bard.effects;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class BardEffectCooldown extends CurrentCooldown {
    public BardEffectCooldown(int durationInSeconds) {
        super("BardCooldown", durationInSeconds);
    }
}
