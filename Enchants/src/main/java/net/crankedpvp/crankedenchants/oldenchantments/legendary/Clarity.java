package net.crankedpvp.crankedenchants.oldenchantments.legendary;

import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.events.EnchantProcOnEntityEvent;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.BlindingEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;

public class Clarity extends Enchantment {

    public Clarity() {
        super("Clarity", EnchantTier.LEGENDARY, false, 3, GearType.ARMOR, "Immune to Blindness up to level of clarity enchantment.");
    }

    @EventHandler
    public void runEnchantDamageProcEvent(EnchantProcOnEntityEvent event) {
        if (!(event.getEnchantment() instanceof BlindingEnchant)) return;
        if (!(event.getVictim() instanceof Player)) return;
        if (CrankedEnchantsAPI.hasEnchantment((Player) event.getVictim(), this)) {
            event.setCancelled(true);
        }
    }
}
