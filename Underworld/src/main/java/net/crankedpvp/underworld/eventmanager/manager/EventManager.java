package net.crankedpvp.underworld.eventmanager.manager;

import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.underworld.eventmanager.struct.EventType;
import net.crankedpvp.underworld.eventmanager.struct.UnderworldEvent;
import org.bukkit.entity.Player;

import java.text.DecimalFormat;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class EventManager {

    private static final DecimalFormat format = new DecimalFormat("##.00");

    private final Set<UnderworldEvent> activeEvents = new HashSet<>();

    public Set<UnderworldEvent> getActiveEvents() {
        return Collections.unmodifiableSet(activeEvents);
    }

    public UnderworldEvent generateNewUnderworldEvent() {
        return new UnderworldEvent();
    }

    public boolean isActive(EventType eventType) {
        for(UnderworldEvent underworldEvent : activeEvents) {
            if(underworldEvent.getEventType().equals(eventType)) return true;
        }
        return false;
    }

    public double getMultiplier(EventType eventType) {
        if(!isActive(eventType)) return 1D;
        for(UnderworldEvent underworldEvent : activeEvents) {
            if(underworldEvent.getEventType().equals(eventType)) return underworldEvent.getMultiplier();
        }
        return 1D;
    }

    public String getMultiplierAsString(EventType eventType) {
        return format.format(this.getMultiplier(eventType));
    }

    public void sendNewEventMessage(UnderworldEvent underworldEvent, List<Player> receivers, String startedBy) {
        for(Player player : receivers) {
            player.sendMessage(StringUtils.getCenteredMessage("&c&lUnderworld Event Started"));
            player.sendMessage(StringUtils.getCenteredMessage("&f • &7Started By: &c" + startedBy));
            player.sendMessage(StringUtils.getCenteredMessage("&f • &7Event: &c" + underworldEvent.getEventType().getName()));
            player.sendMessage(StringUtils.getCenteredMessage("&f • &7Multiplier: &a" + format.format(underworldEvent.getMultiplier()) + "x"));
            player.sendMessage(StringUtils.getCenteredMessage("&f • &7Time Remaining: &a" + TimeUtils.formatSeconds(underworldEvent.getTimeLeftInSeconds())));
        }
    }

    public void sendNewEventMessage(UnderworldEvent underworldEvent, List<Player> receivers) {
        for(Player player : receivers) {
            player.sendMessage(StringUtils.getCenteredMessage("&c&lUnderworld Event Started"));
            player.sendMessage(StringUtils.getCenteredMessage("&f • &7Event: &c" + underworldEvent.getEventType().getName()));
            player.sendMessage(StringUtils.getCenteredMessage("&f • &7Multiplier: &a" + format.format(underworldEvent.getMultiplier()) + "x"));
            player.sendMessage(StringUtils.getCenteredMessage("&f • &7Time Remaining: &a" + TimeUtils.formatSeconds(underworldEvent.getTimeLeftInSeconds())));
            player.sendMessage("");
        }
    }

    public void sendAllEventsMessage(List<Player> receivers) {
        for(Player player : receivers) {
            player.sendMessage(StringUtils.getCenteredMessage("&c&lActive Events"));
            for(UnderworldEvent activeEvent : activeEvents) {
                player.sendMessage(StringUtils.getCenteredMessage("&f • " + activeEvent.getEventType().getName() + " Event &8" +
                        Arrow.arrow() + " &7[&a" + format.format(activeEvent.getMultiplier()) + "x&7] &8" +
                        Arrow.arrow() + " &7" + TimeUtils.formatSeconds(activeEvent.getTimeLeftInSeconds())));
            }
        }
    }

    public void addEvent(UnderworldEvent underworldEvent) {
        for(UnderworldEvent activeEvent : this.activeEvents) {
            if(underworldEvent.getEventType() == activeEvent.getEventType()) return;
        }
        this.activeEvents.add(underworldEvent);
    }

    public void removeEvent(UnderworldEvent underworldEvent) {
        this.activeEvents.remove(underworldEvent);
    }
}
