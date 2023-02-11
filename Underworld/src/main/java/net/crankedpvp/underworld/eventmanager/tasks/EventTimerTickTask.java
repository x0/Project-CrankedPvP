package net.crankedpvp.underworld.eventmanager.tasks;

import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.eventmanager.struct.UnderworldEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class EventTimerTickTask extends BukkitRunnable {

    private static DecimalFormat format = new DecimalFormat("##.00");

    private UnderworldPlugin plugin;
    public EventTimerTickTask(UnderworldPlugin plugin) {
        this.plugin = plugin;
    }


    @Override
    public void run() {
        for(UnderworldEvent underworldEvent : new ArrayList<>(this.plugin.getEventManager().activeEvents)) {
            underworldEvent.tickDown();
            if(underworldEvent.getTimeLeftInMs() <= 0) {
                for(Player playerInUnderworld : Bukkit.getWorld(UnderworldPlugin.UNDERWORLD_WORLD_NAME).getPlayers()) {
                    playerInUnderworld.sendMessage(CC.translate("&c&lEvents &8" + Arrow.arrow() + " &7The underworld event &c" + underworldEvent.getEventType().getName() + " &7has ended"));
                }
                this.plugin.getEventManager().activeEvents.remove(underworldEvent);
            }
        }
    }
}
