package net.crankedpvp.bosses.abilities;

import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAbility;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class Heal extends BossAbility {
    @Override
    public String getName() {
        return "Heal";
    }

    @Override
    protected void abilityEffect(Boss boss, LivingEntity bossEntity, Player player) {
        bossEntity.setHealth(bossEntity.getHealth() + 20);
        bossEntity.getNearbyEntities(25D, 25D, 25D).stream()
                .filter(entity -> entity instanceof Player)
                .map(entity -> (Player)entity)
                .forEach(loopPlayer -> loopPlayer.sendMessage(CC.translate(boss.getBossDisplayName() + " &a&l[HEAL: + 20HP]")));
    }

    @Override
    public int getCooldownLength() {
        return 15;
    }

    @Override
    public double procChance() {
        return 25;
    }
}
