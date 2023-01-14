package net.crankedpvp.crankedenchants.enchantments.mythic;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.BowEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;

public class CriticalShot extends BowEventEnchant {

    @ConfigValue
    private double procChance = 0.03;

    public CriticalShot() {
        super("Critical Shot", EnchantTier.MYTHIC, 5, GearType.BOW, "Arrows deal more damage depending on", "where you hit your target.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, Player victim, Player attacker, Arrow arrow, EnchantedItemBuilder enchantedItemBuilder) {
        if (Math.random() < procChance * enchantedItemBuilder.getEnchantmentLevel(this)) {
            double arrowHeight = arrow.getLocation().getY();
            double victimHeight = victim.getLocation().getY();

            if (arrowHeight - victimHeight > 1.9) {
                event.setDamage(event.getDamage(EntityDamageEvent.DamageModifier.BASE) * 1.5);
                return;
            }
            event.setDamage(event.getDamage(EntityDamageEvent.DamageModifier.BASE) * 1.2);
        }
    }
}
