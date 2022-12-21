package net.crankedpvp.xpshop;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.xpshop.commands.XPShopCommand;
import net.crankedpvp.xpshop.language.LanguageHandler;
import net.crankedpvp.xpshop.struct.XPShopManager;
import net.crankedpvp.xpshop.utils.ConfigManager;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class XPShopPlugin extends JavaPlugin {

    @Getter
    private static XPShopPlugin instance;

    private CommandManager commandManager;
    private XPShopManager xpShopManager;
    private ConfigManager configManager;
    private LanguageHandler languageHandler;

    @Override
    public void onEnable() {
        instance = this;

        this.languageHandler = new LanguageHandler(this);
        this.languageHandler.load();

        this.configManager = new ConfigManager(this);
        configManager.setupFiles();

        this.xpShopManager = new XPShopManager(this);
        this.commandManager = new CommandManager(this, false);
        this.commandManager.register(new XPShopCommand());
    }

    @Override
    public void onDisable() {
        instance = null;
    }
}
