package net.crankedpvp.underworld.eventmanager.tasks;

import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.eventmanager.manager.GlobalEventManager;
import net.crankedpvp.underworld.eventmanager.manager.PlayerEventManager;
import net.crankedpvp.underworld.eventmanager.struct.GlobalUnderworldEvent;
import net.crankedpvp.underworld.eventmanager.struct.PlayerUnderworldEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Set;
import java.util.UUID;

public class EventTimerTickTask extends BukkitRunnable {

    private static DecimalFormat format = new DecimalFormat("##.00");

    private GlobalEventManager globalEventManager;
    private PlayerEventManager playerEventManager;

    private UnderworldPlugin plugin;
    public EventTimerTickTask(UnderworldPlugin plugin) {
        this.plugin = plugin;
        this.globalEventManager = plugin.getGlobalEventManager();
        this.playerEventManager = plugin.getPlayerEventManager();
    }


    @Override
    public void run() {
        for(UUID uuid : this.playerEventManager.getActiveEvents().keySet()) {
            Set<PlayerUnderworldEvent> events = this.playerEventManager.getActiveEvents().get(uuid);
            for(PlayerUnderworldEvent playerUnderworldEvent : events) {
                playerUnderworldEvent.tickDown(5);
                if(playerUnderworldEvent.getTimeLeftInMs() <= 0) {
                    if(Bukkit.getPlayer(uuid) == null) continue;
                    Player player = Bukkit.getPlayer(uuid);
                    player.sendMessage(CC.translate("&c&lBooster &8" + Arrow.arrow() + "&7Your underworld booster for &c" + playerUnderworldEvent.getEventType().getName() + " &7has just ended."));
                    this.playerEventManager.removeEvent(playerUnderworldEvent);
                }
            }
        }

        for(GlobalUnderworldEvent underworldEvent : new ArrayList<>(this.plugin.getGlobalEventManager().getActiveEvents())) {
            underworldEvent.tickDown(5);
            if(underworldEvent.getTimeLeftInMs() <= 0) {
                for(Player playerInUnderworld : Bukkit.getWorld(UnderworldPlugin.UNDERWORLD_WORLD_NAME).getPlayers()) {
                    playerInUnderworld.sendMessage(CC.translate("&c&lEvents &8" + Arrow.arrow() + " &7The underworld event &c" + underworldEvent.getEventType().getName() + " &7has just ended"));
                }
                this.plugin.getGlobalEventManager().removeEvent(underworldEvent);
            }
        }
    }
}
