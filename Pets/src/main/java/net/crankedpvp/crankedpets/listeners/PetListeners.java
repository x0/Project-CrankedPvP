package net.crankedpvp.crankedpets.listeners;

import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.CrankedPetsAPI;
import net.crankedpvp.crankedpets.events.PetUseEvent;
import net.crankedpvp.crankedpets.language.Language;
import net.crankedpvp.crankedpets.struct.PassivePet;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PotionEffectAddEvent;
import org.bukkit.event.player.PlayerInteractEvent;

public class PetListeners implements Listener {

    @EventHandler
    public void onPlayerInteractWithPet(PlayerInteractEvent event) {
        if (!CrankedPetsAPI.isPet(event.getItem())) return;
        Player player = event.getPlayer();
        Pet pet = CrankedPetsAPI.getPetFromItem(event.getItem());

        if (!WorldGuardUtils.canPvPInRegion(player) && !(pet instanceof PassivePet)) {
            Language.PVP_DISABLED_REGION.send(player);
            event.setCancelled(true);
            return;
        }

        if (pet instanceof PassivePet) {
            Language.PASSIVE_PET.send(player);
        } else {

            PetUseEvent petUseEvent = new PetUseEvent(player, pet, event);
            Bukkit.getServer().getPluginManager().callEvent(petUseEvent);

            if (petUseEvent.isCancelled()) {
                return;
            }

            if (CooldownUtils.isCooldownActive(player, pet.getID())) {
                String msg = Language.PET_ON_COOLDOWN.getMessage();
                msg = msg.replace("%timeLeft%", CooldownUtils.getFormattedCooldown(player, pet.getID()));
                msg = msg.replace("%pet%", pet.getDisplayName());
                player.sendMessage(CC.translate(msg));
                player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
                event.setCancelled(true);
                return;
            }
            pet.procAbility(player);
            String msg = Language.PET_USED.getMessage();
            msg = msg.replace("%pet%", pet.getDisplayName());
            player.sendMessage(CC.translate(msg));
            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
            LeaderboardsAPI.getPlayerStats(player.getUniqueId()).incrementPetsUsed();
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
