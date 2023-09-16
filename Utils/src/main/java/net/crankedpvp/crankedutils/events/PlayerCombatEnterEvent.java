package net.crankedpvp.crankedutils.events;

import lombok.Getter;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

@Getter
public class PlayerCombatEnterEvent extends Event implements Cancellable {

    private final Player player;
    private boolean cancelled;
    private static final HandlerList handlers = new HandlerList();

    public PlayerCombatEnterEvent(Player player) {
        this.player = player;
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
