package net.crankedpvp.crankedpets.listeners;

import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.CrankedPetsAPI;
import net.crankedpvp.crankedpets.language.Language;
import net.crankedpvp.crankedpets.managers.PassivePetManager;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedutils.utils.*;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.entity.PotionEffectAddEvent;
import org.bukkit.event.inventory.*;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.potion.PotionEffectType;

public class PetListeners implements Listener {

    private PassivePetManager passivePetManager;

    public PetListeners() {
        this.passivePetManager = CrankedPets.instance.getPassivePetManager();
    }

    @EventHandler
    public void onPlayerInteractWithPet(PlayerInteractEvent event) {
        if (!CrankedPetsAPI.isPet(event.getItem())) return;
        Player player = event.getPlayer();
        Pet pet = CrankedPetsAPI.getPetFromItem(event.getItem());

        if (!WorldGuardUtils.canPvPInRegion(player) && pet.isActivePet()) {
            Language.PVP_DISABLED_REGION.send(player);
            event.setCancelled(true);
            return;
        }

        if (!pet.isActivePet()) {
            Language.PASSIVE_PET.send(player);
        } else {
            if (CrankedPetsAPI.isPetOnCooldown(event.getItem())) {
                String msg = Language.PET_ON_COOLDOWN.getMessage();
                msg = msg.replace("%timeLeft%", TimeUtils.formatSeconds(CrankedPetsAPI.getTimeLeftMs(event.getItem()) / 1000));
                msg = msg.replace("%pet%", pet.getDisplayName());
                player.sendMessage(CC.translate(msg));
                event.setCancelled(true);
                return;
            }
            pet.procAbility(player);
            String msg = Language.PET_USED.getMessage();
            msg = msg.replace("%pet%", pet.getDisplayName());
            player.sendMessage(CC.translate(msg));
        }
        event.setCancelled(true);
    }

    @EventHandler
    public void onCowEffect(PotionEffectAddEvent event) {
        if (event.getEntity() instanceof Player) {
            if (PotionEffectUtils.getDebuffsList().contains(event.getEffect().getType()) && CrankedPetsAPI.hasPetInInventory((Player) event.getEntity(), CrankedPets.getInstance().getPetRegister().getPetFromID("cow"))) {
                event.setCancelled(true);
            }
        }
    }

}
