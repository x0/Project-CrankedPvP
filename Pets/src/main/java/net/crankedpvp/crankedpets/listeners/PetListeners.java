package net.crankedpvp.crankedpets.listeners;

import net.crankedpvp.crankedpets.CrankedPetsAPI;
import net.crankedpvp.crankedpets.struct.Pet;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;

public class PetListeners implements Listener {

    @EventHandler
    public void onPlayerInteractWithPet(PlayerInteractEvent event) {
        if (!CrankedPetsAPI.isPet(event.getItem())) return;

        Pet pet = CrankedPetsAPI.getPetFromItem(event.getItem());

        pet.procAbility(event.getPlayer());
        event.setCancelled(true);
    }
}
