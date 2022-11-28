package net.crankedpvp.voyages.struct.config;

import lombok.AccessLevel;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.struct.annotations.ConfigValue;
import net.crankedpvp.voyages.struct.room.Reloadable;
import net.crankedpvp.voyages.struct.room.VoyageRoom;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;

@Getter
public class RoomConfig {

    @Getter(value = AccessLevel.PRIVATE)
    private final VoyagePlugin plugin;
    private final String path;
    private FileConfiguration config;
    private final File configFile;
    private final VoyageRoom voyageRoom;

    public RoomConfig(VoyagePlugin plugin, String path, VoyageRoom voyageRoom) {
        this.plugin = plugin;
        this.path = path;
        this.voyageRoom = voyageRoom;
        this.configFile = new File(plugin.getDataFolder(), path);
    }

    public void setupConfigFile() {
        this.createDefaultFile();
        this.config = YamlConfiguration.loadConfiguration(configFile);

        this.loadVariables();

        boolean result = this.saveConfig();
        if (result) this.loadConfigFromDisk();

    }

    public boolean saveConfig() {
        try {
            config.save(configFile);
            return true;
        } catch (IOException e) {
            plugin.getLogger().severe("Could not save config file for " + path);
            e.printStackTrace();
        }
        return false;
    }

    public void createDefaultFile() {
        if (!configFile.exists()) {
            try {
                configFile.getParentFile().mkdirs();
                configFile.createNewFile();
            } catch (IOException e) {
                plugin.getLogger().severe("Could not create config file for " + path);
                e.printStackTrace();
            }
        }
    }

    public void reloadConfig() {
        config = YamlConfiguration.loadConfiguration(configFile);
        this.loadVariables();
    }

    public void loadConfigFromDisk() {
        try {
            config.load(configFile);
        } catch (IOException | InvalidConfigurationException e) {
            plugin.getLogger().severe("Could not load config for " + path);
            e.printStackTrace();
        }
    }

    public void loadVariables() {
        boolean needSave = false;
        for (Field field : this.voyageRoom.getClass().getDeclaredFields()) {

            try {
                field.setAccessible(true);

                if (field.isAnnotationPresent(ConfigValue.class)) {
                    ConfigValue annotationValue = field.getAnnotation(ConfigValue.class);

                    String name = annotationValue.name().equals("") ? field.getName() : annotationValue.name();

                    String path = annotationValue.path().endsWith(".") ? annotationValue.path() : annotationValue.path() + ".";

                    if (!this.config.contains(path + name)) {
                        this.config.set(path + name, field.get(this.voyageRoom));
                        needSave = true;
                        continue;
                    }

                    Object configValue = this.config.get(path + name);

                    if (configValue instanceof String) {
                        configValue = CC.translate((String) configValue);

                        if (field.getType() == Location.class) {
                            field.set(this.voyageRoom, LocationSerializerDeserializer.deserialize((String) configValue));
                        }
                    }

                    if (field.getType() != Location.class) {
                        field.set(this.voyageRoom, configValue);
                    }
                }
            } catch (IllegalAccessException | NullPointerException | IllegalArgumentException e) {
                Bukkit.getConsoleSender().sendMessage(CC.translate("&c[Voyages] - Error invalid config value for room " + voyageRoom.getName()));
            }

            if (this.voyageRoom instanceof Reloadable) {
                Reloadable reloadableEnchantment = ((Reloadable) this.voyageRoom);
                reloadableEnchantment.reloadValues();
            }
        }
        if (needSave) {
            saveConfig();
            reloadConfig();
        }
    }

}
