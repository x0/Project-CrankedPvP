package net.crankedpvp.crankedmasks.cooldown;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class MaskClickCooldown  extends CurrentCooldown {
    public MaskClickCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}