package net.crankedpvp.teams.listeners;

import net.crankedpvp.teams.Teams;
import net.crankedpvp.teams.TeamsAPI;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerDisconnectListener implements Listener {

    private final Teams plugin;
    public PlayerDisconnectListener(Teams plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void disconnect(PlayerQuitEvent event) {
        if(event.getPlayer() == null) return;
        Player player = event.getPlayer();
        if(!TeamsAPI.hasTeam(player)) return;
        if(TeamsAPI.isTeamLeader(player)) {
            TeamsAPI.deleteTeam(player);
            return;
        }
        TeamsAPI.removePlayerFromTeam(player);
    }
}
