package net.crankedpvp.pvptop.listeners;

import com.golfing8.kore.event.KothCaptureEvent;
import com.massivecraft.factions.Faction;
import com.massivecraft.factions.Factions;
import net.crankedpvp.pvptop.PvPTopPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class KothCaptureListener implements Listener {

    private final PvPTopPlugin plugin;
    public KothCaptureListener(PvPTopPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onKothCapture(KothCaptureEvent event) {
        if(event.getPlayerCapper() == null) return;
        if(event.getFactionCapper() == null) return;

        Faction faction = Factions.getInstance().getByTag(event.getFactionCapper());
        this.plugin.getPvpTopManager().getOrCreate(faction).addKothCapture();
    }
}
