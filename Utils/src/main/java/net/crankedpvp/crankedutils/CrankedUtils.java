package net.crankedpvp.crankedutils;

import lombok.SneakyThrows;
import net.crankedpvp.crankedutils.commands.ReloadConfigCommand;
import net.crankedpvp.crankedutils.listeners.ArmorListener;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import net.crankedpvp.crankedutils.utils.cache.CacheManager;
import net.crankedpvp.crankedutils.utils.config.ConfigManager;
import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class CrankedUtils extends JavaPlugin {

    @Getter
    public static CrankedUtils instance;

    private CacheManager cacheManager;
    private ConfigManager configManager;
    private WorldGuardUtils worldGuardUtils;
    private DamageHandler damageHandler;
    private CommandManager commandManager;

    @SneakyThrows
    @Override
    public void onEnable() {
        instance = this;

        this.configManager = new ConfigManager(this);
        this.configManager.setupFiles();

        this.cacheManager = new CacheManager();

        this.worldGuardUtils = new WorldGuardUtils();
        this.damageHandler = new DamageHandler(this);

        PluginManager pm = Bukkit.getPluginManager();
        pm.registerEvents(new ArmorListener(), this);

        this.commandManager = new CommandManager(this);
        this.commandManager.register(new ReloadConfigCommand(this));

        FactionUtils.init();

    }

    @Override
    public void onDisable() {
        FactionUtils.destroy();
        instance = null;
    }
}
