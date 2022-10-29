package net.crankedpvp.underworld.listeners;

import net.crankedpvp.crankedenchants.events.EnchantProcOnEntityEvent;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

import static net.crankedpvp.underworld.UnderworldPlugin.UNDERWORLD_WORLD_NAME;

public class UnderworldEnchantsListener implements Listener {

    @EventHandler(priority = EventPriority.LOW)
    public void onDamageToMobWithNonUnderworldEnchant(EnchantProcOnEntityEvent event) {
        if (event.getEnchantment().getTier() == EnchantTier.UNDERWORLD) return;
        if (!event.getAttacker().getWorld().getName().equals(UNDERWORLD_WORLD_NAME)) return;
        event.setCancelled(true);
    }
}
