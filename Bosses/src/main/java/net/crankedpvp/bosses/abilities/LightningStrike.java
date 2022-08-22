package net.crankedpvp.bosses.abilities;

import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAbility;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class LightningStrike extends BossAbility {
    @Override
    public String getAbilityName() {
        return "Lightning Strike";
    }

    @Override
    protected void abilityEffect(Boss boos, LivingEntity BossEntity, Player player) {
        player.getLocation().getWorld().strikeLightningEffect(player.getLocation());
    }

    @Override
    public int getCooldownLength() {
        return 3;
    }

    @Override
    public double procChance() {
        return 0.5;
    }
}
