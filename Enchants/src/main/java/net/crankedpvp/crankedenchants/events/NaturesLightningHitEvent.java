package net.crankedpvp.crankedenchants.events;

import lombok.Getter;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

@Getter
public class NaturesLightningHitEvent extends Event implements Cancellable {

    private boolean cancelled;
    private final LivingEntity victim;
    private final int level;
    private final int timeLeft;

    private static final HandlerList handlers = new HandlerList();

    public NaturesLightningHitEvent(LivingEntity victim, int level, int timeLeft) {
        this.victim = victim;
        this.level = level;
        this.timeLeft = timeLeft;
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
