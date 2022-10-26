package net.crankedpvp.cratekeys;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.cratekeys.commands.CommandAdminCrate;
import net.crankedpvp.cratekeys.enums.CrateKeyType;
import net.crankedpvp.cratekeys.listeners.CrateKeyInventoryListener;
import net.crankedpvp.cratekeys.listeners.CrateLogicListener;
import net.crankedpvp.cratekeys.managers.CrateDataManager;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class CrankedCrateKeysPlugin extends JavaPlugin {
    public static CrankedCrateKeysPlugin AstroCrateKeysPlugin;
    public static FileConfiguration config;
    private CommandManager commandManager;



    public void onEnable() {
        AstroCrateKeysPlugin = this;
        registerListeners();
        CrateDataManager.init();
        config = getConfig();
        this.commandManager = new CommandManager(this, true);
        this.registerCommandParameters();
        this.commandManager.register(new CommandAdminCrate());


    }

    public void onDisable() {
        CrateDataManager.onDisable();
        AstroCrateKeysPlugin = null;
    }


    private void registerListeners() {
        registerListener(new CrateLogicListener());
        registerListener(new CrateKeyInventoryListener());
    }

    public static void registerListener(Listener listener) {
        Bukkit.getPluginManager().registerEvents(listener, (Plugin) AstroCrateKeysPlugin);
    }


    public static CrankedCrateKeysPlugin getInstance() {
        return AstroCrateKeysPlugin;
    }

    private void registerCommandParameters() {
        this.commandManager.getParameterHandler().register(CrateKeyType.class, argument -> {
            CrateKeyType crateType = CrateKeyType.valueOf(String.valueOf(argument).toUpperCase());
            return new TypeResult(crateType, argument);
        });
    }


}
