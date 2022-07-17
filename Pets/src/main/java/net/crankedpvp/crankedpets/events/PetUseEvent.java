package net.crankedpvp.crankedpets.events;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedutils.events.ArmorEquipEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

@Getter
public class PetUseEvent extends Event implements Cancellable {

    @Setter
    private boolean cancelled;
    private final Player player;
    private final Pet pet;
    private final ArmorEquipEvent armorEquipEvent;
    private final HandlerList handlers;

    public PetUseEvent(Player player, Pet pet, ArmorEquipEvent event) {
        this.player = player;
        this.pet = pet;
        this.armorEquipEvent = event;
        this.cancelled = false;
        this.handlers = new HandlerList();
    }

}
