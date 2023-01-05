package net.crankedpvp.showcase;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.showcase.commands.ShowcaseCommand;
import net.crankedpvp.showcase.data.ShowcaseManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class ShowcasePlugin extends JavaPlugin {
    private ShowcaseManager showcaseManager;
    private CommandManager commandManager;

    @Getter
    public static ShowcasePlugin instance;
    public void onEnable() {
        instance = this;
        this.showcaseManager = new ShowcaseManager(this);
        this.commandManager = new CommandManager(this, false);
        showcaseManager.loadAll();
        commandManager.register(new ShowcaseCommand());
        Bukkit.getScheduler().scheduleAsyncRepeatingTask(this, ()-> {
            showcaseManager.saveAll();
        }, 40L, 10*60*20);
    }

    public void onDisable() {
        showcaseManager.saveAll();
        instance = null;
    }
}
