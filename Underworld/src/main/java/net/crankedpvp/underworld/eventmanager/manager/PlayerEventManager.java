package net.crankedpvp.underworld.eventmanager.manager;


import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.underworld.eventmanager.struct.EventType;
import net.crankedpvp.underworld.eventmanager.struct.PlayerUnderworldEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.text.DecimalFormat;
import java.util.*;

public class PlayerEventManager {

    private static final DecimalFormat format = new DecimalFormat("##.00");

    private final Map<Player, Set<PlayerUnderworldEvent>> activeEvents = new HashMap<>();

    public Map<Player, Set<PlayerUnderworldEvent>> getActiveEvents() {
        return Collections.unmodifiableMap(activeEvents);
    }

    public PlayerUnderworldEvent generateNewUnderworldEvent(Player player) {
        return new PlayerUnderworldEvent(player);
    }

    public boolean isActive(Player player, EventType eventType) {
        if(!activeEvents.containsKey(player)) return false;
        for(PlayerUnderworldEvent underworldEvent : activeEvents.get(player)) {
            if(underworldEvent.getEventType().equals(eventType)) return true;
        }
        return false;
    }

    public double getMultiplier(Player player, EventType eventType) {
        if(!isActive(player, eventType)) return 1D;
        for(PlayerUnderworldEvent underworldEvent : activeEvents.get(player)) {
            if(underworldEvent.getEventType().equals(eventType)) return underworldEvent.getMultiplier();
        }
        return 1D;
    }

    public String getMultiplierAsString(Player player, EventType eventType) {
        return format.format(this.getMultiplier(player, eventType));
    }

    public void sendNewEventMessage(PlayerUnderworldEvent underworldEvent) {
        Player player = Bukkit.getPlayer(underworldEvent.getPlayerUUID());
        player.sendMessage(StringUtils.getCenteredMessage("&c&lUnderworld Event Started"));
        player.sendMessage(StringUtils.getCenteredMessage("&f • &7Started By: &c" + player.getName()));
        player.sendMessage(StringUtils.getCenteredMessage("&f • &7Event: &c" + underworldEvent.getEventType().getName()));
        player.sendMessage(StringUtils.getCenteredMessage("&f • &7Multiplier: &a" + format.format(underworldEvent.getMultiplier()) + "x"));
        player.sendMessage(StringUtils.getCenteredMessage("&f • &7Time Remaining: &a" + TimeUtils.formatSeconds(underworldEvent.getTimeLeftInSeconds())));

    }

    public void remindActiveEvents(Player player) {
        player.sendMessage(StringUtils.getCenteredMessage("&c&lPersonal Underworld Boosters"));
        for(PlayerUnderworldEvent activeEvent : activeEvents.get(player)) {
            player.sendMessage(StringUtils.getCenteredMessage("&f • " + activeEvent.getEventType().getName() + " Event &8" +
                    Arrow.arrow() + " &7[&a" + format.format(activeEvent.getMultiplier()) + "x&7] &8" +
                    Arrow.arrow() + " &7" + TimeUtils.formatSeconds(activeEvent.getTimeLeftInSeconds())));
        }

    }

    public void addEvent(PlayerUnderworldEvent underworldEvent) {
        Player player = Bukkit.getPlayer(underworldEvent.getPlayerUUID());
        if(this.activeEvents.containsKey(player)) {

            Set<PlayerUnderworldEvent> events = this.activeEvents.get(player);
            for(PlayerUnderworldEvent activeEvent : this.activeEvents.get(player)) {
                if(underworldEvent.getEventType() == activeEvent.getEventType()) return;
                events.add(underworldEvent);
            }

            this.activeEvents.put(player, events);
            return;
        }

        Set<PlayerUnderworldEvent> events = new HashSet<>();
        events.add(underworldEvent);
        this.activeEvents.put(player, events);
    }

    public void removeEvent(PlayerUnderworldEvent underworldEvent) {
        Player player = Bukkit.getPlayer(underworldEvent.getPlayerUUID());
        this.activeEvents.get(player).remove(underworldEvent);

        if(this.activeEvents.get(player).size() <= 0) {
            this.activeEvents.remove(player);
        }
    }

}
