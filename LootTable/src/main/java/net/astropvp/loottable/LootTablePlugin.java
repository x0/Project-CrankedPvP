package net.astropvp.loottable;

import lombok.Getter;
import net.astropvp.loottable.data.LootTableManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class LootTablePlugin extends JavaPlugin {
    @Getter
    private static LootTablePlugin instance;
    private LootTableManager lootTableManager;
    @Override
    public void onEnable() {
        instance = this;
        this.lootTableManager = new LootTableManager(this);
        lootTableManager.loadAll();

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
