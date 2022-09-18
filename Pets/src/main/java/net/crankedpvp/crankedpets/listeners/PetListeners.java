package net.crankedpvp.crankedpets.listeners;

import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.CrankedPetsAPI;
import net.crankedpvp.crankedpets.language.Language;
import net.crankedpvp.crankedpets.managers.PassivePetManager;
import net.crankedpvp.crankedpets.struct.Pet;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

public class PetListeners implements Listener {

    private PassivePetManager passivePetManager;

    public PetListeners() {
        this.passivePetManager = CrankedPets.instance.getPassivePetManager();
    }

    @EventHandler
    public void onPlayerInteractWithPet(PlayerInteractEvent event) {
        if (!CrankedPetsAPI.isPet(event.getItem())) return;

        Pet pet = CrankedPetsAPI.getPetFromItem(event.getItem());
        if (!pet.isActivePet()) {
            Language.PASSIVE_PET.send(event.getPlayer());
            return;
        }

        pet.procAbility(event.getPlayer());
        event.setCancelled(true);
    }

}
