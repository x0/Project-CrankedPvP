package net.crankedpvp.staff.managers;

import lombok.Getter;
import net.crankedpvp.staff.StaffPlugin;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

public class FreezeManager {

    private StaffPlugin plugin;
    public FreezeManager(StaffPlugin plugin) {
        this.plugin = plugin;
    }

    @Getter
    private Map<Player, Location> frozenPlayers = new HashMap<>();
}
