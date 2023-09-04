package net.crankedpvp.deadmanschest;

import com.massivecraft.factions.Factions;
import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.deadmanschest.commands.DeadmansChestCommand;
import net.crankedpvp.deadmanschest.inventory.DeadmansChestInventory;
import net.crankedpvp.deadmanschest.listeners.DestroyDeadmansChestListener;
import net.crankedpvp.deadmanschest.listeners.PlaceDeadmansChestItemListener;
import net.crankedpvp.deadmanschest.manager.DeadmansChestManager;
import net.crankedpvp.deadmanschest.tasks.UpdateNextDeadmansChestTimerTask;
import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;

public class DeadmansChestPlugin extends JavaPlugin {

    public static String WORLD = "";

    public final static String PREFIX = "&d&lDead Mans Chest &8➥ &7";

    @Getter
    private Calendar calendar;

    @Getter
    private static DeadmansChestPlugin instance;

    @Getter
    private DeadmansChestManager deadmansChestManager;
    @Getter
    private DeadmansChestInventory deadmansChestInventory;
    @Getter
    private CommandManager commandManager;


    @Override
    public void onEnable() {
        instance = this;

        this.saveDefaultConfig();

        this.commandManager = new CommandManager(this);
        this.commandManager.register(new DeadmansChestCommand(this));

        this.deadmansChestManager = new DeadmansChestManager(this);
        this.deadmansChestInventory = new DeadmansChestInventory(this);

        this.registerListeners();
        new UpdateNextDeadmansChestTimerTask(this).runTaskTimer(this, 40L, 20L);
        this.registerLocationsFromConfig();

        WORLD = this.getConfig().getString("DEADMANS_CHEST_WORLD");

        this.deadmansChestManager.setLastFactionWon((this.getConfig().getString("LAST_CAPTURED_ID").equals("0") || this.getConfig().getString("LAST_CAPTURED_ID") == null) ? null : Factions.getInstance().getFactionById(this.getConfig().getString("LAST_CAPTURED_ID")));
    }

    @Override
    public void onDisable() {

        this.deadmansChestManager.stop();
        this.saveLocationsToConfig();
        this.getConfig().set("LAST_CAPTURED_ID", this.getDeadmansChestManager().getLastFactionWon() == null ? "0" : this.getDeadmansChestManager().getLastFactionWon().getId());
        this.saveConfig();
        instance = null;
    }

    private void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new DestroyDeadmansChestListener(this), this);
        pluginManager.registerEvents(new PlaceDeadmansChestItemListener(this), this);
        //pluginManager.registerEvents(new PlayerListener(this), this);
    }

    public void saveLocationsToConfig() {
        final FileConfiguration yamlConfiguration = this.getConfig();
        final List<String> locations = new ArrayList<>();
        for(Location location : this.deadmansChestManager.getLocationList()) {
            locations.add(LocationSerializerDeserializer.serialize(location));
        }
        yamlConfiguration.set("Locations", locations);
        this.saveConfig();
    }

    private void registerLocationsFromConfig() {
        final FileConfiguration yamlConfiguration = this.getConfig();
        if(yamlConfiguration.contains("Locations")) {
            for(String string : yamlConfiguration.getStringList("Locations")) {
                this.deadmansChestManager.getLocationList().add(LocationSerializerDeserializer.deserialize(string));
            }
        }
    }

    public long getTimeUntilNextChest() {
        Calendar now = Calendar.getInstance(TimeZone.getTimeZone("America/New_York"));
        int currentHour = now.get(Calendar.HOUR_OF_DAY);
        if (currentHour < 6) {
            now.set(Calendar.HOUR_OF_DAY, 6);
            now.set(Calendar.MINUTE, 0);
            now.set(Calendar.SECOND, 0);
            return now.getTimeInMillis() - System.currentTimeMillis();
        } else if (currentHour < 18) {
            now.set(Calendar.HOUR_OF_DAY, 18);
            now.set(Calendar.MINUTE, 0);
            now.set(Calendar.SECOND, 0);
            return now.getTimeInMillis() - System.currentTimeMillis();
        } else {
            now.add(Calendar.DAY_OF_MONTH, 1);
            now.set(Calendar.HOUR_OF_DAY, 6);
            now.set(Calendar.MINUTE, 0);
            now.set(Calendar.SECOND, 0);
            return now.getTimeInMillis() - System.currentTimeMillis();
        }
    }

}
