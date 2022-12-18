package net.crankedpvp.staff.tasks;

import net.crankedpvp.staff.StaffPlugin;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.Map;

public class FreezeTeleportTask extends BukkitRunnable {

    private final StaffPlugin plugin;
    public FreezeTeleportTask(StaffPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        for(Map.Entry<Player, Location> playerLocationEntry : this.plugin.getFreezeManager().getFrozenPlayers().entrySet()) {
            playerLocationEntry.getKey().teleport(playerLocationEntry.getValue(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
        }
    }

}
