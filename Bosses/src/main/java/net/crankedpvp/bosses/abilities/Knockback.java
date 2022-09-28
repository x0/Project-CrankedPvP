package net.crankedpvp.bosses.abilities;

import net.crankedpvp.bosses.bosses.KingSlime;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAbility;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class Knockback extends BossAbility {

    private Boss boss;

    @Override
    public String getName() {
        return "Knockback";
    }

    @Override
    protected void abilityEffect(Boss boss, LivingEntity bossEntity, Player player) {
        this.boss = boss;
        bossEntity.getNearbyEntities(8D, 8D, 8D).stream()
                .filter(entity -> entity instanceof Player)
                .map(entity -> (Player)entity)
                .forEach(loopPlayer -> {
                    loopPlayer.setVelocity(loopPlayer.getLocation().getDirection().multiply(-1.1));
                    loopPlayer.playSound(loopPlayer.getLocation(), Sound.BAT_TAKEOFF, 2.0F, 8.0F);
                });
    }



    @Override
    public int getCooldownLength() {
        return (boss instanceof KingSlime) ? 7 : 12;
    }

    @Override
    public double procChance() {
        return (boss instanceof KingSlime) ? 40 : 20;
    }
}
