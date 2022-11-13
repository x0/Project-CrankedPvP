package net.crankedpvp.xpshop;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.xpshop.commands.XPShopCommand;
import org.bukkit.plugin.java.JavaPlugin;

public class XPShopPlugin extends JavaPlugin {

    @Getter
    private static XPShopPlugin instance;

    @Getter
    private CommandManager commandManager;

    @Override
    public void onEnable() {
        instance = this;
        this.commandManager.register(new XPShopCommand());
    }

    @Override
    public void onDisable() {
        instance = null;
    }
}
