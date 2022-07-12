package net.crankedpvp.crankedenchants.enchantments.ultimate;

import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.events.SlownessEnchantProcEvent;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;

public class Metaphysical extends Enchantment {

    @ConfigValue
    private double procChance = 0.23;
    @ConfigValue
    private String message = "&8&l** METAPHYSICAL (&8{blocked-enchantment} blocked&l) **";

    public Metaphysical() {
        super("Metaphysical", EnchantTier.ULTIMATE, false, 4, EnchantType.BOOTS, "A chance to resist the slowness given by enemy Trap, Snare, and Pummel enchantments.", "At max level, you will only be affected approx. 10% of the time.");
    }

    @EventHandler
    public void runEnchantDamageProcEvent(SlownessEnchantProcEvent event) {
        if (!(event.getVictim() instanceof Player)) return;
        if (CrankedEnchantsAPI.hasEnchantment(((Player) event.getVictim()), this)) {
            if (Math.random() < procChance * CrankedEnchantsAPI.getEnchantmentLevel((Player) event.getVictim(), this)) {
                event.setCancelled(true);
                super.sendMessage(event.getVictim(), message, str -> str.replace("{blocked-enchantment}", event.getEnchantment().getName()));
            }
        }
    }
}
