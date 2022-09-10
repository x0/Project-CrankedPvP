package net.crankedpvp.chattitles;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.chattitles.commands.TitleCommand;
import net.crankedpvp.chattitles.data.TitlePlayerManager;
import net.crankedpvp.chattitles.listeners.ApplyTitleVoucher;
import net.crankedpvp.chattitles.struct.TitleRegister;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class ChatTitlesPlugin extends JavaPlugin {

    @Getter
    private static ChatTitlesPlugin instance;

    @Getter
    private TitlePlayerManager titlePlayerManager;
    @Getter
    private TitleRegister titleRegister;
    private CommandManager commandManager;

    @Override
    public void onEnable() {
        instance = this;
        this.titleRegister = new TitleRegister(this);
        this.titleRegister.loadTitles();
        this.titleRegister.loadHiddenTitles();
        this.titlePlayerManager = new TitlePlayerManager(this);
        this.titlePlayerManager.loadAll();
        this.commandManager = new CommandManager(this);
        this.commandManager.register(new TitleCommand(this));

        this.registerListeners();
    }

    private void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new ApplyTitleVoucher(this), this);
    }

    @Override
    public void onDisable() {
        this.titleRegister.saveTitles();
        this.titleRegister.saveHiddenTitles();
        this.titlePlayerManager.saveAll();
    }
}
