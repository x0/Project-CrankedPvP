package net.crankedpvp.crankedenchants.enchantments.common;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.BowEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Zeus extends BowEventEnchant {

    @ConfigValue
    private double procChance = 0.06;

    public Zeus() {
        super("Zeus", EnchantTier.COMMON, 3, GearType.BOW, "&fChance to smite ur victim", "during combat");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, Player victim, Player attacker, Arrow arrow, EnchantedItemBuilder enchantedItemBuilder) {
        if (Math.random() < procChance) {
            victim.getWorld().strikeLightningEffect(victim.getLocation());
            victim.setHealth(victim.getHealth() - enchantedItemBuilder.getEnchantmentLevel(this));
        }
    }
}
