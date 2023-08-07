package net.crankedpvp.crankedenchants.enchantments.elite;

import net.crankedpvp.crankedenchants.events.SlownessEnchantProcEvent;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.BowEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Entangle extends BowEventEnchant {

    @ConfigValue
    private double procChance = 0.005;

    public Entangle() {
        super("Entangle", EnchantTier.ELITE, 4, GearType.BOW, "Chance to immobilize your target when", "they are hit.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, Player victim, Player attacker, Arrow arrow,  EnchantedItemBuilder enchantedItemBuilder) {
        if (Math.random() < procChance * enchantedItemBuilder.getEnchantmentLevel(this)) {

            SlownessEnchantProcEvent slownessEnchantProcEvent = new SlownessEnchantProcEvent(attacker, victim, this, enchantedItemBuilder.getEnchantmentLevel(this));
            Bukkit.getPluginManager().callEvent(slownessEnchantProcEvent);

            if (event.isCancelled()) return;
            victim.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, 5, Integer.MAX_VALUE, true));
        }
    }
}
