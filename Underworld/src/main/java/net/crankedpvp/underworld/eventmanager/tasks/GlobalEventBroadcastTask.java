package net.crankedpvp.underworld.eventmanager.tasks;

import net.crankedpvp.underworld.UnderworldPlugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.text.DecimalFormat;

public class GlobalEventBroadcastTask extends BukkitRunnable {

    private static DecimalFormat format = new DecimalFormat("##.00");


    private UnderworldPlugin plugin;
    public GlobalEventBroadcastTask(UnderworldPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        if(!this.plugin.getGlobalEventManager().getActiveEvents().isEmpty()) {
            this.plugin.getGlobalEventManager().sendAllEventsMessage(Bukkit.getWorld(UnderworldPlugin.UNDERWORLD_WORLD_NAME).getPlayers());
        }

        for(Player player : this.plugin.getPlayerEventManager().getActiveEvents().keySet()) {
            if(this.plugin.getPlayerEventManager().getActiveEvents().get(player).size() <= 0) continue;
            this.plugin.getPlayerEventManager().remindActiveEvents(player);
        }
    }
}
