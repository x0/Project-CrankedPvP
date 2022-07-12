package net.crankedpvp.crankedenchants.events;

import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import lombok.Getter;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

@Getter
public class SlownessEnchantProcEvent extends EnchantProcEvent implements Cancellable {

    private boolean cancelled;
    private final LivingEntity attacker;
    private final LivingEntity victim;

    private static final HandlerList handlers = new HandlerList();

    public SlownessEnchantProcEvent(LivingEntity attacker, LivingEntity victim, Enchantment enchantment, int level) {
        super(enchantment, level);
        this.attacker = attacker;
        this.victim = victim;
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
