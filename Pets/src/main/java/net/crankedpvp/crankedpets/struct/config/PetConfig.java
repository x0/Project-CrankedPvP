package net.crankedpvp.crankedpets.struct.config;

import lombok.AccessLevel;
import lombok.Getter;
import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedpets.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;

@Getter
public class PetConfig {

    @Getter(value = AccessLevel.PRIVATE)
    private final CrankedPets plugin;
    private final String path;
    private FileConfiguration config;
    private final File configFile;
    private final Pet pet;

    public PetConfig(CrankedPets plugin, String path, Pet pet) {
        this.plugin = plugin;
        this.path = path;
        this.pet = pet;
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
        for (Field field : this.pet.getClass().getDeclaredFields()) {

            try {
                field.setAccessible(true);

                if (field.isAnnotationPresent(ConfigValue.class)) {
                    ConfigValue annotationValue = field.getAnnotation(ConfigValue.class);

                    String name = annotationValue.name().equals("") ? field.getName() : annotationValue.name();

                    String path = annotationValue.path().endsWith(".") ? annotationValue.path() : annotationValue.path() + ".";

                    if (!this.config.contains(path + name)) {
                        this.config.set(path + name, field.get(this.pet));
                        needSave = true;
                        continue;
                    }

                    Object fieldValue = this.config.get(path + name);

                    if (fieldValue instanceof String) fieldValue = CC.translate((String) fieldValue);

                    field.set(this.pet, fieldValue);
                }
            } catch (IllegalAccessException | NullPointerException | IllegalArgumentException e) {
                Bukkit.getConsoleSender().sendMessage(CC.translate("&c[CrankedPets] - Error invalid config value for pet " + pet.getName()));
            }
        }
        if (needSave) {
            saveConfig();
            reloadConfig();
        }
    }
}
