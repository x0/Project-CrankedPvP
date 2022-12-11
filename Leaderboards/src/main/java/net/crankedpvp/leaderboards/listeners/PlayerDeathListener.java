package net.crankedpvp.leaderboards.listeners;

import net.crankedpvp.leaderboards.LeaderboardsPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class PlayerDeathListener implements Listener {

    private LeaderboardsPlugin plugin;
    public PlayerDeathListener(LeaderboardsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void playerDeathEvent(PlayerDeathEvent event) {
        if(event.getEntity() == null) return;
        this.plugin.getPlayerStatsManager().getFromCache(event.getEntity().getUniqueId()).incrementDeaths();
        if(event.getEntity().getKiller() == null) return;
        this.plugin.getPlayerStatsManager().getFromCache(event.getEntity().getKiller().getUniqueId()).incrementKills();
    }
}
