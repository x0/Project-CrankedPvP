package net.crankedpvp.spawners;

import lombok.Getter;
import net.crankedpvp.spawners.struct.ftop.FactionsTopManager;
import net.crankedpvp.spawners.language.LanguageHandler;
import net.crankedpvp.spawners.utils.ConfigManager;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class SpawnerPlugin extends JavaPlugin {

    @Getter
    private static SpawnerPlugin instance;

    private LanguageHandler languagehandler;
    private ConfigManager configManager;
    private FactionsTopManager factionsTopManager;

    @Override
    public void onEnable() {
        instance = this;

        this.languagehandler = new LanguageHandler(this);
        this.languagehandler.load();

        this.configManager = new ConfigManager(this);
        this.configManager.setupFiles();

        this.factionsTopManager = new FactionsTopManager(this);
    }

    @Override
    public void onDisable() {
        instance = null;
    }
}
