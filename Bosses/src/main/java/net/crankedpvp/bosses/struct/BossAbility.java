package net.crankedpvp.bosses.struct;

import net.crankedpvp.crankedutils.utils.StringUtils;

import java.util.Locale;

public abstract class BossAbility<T extends Boss> {

    private BossAbilityCooldown bossAbilityCooldown;
    private final T boss;

    protected BossAbility(T boss) {
        this.bossAbilityCooldown = new BossAbilityCooldown(this, this.getCooldownLength());
        this.boss = boss;
    }

    public abstract String getAbilityName();

    protected abstract void abilityEffect();

    public abstract int getCooldownLength();

    public abstract boolean onlyActiveDuringSpecificPhase();

    public abstract BossPhase getActivePhase();

    public void updateAbilityCooldown() {
        this.bossAbilityCooldown = new BossAbilityCooldown(this, this.getCooldownLength());
    }

    public boolean isAbilityOnCooldown() {
        return this.bossAbilityCooldown.isActive();
    }

    public void procAbility() {
        if (this.isAbilityOnCooldown()) {
            return;
        }

        if (this.onlyActiveDuringSpecificPhase()) {
            if (this.boss.getBossPhase() != getActivePhase()) {
                return;
            }
        }

        this.abilityEffect();
    }

    public String getAbilityId() {
        return StringUtils.toNiceString(this.getAbilityName()).toLowerCase(Locale.ROOT);
    }
}
