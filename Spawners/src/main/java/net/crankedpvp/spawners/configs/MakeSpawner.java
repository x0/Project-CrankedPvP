package net.crankedpvp.spawners.configs;

import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.spawners.data.spawners.SpawnerData;
import org.bukkit.Location;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.EntityType;

import java.io.File;
import java.io.IOException;

public class MakeSpawner {

    public static void newFileItem(Location location, EntityType type, int amount) {
        File file = new File(SpawnerPlugin.getInstance().getDataFolder().toString() + "/data/" + SpawnerData.toString(location) + ".yml");

        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException exception) {
                System.out.println("Unable to create yml file. Printing stack...");
                exception.printStackTrace();
            }
        }

        YamlConfiguration ymlFile = YamlConfiguration.loadConfiguration(file);

        ymlFile.set("location", SpawnerData.toString(location));
        ymlFile.set("type", type.name());
        ymlFile.set("amount", amount);

        SpawnerData data = new SpawnerData(type, amount);
        SpawnerPlugin.getInstance().getSpawnersMap().put(location, data);


        try {
            ymlFile.save(file);
        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }
}
