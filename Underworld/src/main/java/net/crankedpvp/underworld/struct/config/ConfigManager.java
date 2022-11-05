package net.crankedpvp.underworld.struct.config;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.crankedpvp.crankedutils.utils.config.AbstractConfig;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.Map;

public class ConfigManager {

    @Getter
    private final Map<ConfigFile, AbstractConfig> configs = new HashMap<>();

    public ConfigManager(JavaPlugin plugin) {
        for (ConfigFile configFile : ConfigFile.values()) {
            AbstractConfig abstractConfig = new AbstractConfig(plugin, configFile.getFileName());
            this.configs.put(configFile, abstractConfig);
        }
    }

    public void setupFiles() {
        this.configs.values().forEach(AbstractConfig::setupConfigFile);
    }

    public void reloadFiles() {
        this.configs.values().forEach(AbstractConfig::reloadConfig);
    }

    public AbstractConfig getAbstractConfig(ConfigFile configFile) {
        return this.configs.get(configFile);
    }

    public FileConfiguration getConfig(ConfigFile configFile) {
        return getAbstractConfig(configFile).getConfig();
    }

    @Getter
    @RequiredArgsConstructor
    public enum ConfigFile {

        GEAR_SETTINGS("gear-settings.yml"),
        SETTINGS("settings.yml"),
        ;

        private final String fileName;

    }

}
