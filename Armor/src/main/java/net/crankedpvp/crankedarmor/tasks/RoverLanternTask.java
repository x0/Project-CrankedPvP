package net.crankedpvp.crankedarmor.tasks;

import net.crankedpvp.crankedarmor.CrankedArmor;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.*;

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
            armorStand.teleport(new Location(location.getWorld(), location.getX(), location.getY()+1, location.getZ()));
        }
    }

    public static void stop(UUID uuid) {
        if (lanterned.containsKey(uuid)) {
            lanterned.get(uuid).remove();
            lanterned.remove(uuid);
        }
    }
}
