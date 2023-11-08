package net.crankedpvp.staritems.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class SantasPresentAbility extends CurrentCooldown {
    public SantasPresentAbility() {
        super("santas_beard_present_ability", 20);
    }
}
