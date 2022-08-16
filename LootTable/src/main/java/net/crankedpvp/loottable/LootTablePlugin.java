package net.crankedpvp.loottable;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.loottable.commands.LootTableCommand;
import net.crankedpvp.loottable.data.LootTableManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class LootTablePlugin extends JavaPlugin {
    @Getter
    private static LootTablePlugin instance;
    private LootTableManager lootTableManager;
    private CommandManager commandManager;
    @Override
    public void onEnable() {
        instance = this;
        this.lootTableManager = new LootTableManager(this);
        lootTableManager.loadAll();
        this.commandManager = new CommandManager(this, true);
        commandManager.register(new LootTableCommand());
        Bukkit.getScheduler().scheduleAsyncRepeatingTask(this, ()-> {
            System.out.println("[LootTable] Started auto saving");
            lootTableManager.saveAll();
            System.out.println("[LootTable] Finished auto saving");

        }, 60L, 10*20*60);
    }

    @Override
    public void onDisable() {
        lootTableManager.saveAll();
        instance = null;
    }
}
