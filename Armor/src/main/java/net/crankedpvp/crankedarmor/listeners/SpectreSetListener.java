package net.crankedpvp.crankedarmor.listeners;

import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.armorsets.SpectreArmorSet;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class SpectreSetListener implements Listener {
    @EventHandler
    public void onDamaged(EntityDamageByEntityEvent e) {
        if (e.getEntity() instanceof Player) {
            Player attacked = (Player) e.getEntity();
            if (CrankedArmorAPI.getCurrentArmorSet(attacked) != null && CrankedArmorAPI.getCurrentArmorSet(attacked).getID().equals("spectre")) {
                SpectreArmorSet spectreSet = (SpectreArmorSet) CrankedArmorAPI.getCurrentArmorSet(attacked);
                if (spectreSet.immuneList.contains(attacked.getUniqueId())) {
                    e.setCancelled(true);
                }
            }
        }
    }
}
