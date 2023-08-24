package net.crankedpvp.underworld.eventmanager.tasks;

import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.eventmanager.struct.EventType;
import net.crankedpvp.underworld.eventmanager.struct.GlobalUnderworldEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class GlobalEventStartTask extends BukkitRunnable {

    private final UnderworldPlugin plugin;
    public GlobalEventStartTask(UnderworldPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        int between = ThreadLocalRandom.current().nextInt(EventType.values().length);
        for(int i = 0; i < between; i++) {
            GlobalUnderworldEvent underworldEvent = this.plugin.getGlobalEventManager().generateNewUnderworldEvent();
            underworldEvent.start();
            List<Player> playersToSendTo = underworldEvent.getMultiplier() > 1.5 ? new ArrayList<>(Bukkit.getOnlinePlayers()) : Bukkit.getWorld(UnderworldPlugin.UNDERWORLD_WORLD_NAME).getPlayers();
            this.plugin.getGlobalEventManager().sendNewEventMessage(underworldEvent, playersToSendTo);
        }
    }
}
