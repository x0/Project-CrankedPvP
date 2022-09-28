package net.crankedpvp.bosses.abilities;

import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAbility;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class LightningStrike extends BossAbility {
    @Override
    public String getName() {
        return "Lightning Strike";
    }

    @Override
    protected void abilityEffect(Boss boss, LivingEntity bossEntity, Player player) {
        bossEntity.getNearbyEntities(6D, 6D, 6D).stream()
                .filter(entity -> entity instanceof Player)
                .map(entity -> (Player)entity)
                .forEach(loopPlayer -> {
                    loopPlayer.getLocation().getWorld().strikeLightningEffect(loopPlayer.getLocation());
                });
    }

    @Override
    public int getCooldownLength() {
        return 3;
    }

    @Override
    public double procChance() {
        return 12;
    }

}
