package net.crankedpvp.staff.tasks;

import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.staff.StaffPlugin;
import org.bukkit.Location;
import org.bukkit.Sound;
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
            Player player = playerLocationEntry.getKey();
            Location location = playerLocationEntry.getValue();
            if(!player.getLocation().equals(location)) {
                player.sendMessage(CC.translate("&b&lFreeze &8" + Arrow.arrow() + "&7Do not logout while you are frozen"));
                player.playSound(player.getLocation(), Sound.NOTE_BASS_DRUM, 2.0f, 2.0f);
            }
            player.teleport(location, PlayerTeleportEvent.TeleportCause.UNKNOWN);
        }
    }

}
