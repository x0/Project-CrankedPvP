package net.crankedpvp.crankedenchants.enchantments.ultimate;

import lombok.Getter;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

@Getter
public class Assassin extends WeaponDamageEventEnchant {

    @ConfigValue
    private double twoBlocksPerLevel = 1.0;

    @ConfigValue
    private double oneBlockPerLevel = 1.6;

    @ConfigValue
    private double threeQuartersBlocksPerLevel = 2.0;

    @ConfigValue
    private double oneHalfBlocksPerLevel = 3.0;

    @ConfigValue
    private double oneQuarterBlocksPerLevel = 5.0;

    public Assassin() {
        super("Assassin", EnchantTier.ULTIMATE, 5, GearType.SWORD, "The closer you are to your enemy,", "the more damage you deal (up to 1.25x).", "However, if you are more than 2 blocks away,", "you will deal LESS damage than normal.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int level) {
        final double distance = victim.getLocation().distance(attacker.getLocation());

        if (distance < 0.25) {
            super.getDamageHandler().increaseDamage(oneQuarterBlocksPerLevel * level, event, this.getName());
            return;
        }
        if (distance < 0.5) {
            super.getDamageHandler().increaseDamage(oneHalfBlocksPerLevel * level, event, this.getName());
            return;
        }
        if (distance < 0.75) {
            super.getDamageHandler().increaseDamage(oneQuarterBlocksPerLevel * level, event, this.getName());
            return;
        }
        if (distance < 1.0) {
            super.getDamageHandler().increaseDamage(oneBlockPerLevel * level, event, this.getName());
            return;
        }
        if (distance < 2.0) {
            super.getDamageHandler().increaseDamage(twoBlocksPerLevel * level, event, this.getName());
        }
    }
}
