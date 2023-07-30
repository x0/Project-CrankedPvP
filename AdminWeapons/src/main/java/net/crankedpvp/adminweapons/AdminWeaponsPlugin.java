package net.crankedpvp.adminweapons;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.adminweapons.commands.AdminWeaponsCommand;
import net.crankedpvp.adminweapons.inventory.AdminWeaponsInventory;
import net.crankedpvp.adminweapons.listeners.HookListener;
import net.crankedpvp.adminweapons.listeners.PlayerListener;
import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.adminweapons.struct.AdminWeaponRegister;
import net.crankedpvp.adminweapons.struct.config.AdminWeaponsConfigManager;
import net.crankedpvp.adminweapons.struct.config.ConfigManager;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;
import java.util.stream.Collectors;

public class AdminWeaponsPlugin extends JavaPlugin {

    @Getter
    private static AdminWeaponsPlugin instance;
    @Getter
    private AdminWeaponRegister adminWeaponRegister;
    @Getter
    private CommandManager commandManager;
    @Getter
    private AdminWeaponsConfigManager adminWeaponsConfigManager;
    @Getter
    private ConfigManager configManager;

    @Getter
    private AdminWeaponsInventory adminWeaponsInventory;

    @Override
    public void onEnable() {
        instance = this;
        this.adminWeaponRegister = new AdminWeaponRegister(this);
        this.adminWeaponRegister.initialize();

        this.configManager = new ConfigManager(this);
        this.configManager.setupFiles();

        this.adminWeaponsConfigManager = new AdminWeaponsConfigManager(this);
        this.adminWeaponsConfigManager.setupFiles();

        this.commandManager = new CommandManager(this);
        this.registerCommandCompletion();
        this.commandManager.register(new AdminWeaponsCommand(this));
        this.registerListeners(this.getServer().getPluginManager());

        this.adminWeaponsInventory = new AdminWeaponsInventory();
    }

    @Override
    public void onDisable() {

    }

    private void registerListeners(PluginManager pluginManager) {
        pluginManager.registerEvents(new PlayerListener(this), this);
        pluginManager.registerEvents(new HookListener(this), this);
    }

    private void registerCommandCompletion() {
        this.commandManager.getCompletionHandler().register("#adminweapons", input -> this.adminWeaponRegister.getAdminWeapons().stream().map(AdminWeapon::getID).collect(Collectors.toList()));
        this.commandManager.getCompletionHandler().register("#boolean", input -> Arrays.asList("true", "false"));
    }

}
