package net.crankedpvp.shop.handlers;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;

public class ShopsFile {

    private File f;
    private FileConfiguration fc = new YamlConfiguration();

    public ShopsFile(JavaPlugin instance) {
        instance.saveResource("shops.yml", false);
        this.f = new File(instance.getDataFolder(), "shops.yml");

        try {
            fc.load(f);
        } catch (Exception ev) {
            ev.printStackTrace();
        }
    }

    public FileConfiguration getFc() {
        return fc;
    }
}
