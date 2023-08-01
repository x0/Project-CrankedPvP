package net.crankedpvp.dtc;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import net.crankedpvp.dtc.commands.DTCCommand;
import net.crankedpvp.dtc.inventory.DTCInventory;
import net.crankedpvp.dtc.listeners.DTCSummonerListener;
import net.crankedpvp.dtc.listeners.DestroyCoreListener;
import net.crankedpvp.dtc.listeners.PlaceLocationSetter;
import net.crankedpvp.dtc.struct.DTCManager;
import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;

public class DTCPlugin extends JavaPlugin {

    @Getter
    private DTCManager dtcManager;

    private CommandManager commandManager;

    @Getter
    private DTCInventory dtcInventory;

    @Override
    public void onEnable() {


        this.saveDefaultConfig();

        this.dtcManager = new DTCManager(this);
        this.registerLocationsFromConfig();

        this.commandManager = new CommandManager(this);
        this.commandManager.register(new DTCCommand(this));


        this.registerListeners(this.getServer().getPluginManager());
        this.dtcInventory = new DTCInventory();

    }

    @Override
    public void onDisable() {
        saveLocationsToConfig();
        this.dtcManager.removeAllCores();
    }

    private void registerListeners(PluginManager pluginManager) {
        pluginManager.registerEvents(new PlaceLocationSetter(this), this);
        pluginManager.registerEvents(new DTCSummonerListener(this), this);
        pluginManager.registerEvents(new DestroyCoreListener(this), this);
    }

    public void saveLocationsToConfig() {
        final FileConfiguration yamlConfiguration = this.getConfig();
        final List<String> locations = new ArrayList<>();
        for(Location location : this.dtcManager.getLocationList()) {
            locations.add(LocationSerializerDeserializer.serialize(location));
        }
        yamlConfiguration.set("locations", locations);
        this.saveConfig();
    }

    private void registerLocationsFromConfig() {
        final FileConfiguration yamlConfiguration = this.getConfig();
        if(yamlConfiguration.contains("locations")) {
            for(String string : yamlConfiguration.getStringList("locations")) {
                this.dtcManager.getLocationList().add(LocationSerializerDeserializer.deserialize(string));
            }
        }
    }

}
