package net.crankedpvp.bosses.abilities;

import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAbility;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class Knockback extends BossAbility {
    @Override
    public String getName() {
        return "Knockback";
    }

    @Override
    protected void abilityEffect(Boss boss, LivingEntity bossEntity, Player player) {
        bossEntity.getNearbyEntities(25D, 25D, 25D).stream()
                .filter(entity -> entity instanceof Player)
                .map(entity -> (Player)entity)
                .forEach(loopPlayer -> loopPlayer.setVelocity(loopPlayer.getLocation().getDirection().multiply(-1.1)));
    }

    @Override
    public int getCooldownLength() {
        return 9;
    }

    @Override
    public double procChance() {
        return 100;
    }
}
