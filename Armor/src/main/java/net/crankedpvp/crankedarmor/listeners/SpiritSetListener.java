package net.crankedpvp.crankedarmor.listeners;

import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedutils.enums.ArmorType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerItemDamageEvent;

public class SpiritSetListener implements Listener {
    @EventHandler
    public void onArmorDamage(PlayerItemDamageEvent e) {
        if (CrankedArmorAPI.getCurrentArmorSet(e.getPlayer()) != null && CrankedArmorAPI.getCurrentArmorSet(e.getPlayer()).getID().equals("spirit")) {
            e.setDamage((int) (e.getDamage()*0.5));
        }
    }
}
