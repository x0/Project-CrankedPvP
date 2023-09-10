package net.crankedpvp.events.managers;

import com.massivecraft.factions.Faction;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.events.EventsPlugin;

public class CerberusManager {
    private final EventsPlugin plugin;
    public CerberusManager(EventsPlugin plugin) {
        this.plugin = plugin;
        this.active = false;
    }

    @Getter
    @Setter
    private Faction lastFactionCaptured;

    @Getter @Setter
    private boolean active;

}
