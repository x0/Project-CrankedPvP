package net.crankedpvp.crankedarmor.struct.config;

import lombok.Getter;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.HashMap;
import java.util.Map;

public class ArmorConfigManager {

    @Getter
    private final Map<ArmorSet, ArmorConfig> configs = new HashMap<>();

    public ArmorConfigManager(CrankedArmor plugin) {
        for (ArmorSet enchantment : plugin.getArmorSetRegister().getArmorSets()) {
            ArmorConfig armorConfig = new ArmorConfig(plugin, "sets/" + enchantment.getID() + ".yml", enchantment);
            configs.put(enchantment, armorConfig);
        }
    }

    public void setupFiles() {
        configs.values().forEach(ArmorConfig::setupConfigFile);
    }

    public void reloadFiles() {
        configs.values().forEach(ArmorConfig::reloadConfig);
    }

    public ArmorConfig getAbstractConfig(ArmorSet armorSet) {
        return configs.get(armorSet);
    }

    public FileConfiguration getConfig(ArmorSet armorSet) {
        return getAbstractConfig(armorSet).getConfig();
    }
}
