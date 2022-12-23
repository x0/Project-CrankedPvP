package net.crankedpvp.adminweapons;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.adminweapons.commands.AdminWeaponsCommand;
import net.crankedpvp.adminweapons.listeners.HookListener;
import net.crankedpvp.adminweapons.listeners.PlayerListener;
import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.adminweapons.struct.AdminWeaponRegister;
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

    @Override
    public void onEnable() {
        instance = this;
        this.adminWeaponRegister = new AdminWeaponRegister(this);
        this.adminWeaponRegister.initialize();

        this.commandManager = new CommandManager(this);
        this.registerCommandCompletion();
        this.commandManager.register(new AdminWeaponsCommand(this));
        this.registerListeners(this.getServer().getPluginManager());
    }

    @Override
    public void onDisable() {

    }

    private void registerListeners(PluginManager pluginManager) {
        pluginManager.registerEvents(new PlayerListener(this), this);
        pluginManager.registerEvents(new HookListener(), this);
    }

    private void registerCommandCompletion() {
        this.commandManager.getCompletionHandler().register("#adminweapons", input -> this.adminWeaponRegister.getAdminWeapons().stream().map(AdminWeapon::getID).collect(Collectors.toList()));
        this.commandManager.getCompletionHandler().register("#boolean", input -> Arrays.asList("true", "false"));
    }

}
