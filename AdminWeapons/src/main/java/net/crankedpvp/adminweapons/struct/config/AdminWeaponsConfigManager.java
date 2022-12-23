package net.crankedpvp.adminweapons.struct.config;

import lombok.Getter;
import net.crankedpvp.adminweapons.AdminWeaponsPlugin;
import net.crankedpvp.adminweapons.struct.AdminWeapon;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.HashMap;
import java.util.Map;

public class AdminWeaponsConfigManager {

    @Getter
    private final Map<AdminWeapon, AdminWeaponsConfig> configs = new HashMap<>();

    public AdminWeaponsConfigManager(AdminWeaponsPlugin plugin) {
        for (AdminWeapon adminWeapon : plugin.getAdminWeaponRegister().getAdminWeapons()) {
            AdminWeaponsConfig adminWeaponsConfig = new AdminWeaponsConfig(plugin, "weapons/" + adminWeapon.getID() + ".yml", adminWeapon);
            configs.put(adminWeapon, adminWeaponsConfig);
        }
    }

    public void setupFiles() {
        configs.values().forEach(AdminWeaponsConfig::setupConfigFile);
    }

    public void reloadFiles() {
        configs.values().forEach(AdminWeaponsConfig::reloadConfig);
    }

    public AdminWeaponsConfig getAbstractConfig(AdminWeapon adminWeapon) {
        return configs.get(adminWeapon);
    }

    public FileConfiguration getConfig(AdminWeapon adminWeapon) {
        return getAbstractConfig(adminWeapon).getConfig();
    }
}
