package net.crankedpvp.crankedcore.listeners;

import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class AutoFlyListener implements Listener {
    public void playerJoin(PlayerJoinEvent e) {
        e.getPlayer().setAllowFlight(true);
    }
}
