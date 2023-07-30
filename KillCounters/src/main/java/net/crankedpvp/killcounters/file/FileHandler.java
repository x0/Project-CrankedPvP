package net.crankedpvp.killcounters.file;

import net.crankedpvp.killcounters.KillCounterPlugin;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;

public final class FileHandler {

    private final KillCounterPlugin pluginDelegate;

    public FileHandler(KillCounterPlugin pluginDelegate) {
        this.pluginDelegate = pluginDelegate;
    }

    public void load() {
        loadLanguage();
    }


    private void loadLanguage() {
        File file = new File(pluginDelegate.getDataFolder(), "language.yml");
        YamlConfiguration config = new YamlConfiguration();

        if (!file.exists()) {
            file.getParentFile().mkdir();
            pluginDelegate.saveResource(file.getName(),false);
        }

        try {
            config.load(file);
        } catch (IOException | InvalidConfigurationException e) {
            throw new RuntimeException(e);
        } finally {
            for (Language entry : Language.values()) {
                String path = entry.getPath();
                if (config.isList(path)) {
                    entry.setValue(config.getStringList(path));
                    continue;
                }
                entry.setValue(config.getString(path));
            }
        }
    }
}