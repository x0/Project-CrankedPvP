package net.crankedpvp.bosses.abilities;

import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAbility;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class ShootArrow extends BossAbility {
    @Override
    public String getName() {
        return "Arrow";
    }

    @Override
    protected void abilityEffect(Boss boss, LivingEntity bossEntity, Player player) {
        Arrow arrow = bossEntity.launchProjectile(Arrow.class);
        arrow.setKnockbackStrength(arrow.getKnockbackStrength() * 2);
        arrow.spigot().setDamage(arrow.spigot().getDamage() * 3);
    }

    @Override
    public int getCooldownLength() {
        return 5;
    }

    @Override
    public double procChance() {
        return 30;
    }
}
