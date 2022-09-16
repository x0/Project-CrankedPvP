package net.crankedpvp.crankedmasks.events;

import lombok.Getter;
import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.events.ArmorEquipEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.List;

@Getter
public class MaskedItemEquipEvent extends Event implements Cancellable {

    private boolean cancelled;
    private final Player player;
    private final List<Mask> maskTypes;
    private final ArmorEquipEvent armorEquipEvent;
    private final HandlerList handlers;

    public MaskedItemEquipEvent(Player player, List<Mask> types, ArmorEquipEvent event) {
        this.player = player;
        this.maskTypes = types;
        this.armorEquipEvent = event;
        this.cancelled = false;
        this.handlers = new HandlerList();
    }

    @Override
    public void setCancelled(boolean b) {
        this.cancelled = b;
    }
}
