package net.crankedpvp.staff.listeners;

import net.crankedpvp.staff.StaffPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class PlayerChatListener implements Listener {

    private final StaffPlugin plugin;
    public PlayerChatListener(StaffPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void playerChat(AsyncPlayerChatEvent event) {
        if(this.plugin.getGhostMuteManager().isPlayerInGhostMute(event.getPlayer())) {
            event.setCancelled(true);
            return;
        }
    }
}
