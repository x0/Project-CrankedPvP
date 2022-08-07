package net.crankedpvp.collect;

import lombok.Getter;
import net.crankedpvp.collect.commands.CollectCommand;
import net.crankedpvp.collect.commands.CollectSaveCommand;
import net.crankedpvp.collect.listeners.PlayerListener;
import net.crankedpvp.collect.struct.CollectCategory;
import net.crankedpvp.collect.struct.CollectManager;
import net.crankedpvp.collect.struct.PlayerCollect;
import net.crankedpvp.storageutils.StorageUtils;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.UUID;

@Getter
public class CollectPlugin extends JavaPlugin {
    @Getter
    private static CollectPlugin instance;
    private CollectManager collectManager;

    public void onEnable() {
        instance = this;

        this.collectManager = new CollectManager(this);
        this.collectManager.loadAll();

        this.registerCommands();
        Bukkit.getPluginManager().registerEvents(new PlayerListener(), this);
        Bukkit.getScheduler().scheduleAsyncRepeatingTask(this, ()-> {
            System.out.println("[Collect] Started auto saving all collects");
            collectManager.saveAll();
            System.out.println("[Collect] Finished auto saving all collects");
            final OfflinePlayer[] onlinePlayers = Bukkit.getOfflinePlayers();
            for (OfflinePlayer player : onlinePlayers) {
                UUID uuid = player.getUniqueId();
                PlayerCollect playerCollect = getCollectManager().getFromCache(uuid.toString());
                if (playerCollect == null) continue;
                for (CollectCategory category : playerCollect.getCategories()) {
                    if (category.isExpired()) {
                        getCollectManager().removeCategoryFromCache(uuid.toString(), category);
                        System.out.println("[Collect] Removed category for " + uuid + " because it expired!");
                    }
                }
            }
        }, 60L, 20*60L);

    }

    public void onDisable() {
        this.collectManager.saveAll();
        instance = null;
    }

    private void registerCommands() {
        getCommand("collect").setExecutor(new CollectCommand());
        getCommand("collectsave").setExecutor(new CollectSaveCommand(this));
        getCommand("collectload").setExecutor(new CollectSaveCommand(this));
    }
}
