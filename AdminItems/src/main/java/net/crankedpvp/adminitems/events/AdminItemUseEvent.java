package net.crankedpvp.adminitems.events;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.adminitems.struct.AdminItem;
import net.crankedpvp.crankedutils.events.ArmorEquipEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

@Getter
public class AdminItemUseEvent extends Event implements Cancellable {

    @Setter
    private boolean cancelled;
    private final Player player;
    private final AdminItem adminItem;
    private final ArmorEquipEvent armorEquipEvent;
    private final HandlerList handlers;

    public AdminItemUseEvent(Player player, AdminItem adminItem, ArmorEquipEvent event) {
        this.player = player;
        this.adminItem = adminItem;
        this.armorEquipEvent = event;
        this.cancelled = false;
        this.handlers = new HandlerList();
    }

}
