package net.crankedpvp.conquests;

import com.massivecraft.factions.Factions;
import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.conquests.commands.ConquestCommand;
import net.crankedpvp.conquests.inventory.ConquestInventory;
import net.crankedpvp.conquests.listeners.DestroyConquestListener;
import net.crankedpvp.conquests.listeners.PlaceConquestItemListener;
import net.crankedpvp.conquests.listeners.PlayerListener;
import net.crankedpvp.conquests.manager.ConquestManager;
import net.crankedpvp.conquests.tasks.UpdateNextConquestTimerTask;
import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;

public class ConquestsPlugin extends JavaPlugin {

    public static String WORLD = "";

    public final static String PREFIX = "&d&lConquests &8➥ &7";

    @Getter
    private Calendar calendar;

    @Getter
    private static ConquestsPlugin instance;

    @Getter
    private ConquestManager conquestManager;
    @Getter
    private ConquestInventory conquestInventory;
    @Getter
    private CommandManager commandManager;


    @Override
    public void onEnable() {
        instance = this;

        this.saveDefaultConfig();
        this.setupCalendar();

        this.commandManager = new CommandManager(this);
        this.commandManager.register(new ConquestCommand(this));

        this.conquestManager = new ConquestManager(this);
        this.conquestInventory = new ConquestInventory(this);

        this.registerListeners();
        new UpdateNextConquestTimerTask(this).runTaskTimer(this, 40L, 20L);
        this.registerLocationsFromConfig();

        WORLD = this.getConfig().getString("CONQUEST_WORLD");

        this.conquestManager.setLastFactionWon((this.getConfig().getString("LAST_CAPTURED_ID").equals("0") || this.getConfig().getString("LAST_CAPTURED_ID") == null) ? null : Factions.getInstance().getFactionById(this.getConfig().getString("LAST_CAPTURED_ID")));
    }

    @Override
    public void onDisable() {

        this.conquestManager.stop();
        this.saveLocationsToConfig();
        this.getConfig().set("LAST_CAPTURED_ID", this.getConquestManager().getLastFactionWon() == null ? "0" : this.getConquestManager().getLastFactionWon().getId());
        instance = null;
    }

    private void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new DestroyConquestListener(this), this);
        pluginManager.registerEvents(new PlaceConquestItemListener(this), this);
        pluginManager.registerEvents(new PlayerListener(this), this);
    }

    private void setupCalendar() {
        TimeZone estTimeZone = TimeZone.getTimeZone("America/New_York");
        this.calendar = Calendar.getInstance(estTimeZone);
        this.calendar.set(Calendar.DAY_OF_WEEK, Calendar.SATURDAY);
        this.calendar.set(Calendar.HOUR_OF_DAY, 16);
        this.calendar.set(Calendar.MINUTE, 0);
        this.calendar.set(Calendar.SECOND, 0);
    }


    public void saveLocationsToConfig() {
        final FileConfiguration yamlConfiguration = this.getConfig();
        final List<String> locations = new ArrayList<>();
        for(Location location : this.conquestManager.getLocationList()) {
            locations.add(LocationSerializerDeserializer.serialize(location));
        }
        yamlConfiguration.set("Locations", locations);
        this.saveConfig();
    }

    private void registerLocationsFromConfig() {
        final FileConfiguration yamlConfiguration = this.getConfig();
        if(yamlConfiguration.contains("Locations")) {
            for(String string : yamlConfiguration.getStringList("Locations")) {
                this.conquestManager.getLocationList().add(LocationSerializerDeserializer.deserialize(string));
            }
        }
    }
}
