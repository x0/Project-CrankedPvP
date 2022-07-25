package net.crankedpvp.spawners.configs;

import me.astropvp.astrospawners.AstroSpawners;
import me.astropvp.astrospawners.data.SpawnerData;
import org.bukkit.Location;

import java.io.File;

public class DeleteSpawner {
    public static void delete(Location location) {
        File file = new File(AstroSpawners.getInstance().getDataFolder().toString() + "/data/" + SpawnerData.toString(location) + ".yml");

        // Delete the file as we don't need it anymore!
        if (file.exists()) {
            file.delete();
        }
        // Delete the data from memory as we don't need it anymore!
        AstroSpawners.getInstance().getSpawnersMap().remove(location);

    }
}
