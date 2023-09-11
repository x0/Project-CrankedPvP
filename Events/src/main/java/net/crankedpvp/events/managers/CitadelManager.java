package net.crankedpvp.events.managers;

import com.massivecraft.factions.Faction;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.events.EventsPlugin;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

public class CitadelManager {

    private final EventsPlugin plugin;
    public CitadelManager(EventsPlugin plugin) {
        this.plugin = plugin;
        this.active = false;
    }

    @Getter @Setter
    private Faction lastFactionCaptured;

    @Getter @Setter
    private boolean active;

    public void startEvent() {
        if(this.isActive()) return;
        //KothFeature kothFeature = FactionsKore.get().getFeature(KothFeature.class);
        //kothFeature.startKoth(kothFeature.getKoth("Citadel"));
        //this.setActive(true);
    }
}
