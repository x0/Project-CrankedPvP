package net.crankedpvp.dtc.struct;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.dtc.DTCPlugin;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class DTCManager {

    private DTCPlugin plugin;
    public DTCManager(DTCPlugin plugin) {
        this.plugin = plugin;
        this.locationList = new ArrayList<>();
        this.cooldownToHit = new ArrayList<>();
    }

    @Getter
    private List<Location> locationList;

    @Getter @Setter
    private Location currentLocation;

    @Getter @Setter
    private boolean active = false;

    @Getter @Setter
    private int health = 0;

    @Getter
    private List<Player> cooldownToHit;
}
