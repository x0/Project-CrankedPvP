package net.crankedpvp.underworld.eventmanager.tasks;

import net.crankedpvp.underworld.UnderworldPlugin;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

import java.text.DecimalFormat;

public class EventBroadcastTask extends BukkitRunnable {

    private static DecimalFormat format = new DecimalFormat("##.00");


    private UnderworldPlugin plugin;
    public EventBroadcastTask(UnderworldPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        if(this.plugin.getEventManager().getActiveEvents().isEmpty()) return;
        this.plugin.getEventManager().sendAllEventsMessage(Bukkit.getWorld(UnderworldPlugin.UNDERWORLD_WORLD_NAME).getPlayers());
    }
}
