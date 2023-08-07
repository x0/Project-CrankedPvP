package net.crankedpvp.crankedenchants.enchantments.ultimate;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Enrage extends WeaponDamageEventEnchant {

    @ConfigValue
    private double hpPercent75 = 10;
    @ConfigValue
    private double hpPercent50 = 10;
    @ConfigValue
    private double hpPercent25 = 10;


    public Enrage() {
        super("Enrage", EnchantTier.ULTIMATE, 3, GearType.SWORD, "The lower your HP is, the more damage you deal.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int level) {
        double hpPercent = attacker.getHealth() / attacker.getMaxHealth();
        double multi = 0;
        if (hpPercent <= 0.75D)
            multi += this.hpPercent75;
        if (hpPercent <= 0.5D)
            multi += this.hpPercent50;
        if (hpPercent <= 0.25D)
            multi += this.hpPercent25;

        /*
        if (hpPercent <= 0.75D)
            multi += 10;
        if (hpPercent <= 0.5D)
            multi += 10;
        if (hpPercent <= 0.25D)
            multi += 10;

         */

        if (multi == 0) return;
        super.getDamageHandler().increaseDamage(multi, event, this.getName());
    }
}
