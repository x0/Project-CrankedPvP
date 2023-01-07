package net.crankedpvp.underworld.struct.events;

import lombok.Getter;
import net.crankedpvp.underworld.struct.player.UnderworldPlayer;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawner;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

@Getter
public class UnderworldWaveSpawnerGetLootEvent extends Event implements Cancellable {

    private static final HandlerList handlers = new HandlerList();

    private final UnderworldPlayer underworldPlayer;
    private final WaveSpawner waveSpawner;
    private boolean cancelled;


    public UnderworldWaveSpawnerGetLootEvent(UnderworldPlayer underworldPlayer, WaveSpawner waveSpawner) {
        this.underworldPlayer = underworldPlayer;
        this.waveSpawner = waveSpawner;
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
