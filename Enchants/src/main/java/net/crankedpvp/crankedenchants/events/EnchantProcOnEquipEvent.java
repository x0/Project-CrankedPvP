package net.crankedpvp.crankedenchants.events;

import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import lombok.Getter;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

@Getter
public class EnchantProcOnEquipEvent extends EnchantProcEvent {

    private static final HandlerList handlers = new HandlerList();
    private final Player player;

    public EnchantProcOnEquipEvent(Player player, Enchantment enchantment, int level) {
        super(enchantment, level);
        this.player = player;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
}
