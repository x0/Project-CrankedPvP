package net.crankedpvp.bosses.struct;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class BossAbilityCooldown extends CurrentCooldown {

    public BossAbilityCooldown(BossAbility bossAbility, int durationInSeconds) {
        super("boss_ability_" + bossAbility.getAbilityId(), durationInSeconds);
    }

}
