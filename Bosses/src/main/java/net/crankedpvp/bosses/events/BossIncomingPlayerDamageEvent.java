package net.crankedpvp.bosses.events;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import net.crankedpvp.bosses.struct.Boss;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

@Getter
@RequiredArgsConstructor
public class BossIncomingPlayerDamageEvent extends Event implements Cancellable {

    private final Boss boss;
    private final LivingEntity victim;
    private final Player attacker;
    private final EntityDamageByEntityEvent damageEvent;

    @Setter
    private boolean cancelled;

    private static final HandlerList handlers = new HandlerList();

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

}
