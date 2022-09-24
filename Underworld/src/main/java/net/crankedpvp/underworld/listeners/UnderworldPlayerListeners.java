package net.crankedpvp.underworld.listeners;

import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.levels.UnderworldPlayer;
import net.crankedpvp.underworld.struct.levels.UnderworldPlayerManager;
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
        this.underworldPlayerManager.addToCache(new UnderworldPlayer(event.getPlayer().getUniqueId(), 0, 0));
    }
}
