package net.crankedpvp.rps.utilities;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;

public class CFG {
    private final JavaPlugin p;

    private final String filename;

    private FileConfiguration file;

    private File cfile;

    private final boolean saveResource;

    public CFG(JavaPlugin p, String string, boolean saveResource) {
        this.p = p;
        this.filename = String.valueOf(string) + ".yml";
        this.saveResource = saveResource;
        setup();
    }

    public void setup() {
        if (!this.p.getDataFolder().exists())
            this.p.getDataFolder().mkdir();
        this.cfile = new File(this.p.getDataFolder(), this.filename);
        if (!this.cfile.exists()) {
            try {
                this.cfile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
            if (this.saveResource)
                this.p.saveResource(this.filename, true);
        }
        reloadFile();
    }

    public void saveFile() {
        try {
            getFile().save(this.cfile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void reloadFile() {
        this.file = (FileConfiguration)YamlConfiguration.loadConfiguration(this.cfile);
    }

    public FileConfiguration getFile() {
        return this.file;
    }
}
