package net.crankedpvp.lootfilter;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.lootfilter.commands.LootFilterCommand;
import net.crankedpvp.lootfilter.data.LootFilterManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class LootFilterPlugin extends JavaPlugin {
    @Getter
    private static LootFilterPlugin instance;
    public LootFilterManager lootFilterManager;
    private CommandManager commandManager;


    @Override
    public void onEnable() {
        instance = this;
        this.lootFilterManager = new LootFilterManager();
        lootFilterManager.loadAll();
        this.commandManager = new CommandManager(this);
        this.commandManager.register(new LootFilterCommand());
        Bukkit.getScheduler().scheduleAsyncRepeatingTask(this, () -> {
            System.out.println("[LootFilter] Started auto saving lootfilter data");
            lootFilterManager.saveAll();
            System.out.println("[LootFilter] Finished auto saving lootfilter data");
        },60L, 10*20*60);
    }

    @Override
    public void onDisable() {
        lootFilterManager.saveAll();
        instance = null;

    }
}
