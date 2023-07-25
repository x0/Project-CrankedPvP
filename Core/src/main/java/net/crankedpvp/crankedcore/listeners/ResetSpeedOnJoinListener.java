package net.crankedpvp.crankedcore.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class ResetSpeedOnJoinListener implements Listener {

    @EventHandler
    public void onJoinResetSpeed(PlayerJoinEvent event) {
        event.getPlayer().setWalkSpeed(0.2f);
        event.getPlayer().setFlySpeed(0.2f);
    }
}
