package net.crankedpvp.crankedmasks.events;

import lombok.Getter;
import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.events.ArmorEquipEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

@Getter
public class MaskedItemEquipEvent extends Event implements Cancellable {

    private boolean cancelled;
    private final Player player;
    private final Mask maskType;
    private final ArmorEquipEvent armorEquipEvent;
    private final HandlerList handlers;

    public MaskedItemEquipEvent(Player player, Mask type, ArmorEquipEvent event) {
        this.player = player;
        this.maskType = type;
        this.armorEquipEvent = event;
        this.cancelled = false;
        this.handlers = new HandlerList();
    }

    @Override
    public void setCancelled(boolean b) {
        this.cancelled = b;
    }
}
