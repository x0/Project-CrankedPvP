package net.crankedpvp.crankedcore;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.crankedcore.commands.BlessCommand;
import net.crankedpvp.crankedcore.commands.GodsetCommand;
import net.crankedpvp.crankedcore.commands.InvseeCommand;
import net.crankedpvp.crankedcore.commands.PotsCommand;
import net.crankedpvp.crankedcore.language.LanguageHandler;
import net.crankedpvp.crankedcore.listeners.ChatListener;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class CrankedCore extends JavaPlugin {

    @Getter
    private LanguageHandler languageHandler;

    @Getter
    private Economy economy;

    private CommandManager commandManager;

    @Getter
    private static CrankedCore instance;

    public void onEnable() {
        instance = this;
        this.commandManager = new CommandManager(this);
        this.languageHandler = new LanguageHandler(this);
        this.languageHandler.load();

        setupEconomy();
        registerCommands();
        registerListeners();


    }

    public void onDisable() {
        instance = null;
    }

    private void registerListeners() {
        this.getServer().getPluginManager().registerEvents(new ChatListener(this), this);
    }

    private void registerCommands() {
        this.commandManager.register(new BlessCommand(this));
        this.commandManager.register(new InvseeCommand(this));
        this.commandManager.register(new PotsCommand(this));
        this.commandManager.register(new GodsetCommand(this));
    }

    private void setupEconomy() {
        RegisteredServiceProvider<Economy> provider = Bukkit.getServicesManager().getRegistration(Economy.class);
        if (provider != null) {
            this.economy = provider.getProvider();
        }
    }
}
