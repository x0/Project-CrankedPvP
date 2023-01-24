package net.crankedpvp.crankedarmor.listeners;

import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;

public class AntiHarvesterListener implements Listener {

    @EventHandler
    public void onHarvest(PlayerInteractEvent event) {
        if(event.getClickedBlock() == null) return;
        if(event.getPlayer() == null) return;
        if(ItemUtils.isAirOrNull(event.getItem())) return;
        if(!event.getItem().getType().name().endsWith("_HOE")) return;
        if(event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        if(!CrankedArmorAPI.isWeapon(event.getItem())) return;
        event.setCancelled(true);
    }
}
