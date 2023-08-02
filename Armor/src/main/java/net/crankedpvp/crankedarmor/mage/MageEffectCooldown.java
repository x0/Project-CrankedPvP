package net.crankedpvp.crankedarmor.mage;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class MageEffectCooldown extends CurrentCooldown {
    public MageEffectCooldown(int durationInSeconds) {
        super("MageCooldown", durationInSeconds);
    }
}
