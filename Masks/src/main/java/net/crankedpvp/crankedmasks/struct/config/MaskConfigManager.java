package net.crankedpvp.crankedmasks.struct.config;

import lombok.Getter;
import net.crankedpvp.crankedmasks.CrankedMasks;
import net.crankedpvp.crankedmasks.struct.Mask;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.HashMap;
import java.util.Map;

public class MaskConfigManager {

    @Getter
    private final Map<Mask, MaskConfig> configs = new HashMap<>();

    public MaskConfigManager(CrankedMasks plugin) {
        for (Mask mask : plugin.getMasksRegister().getMasks()) {
            MaskConfig maskConfig = new MaskConfig(plugin, "masks/" + mask.getID() + ".yml", mask);
            configs.put(mask, maskConfig);
        }
    }

    public void setupFiles() {
        configs.values().forEach(MaskConfig::setupConfigFile);
    }

    public void reloadFiles() {
        configs.values().forEach(MaskConfig::reloadConfig);
    }

    public MaskConfig getAbstractConfig(Mask mask) {
        return configs.get(mask);
    }

    public FileConfiguration getConfig(Mask mask) {
        return getAbstractConfig(mask).getConfig();
    }
}
