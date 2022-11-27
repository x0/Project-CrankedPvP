package net.crankedpvp.staff.listeners;

import net.crankedpvp.staff.StaffPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerKickEvent;

public class PlayerKickListener implements Listener {

    private final StaffPlugin plugin;
    public PlayerKickListener(StaffPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void playerKick(PlayerKickEvent event) {
        if(event.getPlayer() == null) return;
        if(!this.plugin.getStaffManager().isPlayerInStaffMode(event.getPlayer())) return;
        this.plugin.getStaffManager().getStaffModeFromPlayer(event.getPlayer()).removePlayerFromStaffMode();
    }
}
