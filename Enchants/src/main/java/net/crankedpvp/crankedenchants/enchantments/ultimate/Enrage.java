package net.crankedpvp.crankedenchants.enchantments.ultimate;

import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Enrage extends WeaponDamageEventEnchant {

    public Enrage() {
        super("Enrage", EnchantTier.ULTIMATE, 3, GearType.SWORD, "The lower your HP is, the more damage you deal.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int level) {
        double hpPercent = attacker.getHealth() / attacker.getMaxHealth();
        double multi = 0;
        if (hpPercent <= 0.75D)
            multi += 6;
        if (hpPercent <= 0.5D)
            multi += 6;
        if (hpPercent <= 0.25D)
            multi += 6;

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
