package net.crankedpvp.crankedpets.events;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedpets.struct.Pet;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerInteractEvent;

@Getter
public class PetUseEvent extends Event implements Cancellable {

    private static final HandlerList handlers = new HandlerList();

    @Setter
    private boolean cancelled;
    private final Player player;
    private final Pet pet;
    private final PlayerInteractEvent interacteEvent;

    public PetUseEvent(Player player, Pet pet, PlayerInteractEvent event) {
        this.player = player;
        this.pet = pet;
        this.interacteEvent = event;
        this.cancelled = false;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
}
