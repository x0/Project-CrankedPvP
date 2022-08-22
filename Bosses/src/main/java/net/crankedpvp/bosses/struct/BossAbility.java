package net.crankedpvp.bosses.struct;

import net.crankedpvp.crankedutils.utils.StringUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

import java.util.Locale;

public abstract class BossAbility {

    private BossAbilityCooldown bossAbilityCooldown;

    protected BossAbility() {
        this.bossAbilityCooldown = new BossAbilityCooldown(this, this.getCooldownLength());
    }

    public abstract String getAbilityName();

    protected abstract void abilityEffect(Boss boos, LivingEntity BossEntity, Player player);

    public abstract int getCooldownLength();

    public abstract double procChance();

    public void updateAbilityCooldown() {
        this.bossAbilityCooldown = new BossAbilityCooldown(this, this.getCooldownLength());
    }

    public boolean isAbilityOnCooldown() {
        return this.bossAbilityCooldown.isActive();
    }

    public void procAbility(Boss boss, LivingEntity BossEntity, Player player) {
        if (this.isAbilityOnCooldown()) return;
        if (Math.random() < this.procChance()) return;

        this.abilityEffect(boss, BossEntity, player);
    }

    public String getAbilityId() {
        return StringUtils.toNiceString(this.getAbilityName()).toLowerCase(Locale.ROOT);
    }
}
