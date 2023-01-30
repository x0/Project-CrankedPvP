package net.crankedpvp.customblocks;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.customblocks.commands.CustomBlockCommand;
import net.crankedpvp.customblocks.data.CustomBlockManager;
import net.crankedpvp.customblocks.listeners.CustomBlockBreakListener;
import net.crankedpvp.customblocks.listeners.CustomBlockListener;
import net.crankedpvp.customblocks.listeners.CustomBlockPlaceListener;
import net.crankedpvp.customblocks.struct.CustomBlock;
import net.crankedpvp.customblocks.struct.typeadapters.CustomBlockDeserializer;
import net.crankedpvp.customblocks.tasks.TickAbleBlocksRunnable;
import net.crankedpvp.customblocks.utils.config.ConfigManager;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.gson.Gson;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class CustomBlocks extends JavaPlugin {
    @Getter
    public static CustomBlocks instance;
    private CustomBlockManager customBlockManager;
    private CommandManager commandManager;
    private ConfigManager configManager;
    private Gson gson;

    public void onEnable() {
        instance = this;
        this.gson = StorageUtils.getInstance()
                .getGson()
                .newBuilder()
                .registerTypeAdapter(CustomBlock.class, new CustomBlockDeserializer()).setLenient()
                .create();
        this.commandManager = new CommandManager(this, true);
        commandManager.register(new CustomBlockCommand());
        this.customBlockManager = new CustomBlockManager(this);
        customBlockManager.loadAll();
        Bukkit.getScheduler().scheduleAsyncRepeatingTask(this, ()-> {
            customBlockManager.saveAll();
        }, 40L, 15*60*20L);

        this.configManager = new ConfigManager(this);
        configManager.setupFiles();
        registerListeners();
        registerTasks();

    }

    public void onDisable() {
        customBlockManager.saveAll();
        instance = null;
    }

    public void registerListeners() {
        getServer().getPluginManager().registerEvents(new CustomBlockListener(this), this);
        getServer().getPluginManager().registerEvents(new CustomBlockBreakListener(this), this);
        getServer().getPluginManager().registerEvents(new CustomBlockPlaceListener(this), this);
    }

    public void registerTasks() {
        Bukkit.getScheduler().scheduleAsyncRepeatingTask(this, new TickAbleBlocksRunnable(), 40L, 20L);
    }
}
