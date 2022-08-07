package net.crankedpvp.cratekeys;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.cratekeys.commands.CommandAdminCrate;
import net.crankedpvp.cratekeys.enums.CrateType;
import net.crankedpvp.cratekeys.listeners.CrateKeyInventoryListener;
import net.crankedpvp.cratekeys.listeners.CrateLogicListener;
import net.crankedpvp.cratekeys.managers.CrateDataManager;

import net.crankedpvp.cratekeys.managers.CrateLootManager;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Getter
public class CrankedCrateKeysPlugin extends JavaPlugin {
    public static CrankedCrateKeysPlugin AstroCrateKeysPlugin;
    public static FileConfiguration config;
    private CommandManager commandManager;
    private CrateLootManager crateLootManager;



    public void onEnable() {
        AstroCrateKeysPlugin = this;
        registerListeners();
        CrateDataManager.init();
        config = getConfig();
        this.crateLootManager = new CrateLootManager();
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
        this.commandManager.getParameterHandler().register(CrateType.class, argument -> {
            CrateType crateType = CrateType.valueOf(String.valueOf(argument).toUpperCase());
            return new TypeResult(crateType, argument);
        });
    }


}
