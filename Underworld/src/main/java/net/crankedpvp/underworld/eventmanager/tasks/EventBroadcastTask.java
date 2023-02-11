package net.crankedpvp.underworld.eventmanager.tasks;

import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.eventmanager.struct.UnderworldEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class EventBroadcastTask extends BukkitRunnable {

    private static DecimalFormat format = new DecimalFormat("##.00");


    private UnderworldPlugin plugin;
    public EventBroadcastTask(UnderworldPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        if(this.plugin.getEventManager().activeEvents.isEmpty()) return;
        this.plugin.getEventManager().sendAllEventsMessage(Bukkit.getWorld(UnderworldPlugin.UNDERWORLD_WORLD_NAME).getPlayers());
    }
}
