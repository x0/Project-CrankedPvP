package net.crankedpvp.shards.events;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.crankedpvp.shards.struct.ShardBalanceUpdateType;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

@RequiredArgsConstructor
@Getter
public class PlayerShardBalanceUpdateEvent extends Event implements Cancellable {

    private static final HandlerList handlers = new HandlerList();
    private boolean canceled = false;

    @Getter
    private final int oldBalance;

    @Getter
    private final int newBalance;

    @Getter
    private final int amount;

    @Getter
    private final ShardBalanceUpdateType shardBalanceUpdateType;

    @Override
    public boolean isCancelled() {
        return this.canceled;
    }

    @Override
    public void setCancelled(boolean b) {
        this.canceled = b;
    }

    @Override
    public HandlerList getHandlers() {
        return PlayerShardBalanceUpdateEvent.handlers;
    }

    public static HandlerList getHandlerList() {
        return PlayerShardBalanceUpdateEvent.handlers;
    }

}
