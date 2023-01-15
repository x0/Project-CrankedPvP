package net.crankedpvp.crankedenchants.enchantments.mythic;

import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.events.EnchantProcOnEntityEvent;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.SlownessEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;

public class Metaphysical extends Enchantment {

    public Metaphysical() {
        super("Metaphysical", EnchantTier.MYTHIC, false, 4, GearType.BOOTS, "Has a chance to resist slowness and", "blindness effects being applied.");
    }

    @EventHandler
    public void runEnchantDamageProcEvent(EnchantProcOnEntityEvent event) {
        if (!(event.getEnchantment() instanceof SlownessEnchant)) return;
        if (!(event.getVictim() instanceof Player)) return;
        if (CrankedEnchantsAPI.hasEnchantment((Player) event.getVictim(), this)) {
            event.setCancelled(true);
        }
    }
}
