package net.crankedpvp.crankedmasks.events;

import lombok.Getter;
import net.crankedpvp.crankedmasks.struct.MaskType;
import net.crankedpvp.crankedutils.events.ArmorEquipEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

@Getter
public class MaskedItemEquipEvent extends Event implements Cancellable {
    private boolean cancelled;
    private Player player;
    private MaskType maskType;
    private ArmorEquipEvent armorEquipEvent;
    private HandlerList handlers;

    public MaskedItemEquipEvent(Player player, MaskType type, ArmorEquipEvent event) {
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
