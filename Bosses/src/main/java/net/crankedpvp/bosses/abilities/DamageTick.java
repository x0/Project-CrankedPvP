package net.crankedpvp.bosses.abilities;

import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAbility;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class DamageTick extends BossAbility {
    @Override
    public String getName() {
        return "Damage Tick";
    }

    @Override
    protected void abilityEffect(Boss boss, LivingEntity bossEntity, Player player) {
        bossEntity.getNearbyEntities(6D, 6D, 6D).stream()
                .filter(entity -> entity instanceof Player)
                .map(entity -> (Player)entity)
                .forEach(loopPlayer -> {
                    if(Math.random() < 0.15) {
                        loopPlayer.damage(6D);
                        loopPlayer.sendMessage(CC.translate(boss.getBossDisplayName().split("\\|")[0] + "&8- &c&l[TICKED: -6HP]"));
                    }
                    loopPlayer.damage(2D);
                });
    }

    @Override
    public int getCooldownLength() {
        return 0;
    }

    @Override
    public double procChance() {
        return 30;
    }
}
