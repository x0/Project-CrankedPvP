package net.crankedpvp.bosses.abilities;

import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAbility;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class BroodMotherBlind extends BossAbility {
    @Override
    public String getName() {
        return "Brood Mother Blind";
    }

    @Override
    protected void abilityEffect(Boss boss, LivingEntity bossEntity, Player player) {
        bossEntity.getNearbyEntities(6D, 6D, 6D).stream()
                .filter(entity -> entity instanceof Player)
                .map(entity -> (Player)entity)
                .forEach(loopPlayer -> {
                    loopPlayer.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 3 * 20, 9, true));
                });
    }

    @Override
    public int getCooldownLength() {
        return 7;
    }

    @Override
    public double procChance() {
        return 15;
    }
}
