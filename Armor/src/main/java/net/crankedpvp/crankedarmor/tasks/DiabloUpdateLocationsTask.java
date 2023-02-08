package net.crankedpvp.crankedarmor.tasks;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor

public class DiabloUpdateLocationsTask extends BukkitRunnable {

    private final UUID uuid;
    @Getter
    private final List<ArmorStand> armorStands;


    @Override
    public void run() {
        if (armorStands.isEmpty()) {
            this.cancel();
        }
        updateLocations();
    }

    public void updateLocations() {
            Player player = Bukkit.getPlayer(uuid);
            Location playerLocation = player.getLocation();
            double x = playerLocation.getX();
            double y = playerLocation.getY() + 1;
            double z = playerLocation.getZ();
            double angle = (2 * Math.PI) / 5;
            List<ArmorStand> armorStands = getArmorStands();
            for (int i = 0; i < armorStands.size(); i++) {
                ArmorStand armorStand = armorStands.get(i);
                double x1 = x + (1 * Math.cos(angle * i));
                double z1 = z + (1 * Math.sin(angle * i));
                Location location = new Location(playerLocation.getWorld(), x1, y + 1.5, z1);
                armorStand.teleport(location);
            }
        }

}
