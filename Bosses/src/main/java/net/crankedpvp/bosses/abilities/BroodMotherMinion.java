package net.crankedpvp.bosses.abilities;

import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAbility;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class BroodMotherMinion extends BossAbility {
    @Override
    public String getName() {
        return "Brood Mother Minion";
    }

    @Override
    protected void abilityEffect(Boss boss, LivingEntity BossEntity, Player player) {
    }

    @Override
    public int getCooldownLength() {
        return 15;
    }

    @Override
    public double procChance() {
        return 10;
    }
}
