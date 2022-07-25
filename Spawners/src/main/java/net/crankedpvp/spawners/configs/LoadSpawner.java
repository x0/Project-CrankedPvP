package net.crankedpvp.spawners.configs;

import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.spawners.data.spawners.SpawnerData;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.EntityType;

import java.io.File;

public class LoadSpawner {

    public static void load() {

        // Looping through all the files in a directory.
        File directory = new File(SpawnerPlugin.getInstance().getDataFolder() + File.separator + "data");
        File[] files = directory.listFiles();
        if (files == null || files.length == 0) {
            return;
        }
        for (File file : files) {
            if (file == null) { // Null check because those pesky files!
                return;
            }
            try {
                // Load the file into YAML because we need to get some values from it!
                YamlConfiguration ymlFile = YamlConfiguration.loadConfiguration(file);

                Location location = SpawnerData.fromString(ymlFile.getString("location"));
                int amount = Integer.parseInt(ymlFile.getString("amount"));
                EntityType type = EntityType.valueOf(ymlFile.getString("type"));

                if (Bukkit.getWorld(location.getWorld().getName()).getBlockAt(location) == null) {
                    file.delete();
                    continue;
                }

                if (Bukkit.getWorld(location.getWorld().getName()).getBlockAt(location).getType() != Material.MOB_SPAWNER) {
                    file.delete();
                    continue;
                }

                SpawnerData data = new SpawnerData(type, amount);
                SpawnerPlugin.getInstance().getSpawnersMap().put(location, data);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}
