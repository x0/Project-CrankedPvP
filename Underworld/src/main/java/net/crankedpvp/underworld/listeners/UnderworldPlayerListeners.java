package net.crankedpvp.underworld.listeners;

import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.events.UnderworldPlayerLevelUpEvent;
import net.crankedpvp.underworld.struct.levels.UnderworldPlayer;
import net.crankedpvp.underworld.struct.levels.UnderworldPlayerManager;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class UnderworldPlayerListeners implements Listener {

    private final UnderworldPlayerManager underworldPlayerManager;

    public UnderworldPlayerListeners(UnderworldPlugin plugin) {
        this.underworldPlayerManager = plugin.getUnderworldPlayerManager();
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        if (this.underworldPlayerManager.getCacheKeys().contains(event.getPlayer().getUniqueId())) return;
        this.underworldPlayerManager.addToCache(new UnderworldPlayer(event.getPlayer().getUniqueId(), 0, 0, WaveSpawnerTier.TIER_I, 0));
    }

    @EventHandler
    public void onPlayerLevelUp(UnderworldPlayerLevelUpEvent event) {
        event.getUnderworldPlayer().setWaveSpawnerTier(this.getPlayerTier(event.getUnderworldPlayer().getLevel()));
    }

    private WaveSpawnerTier getPlayerTier(double level) {
        int tierValue = (int) Math.min(Math.floor(level / 16), 5);
        return WaveSpawnerTier.values()[tierValue];
    }
}
