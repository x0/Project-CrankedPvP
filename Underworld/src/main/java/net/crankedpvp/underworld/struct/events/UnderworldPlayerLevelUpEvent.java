package net.crankedpvp.underworld.struct.events;

import lombok.Getter;
import net.crankedpvp.underworld.struct.levels.UnderworldLevel;
import net.crankedpvp.underworld.struct.levels.UnderworldPlayer;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

@Getter
public class UnderworldPlayerLevelUpEvent extends Event implements Cancellable {

    private final UnderworldPlayer underworldPlayer;
    private boolean cancelled;
    private static final HandlerList handlers = new HandlerList();


    public UnderworldPlayerLevelUpEvent(UnderworldPlayer underworldPlayer) {
        this.underworldPlayer = underworldPlayer;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    @Override
    public void setCancelled(boolean b) {
        this.cancelled = b;
    }
}