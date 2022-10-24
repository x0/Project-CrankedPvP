package net.crankedpvp.lootboxes.listeners;

import net.crankedpvp.lootboxes.CrankedLootboxes;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;

public class OpenLuckyBlockListener implements Listener {

    private final CrankedLootboxes plugin;
    public OpenLuckyBlockListener(CrankedLootboxes plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void openLuckyBlockListener(PlayerInteractEvent event) {
        if(event.getPlayer() == null) return;
        if(event.getItem() == null) return;
        if(event.getItem().getType() == Material.AIR) return;
    }

}
