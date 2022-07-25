package net.crankedpvp.spawners.configs;

import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.spawners.data.spawners.SpawnerData;
import org.bukkit.Location;

import java.io.File;

public class DeleteSpawner {
    public static void delete(Location location) {
        File file = new File(SpawnerPlugin.getInstance().getDataFolder().toString() + "/data/" + SpawnerData.toString(location) + ".yml");

        // Delete the file as we don't need it anymore!
        if (file.exists()) {
            file.delete();
        }
        // Delete the data from memory as we don't need it anymore!
        SpawnerPlugin.getInstance().getSpawnersMap().remove(location);

    }
}
