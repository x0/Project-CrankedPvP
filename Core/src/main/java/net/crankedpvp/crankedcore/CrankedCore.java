package net.crankedpvp.crankedcore;

import lombok.Getter;
import net.crankedpvp.crankedcore.listeners.ChatListener;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class CrankedCore extends JavaPlugin {

    @Getter
    private static CrankedCore instance;
    public void onEnable() {
        instance = this;
    }

    public void onDisable() {
        instance = null;
    }

    public void registerListeners() {
        this.getServer().getPluginManager().registerEvents(new ChatListener(this), this);

    }
}
