package net.crankedpvp.events.managers;

import com.massivecraft.factions.Faction;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.events.EventsPlugin;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class WarpKothManager {

    private final EventsPlugin plugin;
    public WarpKothManager(EventsPlugin plugin) {
        this.plugin = plugin;
        this.active = false;
        this.blockedIPs = new ArrayList<>();
    }

    @Getter
    private final List<String> blockedIPs;

    public boolean canPlayerGoToWarp(Player player) {
        return blockedIPs.contains(player.getAddress().getAddress().getHostAddress());
    }

    @Getter @Setter
    private Faction lastFactionCaptured;

    @Getter
    private boolean active;

    public void setActive(boolean active) {
        this.active = active;
        this.blockedIPs.clear();
    }

}
