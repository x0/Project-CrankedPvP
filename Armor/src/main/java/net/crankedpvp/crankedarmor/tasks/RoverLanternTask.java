package net.crankedpvp.crankedarmor.tasks;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class RoverLanternTask extends BukkitRunnable {
    public static  Map<UUID, ArmorStand> lanterned = new HashMap<>();
    @Override
    public void run() {
        for (Map.Entry<UUID, ArmorStand> entry : lanterned.entrySet()) {
            UUID uuid = entry.getKey();
            ArmorStand armorStand = entry.getValue();
            Player player = Bukkit.getPlayer(uuid);
            if (player == null || !player.isOnline()) {
                stop(uuid);
                continue;
            }
            Location location = player.getLocation();
            armorStand.teleport(new Location(location.getWorld(), location.getX(), location.getY()+2.25, location.getZ()));
        }
    }

    public static void stop(UUID uuid) {
        if (lanterned.containsKey(uuid)) {
            lanterned.get(uuid).remove();
            lanterned.remove(uuid);
        }
    }
}
