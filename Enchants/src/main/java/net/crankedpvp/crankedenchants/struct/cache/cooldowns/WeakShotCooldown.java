package net.crankedpvp.crankedenchants.struct.cache.cooldowns;

import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class WeakShotCooldown extends CurrentCooldown {

    public WeakShotCooldown() {
        super(NbtTags.WEAK_SHOT_CACHE_ID, 50);
    }
}
