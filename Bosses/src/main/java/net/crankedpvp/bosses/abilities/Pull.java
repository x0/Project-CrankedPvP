package net.crankedpvp.bosses.abilities;

import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAbility;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class Pull extends BossAbility {
    @Override
    public String getName() {
        return "Pull";
    }

    @Override
    protected void abilityEffect(Boss boss, LivingEntity bossEntity, Player player) {
        bossEntity.getNearbyEntities(6D, 6D, 6D).stream()
                .filter(entity -> entity instanceof Player)
                .map(entity -> (Player)entity)
                .forEach(loopPlayer -> {
                    loopPlayer.setVelocity(loopPlayer.getLocation().getDirection().multiply(1.2));
                    loopPlayer.playSound(loopPlayer.getLocation(), Sound.BAT_TAKEOFF, 2.0F, 2.0F);
                });
    }

    @Override
    public int getCooldownLength() {
        return 7;
    }

    @Override
    public double procChance() {
        return 50;
    }
}
