package net.crankedpvp.underworld.eventmanager.tasks;

import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.eventmanager.struct.UnderworldEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class EventStartTask extends BukkitRunnable {

    private static DecimalFormat format = new DecimalFormat("##.00");

    private UnderworldPlugin plugin;
    public EventStartTask(UnderworldPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        UnderworldEvent underworldEvent = this.plugin.getEventManager().generateNewUnderworldEvent();;
        underworldEvent.start();
        List<Player> playersToSendTo = underworldEvent.getMultiplier() > 2 ? new ArrayList<>(Bukkit.getOnlinePlayers()) : Bukkit.getWorld(UnderworldPlugin.UNDERWORLD_WORLD_NAME).getPlayers();
        this.plugin.getEventManager().sendNewEventMessage(underworldEvent, playersToSendTo);
    }
}
