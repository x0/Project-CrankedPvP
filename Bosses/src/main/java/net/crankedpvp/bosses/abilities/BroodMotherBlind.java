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
    protected void abilityEffect(Boss boss, LivingEntity BossEntity, Player player) {
        player.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 3 * 20, 3, true));
    }

    @Override
    public int getCooldownLength() {
        return 7;
    }

    @Override
    public double procChance() {
        return 5;
    }
}
