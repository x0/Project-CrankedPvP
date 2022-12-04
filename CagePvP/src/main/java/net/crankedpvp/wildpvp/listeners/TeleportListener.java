package net.crankedpvp.wildpvp.listeners;

import net.crankedpvp.wildpvp.CagePvPPlugin;
import net.crankedpvp.wildpvp.wildpvp.CageMatchManager;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

public class TeleportListener implements Listener {
   private final CagePvPPlugin instance;

   public TeleportListener(CagePvPPlugin instance) {
      this.instance = instance;
   }

   @EventHandler
   public void onPlayerTeleportParticipant(PlayerTeleportEvent event) {
      if (!event.isCancelled()) {
         if (event.getCause() != TeleportCause.UNKNOWN) {
            Player player = event.getPlayer();
            if (this.instance.getWildPvPManager().hasWildPvP(player)) {
               if(event.getPlayer().hasPermission("cranked.admin")) return;
               event.setCancelled(true);
               player.sendMessage(ChatColor.translateAlternateColorCodes('&', this.instance.getConfig().getString("Listeners.Teleport.Match.Participant.Message")));
               player.playSound(player.getLocation(), Sound.VILLAGER_NO, 1.0F, 1.0F);
            }
         }
      }
   }

   @EventHandler
   public void onPlayerTeleportMatch(PlayerTeleportEvent event) {
      if (!event.isCancelled()) {
         if (event.getCause() == TeleportCause.UNKNOWN || event.getCause() == TeleportCause.ENDER_PEARL) return;
         Player player = event.getPlayer();
         if (player.getGameMode() != GameMode.SPECTATOR) {

            CageMatchManager cageMatchManager = this.instance.getWildPvPManager();
            if (cageMatchManager.hasWildPvP(event.getTo().getChunk())) {
               if(event.getPlayer().hasPermission("cranked.admin")) return;
               if (!cageMatchManager.getWildPvP(event.getTo().getChunk()).isParticipant(player)) {
                  event.setCancelled(true);
                  player.sendMessage(ChatColor.translateAlternateColorCodes('&', this.instance.getConfig().getString("Listeners.Teleport.Match.Match.Message")));
                  player.playSound(player.getLocation(), Sound.VILLAGER_NO, 1.0F, 1.0F);
               }
            }
         }

      }
   }
}
