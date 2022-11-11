package net.crankedpvp.duels.listeners;

import net.crankedpvp.duels.DuelsAPI;
import net.crankedpvp.duels.DuelsPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerDisconnectListener implements Listener {

    private DuelsPlugin plugin;
    public PlayerDisconnectListener(DuelsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void disconnectPlayer(PlayerQuitEvent event) {
        if(event.getPlayer() == null) return;
        Player player = event.getPlayer();
        if(!DuelsAPI.isPlayerInDuel(player)) return;
        DuelsAPI.eliminate(player);
    }

    @EventHandler
    public void kickPlayer(PlayerKickEvent event) {
        if(event.getPlayer() == null) return;
        Player player = event.getPlayer();
        if(!DuelsAPI.isPlayerInDuel(player)) return;
        DuelsAPI.eliminate(player);
    }

            /*
        DuelsAPI.getDuelTeamByPlayer(player).getDuelPlayerFromPlayer(player).setDead(true);
        player.getInventory().clear();
        player.getInventory().setHelmet(null);
        player.getInventory().setChestplate(null);
        player.getInventory().setLeggings(null);
        player.getInventory().setBoots(null);

         */
}
