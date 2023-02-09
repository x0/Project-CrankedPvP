package net.crankedpvp.bosses.struct.config;

import lombok.Getter;
import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.struct.Boss;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.HashMap;
import java.util.Map;

public class BossConfigManager {

    @Getter
    private final Map<Boss, BossConfig> configs = new HashMap<>();

    public BossConfigManager(BossPlugin plugin) {
        for (Boss boss : plugin.getBossRegister().getBosses()) {
            BossConfig BossConfig = new BossConfig(plugin, "bosses/" + boss.getID() + ".yml", boss);
            configs.put(boss, BossConfig);
        }
    }

    public void setupFiles() {
        configs.values().forEach(BossConfig::setupConfigFile);
    }

    public void reloadFiles() {
        configs.values().forEach(BossConfig::reloadConfig);
    }

    public BossConfig getAbstractConfig(Boss Boss) {
        return configs.get(Boss);
    }

    public FileConfiguration getConfig(Boss Boss) {
        return getAbstractConfig(Boss).getConfig();
    }
}
