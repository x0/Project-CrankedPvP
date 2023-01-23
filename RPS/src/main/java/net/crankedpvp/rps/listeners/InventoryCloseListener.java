package net.crankedpvp.rps.listeners;

import net.crankedpvp.rps.RPSPlugin;
import net.crankedpvp.rps.players.PlayerData;
import net.crankedpvp.rps.players.wages.InventoryEnum;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;

public class InventoryCloseListener implements Listener {
    private final RPSPlugin core;

    public InventoryCloseListener(RPSPlugin core) {
        this.core = core;
    }

    @EventHandler
    private void onClose(InventoryCloseEvent e) {
        if (!(e.getPlayer() instanceof Player))
            return;
        Player player = (Player)e.getPlayer();
        PlayerData data = this.core.getPlayerDataManager().getData(player);
        if (data.getInventory() != null) {
            data.setInventoryEnum(InventoryEnum.NONE);
            data.setInventory(null);
            data.setChoosePlayer(null);
        }
    }
}
