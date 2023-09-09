package net.crankedpvp.crankedutils.events;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerEvent;

public class EnderPearlThrowEvent extends PlayerEvent implements Cancellable {

    private static final HandlerList handlers = new HandlerList();

    @Getter
    @Setter
    private int cooldownInSeconds;
    private boolean cancel;

    public EnderPearlThrowEvent(Player player, int cooldownInSeconds) {
        super(player);
        this.cooldownInSeconds = cooldownInSeconds;
    }

    public static HandlerList getHandlerList() {
        return EnderPearlThrowEvent.handlers;
    }

    @Override
    public final HandlerList getHandlers() {
        return EnderPearlThrowEvent.handlers;
    }

    @Override
    public final void setCancelled(final boolean cancel) {
        this.cancel = cancel;
    }

    @Override
    public final boolean isCancelled() {
        return this.cancel;
    }
}
