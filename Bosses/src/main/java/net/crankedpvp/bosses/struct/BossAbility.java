package net.crankedpvp.bosses.struct;

import net.crankedpvp.crankedutils.utils.StringUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;

public abstract class BossAbility {

    private final HashMap<UUID, Long> bossAbilityCooldowns;

    protected BossAbility() {
        this.bossAbilityCooldowns = new HashMap<>();
    }

    public abstract String getName();

    protected abstract void abilityEffect(Boss boss, LivingEntity BossEntity, Player player);

    public abstract int getCooldownLength();

    public abstract double procChance();

    public void updateAbilityCooldown(LivingEntity entity) {
        this.bossAbilityCooldowns.put(entity.getUniqueId(), System.currentTimeMillis());
    }

    public boolean isAbilityOnCooldown(LivingEntity entity) {
        return (this.getCooldownLength() * 1000L) + this.bossAbilityCooldowns.getOrDefault(entity.getUniqueId(), 0L) > System.currentTimeMillis();
    }

    public void removeFromCooldownCache(LivingEntity entity) {
        this.bossAbilityCooldowns.remove(entity.getUniqueId());
    }

    public void procAbility(Boss boss, LivingEntity bossEntity, Player player) {
        if (this.isAbilityOnCooldown(bossEntity)) return;
        if (Math.random() * 100 > this.procChance()) return;

        this.updateAbilityCooldown(bossEntity);
        this.abilityEffect(boss, bossEntity, player);
    }

    public String getID() {
        return StringUtils.toNiceString(this.getName()).toLowerCase(Locale.ROOT);
    }
}
