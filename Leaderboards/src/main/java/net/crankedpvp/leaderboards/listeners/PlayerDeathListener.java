package net.crankedpvp.leaderboards.listeners;

import net.crankedpvp.leaderboards.LeaderboardsPlugin;
import net.crankedpvp.leaderboards.struct.PlayerStats;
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
        PlayerStats victimStats = this.plugin.getPlayerStatsManager().getPlayerStats(event.getEntity().getUniqueId());
        victimStats.incrementDeaths();
        if(event.getEntity().getKiller() == null) return;
        PlayerStats killerStats = this.plugin.getPlayerStatsManager().getPlayerStats(event.getEntity().getKiller().getUniqueId());
        killerStats.incrementKills();
    }
}
