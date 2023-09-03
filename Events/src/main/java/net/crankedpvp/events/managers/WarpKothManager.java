package net.crankedpvp.events.managers;

import com.massivecraft.factions.Faction;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.events.EventsPlugin;

public class WarpKothManager {

    private final EventsPlugin plugin;
    public WarpKothManager(EventsPlugin plugin) {
        this.plugin = plugin;
        this.active = false;
    }

    @Getter
    @Setter
    private Faction lastFactionCaptured;

    @Getter @Setter
    private boolean active;

}
