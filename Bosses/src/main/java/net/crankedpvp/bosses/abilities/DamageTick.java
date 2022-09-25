package net.crankedpvp.bosses.abilities;

import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAbility;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class DamageTick extends BossAbility {
    @Override
    public String getName() {
        return "Damage Tick";
    }

    @Override
    protected void abilityEffect(Boss boss, LivingEntity BossEntity, Player player) {
        player.damage(1D);
    }

    @Override
    public int getCooldownLength() {
        return 1;
    }

    @Override
    public double procChance() {
        return 25;
    }
}
