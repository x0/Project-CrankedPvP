package net.crankedpvp.rps.listeners;

import net.crankedpvp.rps.RPSPlugin;
import net.crankedpvp.rps.players.PlayerData;
import net.crankedpvp.rps.players.wages.InventoryEnum;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;

public class TopGuiListener implements Listener {
    private final RPSPlugin core;

    public TopGuiListener(RPSPlugin core) {
        this.core = core;
    }

    @EventHandler
    private void onClick(InventoryClickEvent e) {
        if (!(e.getWhoClicked() instanceof Player))
            return;
        Player player = (Player)e.getWhoClicked();
        PlayerData data = this.core.getPlayerDataManager().getData(player);
        Inventory inv = e.getInventory();
        if (data.getInventoryEnum() != InventoryEnum.TOP_STATS_GUI || !inv.equals(data.getInventory()))
            return;
        e.setCancelled(true);
    }
}
