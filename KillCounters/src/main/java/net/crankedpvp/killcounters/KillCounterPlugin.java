package net.crankedpvp.killcounters;


import de.tr7zw.nbtapi.NBTItem;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.killcounters.commands.KillCounterCommand;
import net.crankedpvp.killcounters.file.FileHandler;
import net.crankedpvp.killcounters.listeners.CounterApplyListener;
import net.crankedpvp.killcounters.listeners.DeathEventListener;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class KillCounterPlugin extends JavaPlugin {

    private static KillCounterPlugin instance;
    private CommandManager commandManager;
    private ItemStack killCounterOrbItemStack;
    private FileHandler fileHandler;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();
        setupKillCounterOrbItemStack();
        this.fileHandler = new FileHandler(this);
        this.fileHandler.load();
        this.commandManager = new CommandManager(this);
        this.commandManager.register(new KillCounterCommand(this));
        this.registerListeners();
    }

    private void setupKillCounterOrbItemStack() {
        ConfigurationSection configurationSection = this.getConfig().getConfigurationSection("Item");
        ItemStack itemStack = new ItemBuilder(Material.getMaterial(configurationSection.getString("Material")))
                .setName(configurationSection.getString("Name"))
                .setLore(configurationSection.getStringList("Lore"))
                .colorize()
                .build();
        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("savageCustomItem", "killCounter");
        this.killCounterOrbItemStack = nbtItem.getItem();
    }

    private void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new CounterApplyListener(this), this);
        pluginManager.registerEvents(new DeathEventListener(this), this);
    }

    public ItemStack getKillCounterOrbItemStack() {
        return this.killCounterOrbItemStack;
    }

    public static KillCounterPlugin getInstance() {
        return instance;
    }

    public FileHandler getFileHandler() {
        return fileHandler;
    }

}
