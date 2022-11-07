package net.crankedpvp.wildpvp.listeners;

import net.crankedpvp.wildpvp.CagePvPPlugin;
import net.crankedpvp.wildpvp.wildpvp.CageMatch;
import net.crankedpvp.wildpvp.wildpvp.CageMatchManager;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

public class MoveListener implements Listener {
   private final CagePvPPlugin instance;

   public MoveListener(CagePvPPlugin instance) {
      this.instance = instance;
   }

   @EventHandler
   public void onPlayerMoveOutsideChunk(PlayerMoveEvent event) {
      Player player = event.getPlayer();
      Location fromLocation = event.getFrom();
      Location toLocation = event.getTo();
      CageMatchManager cageMatchManager = this.instance.getWildPvPManager();
      if (cageMatchManager.hasWildPvP(player)) {
         if (player.hasPermission("cranked.admin")) return;
         CageMatch cageMatch = cageMatchManager.getWildPvP(player);
         if (fromLocation.getChunk().getX() == cageMatch.getChunk().getX() && fromLocation.getChunk().getZ() == cageMatch.getChunk().getZ() && (toLocation.getChunk().getX() != cageMatch.getChunk().getX() || toLocation.getChunk().getZ() != cageMatch.getChunk().getZ())) {
            Location location = player.getLocation().clone().add(fromLocation.toVector().subtract(toLocation.toVector()).normalize().multiply(2.0D));
            if (location.getBlock().getType().isSolid()) {
               location.setY(location.getWorld().getHighestBlockYAt(location));
            }

            player.teleport(location, TeleportCause.UNKNOWN);
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', this.instance.getConfig().getString("Listeners.Move.Chunk.Participant.Message")));
            player.playSound(player.getLocation(), Sound.FIREWORK_LAUNCH, 1.0F, 5.0F);
         }
      }
   }

   @EventHandler
   public void onPlayerMoveInsideChunk(PlayerMoveEvent event) {
      Player player = event.getPlayer();
      if (player.getGameMode() != GameMode.SPECTATOR) {
         Location fromLocation = event.getFrom();
         Location toLocation = event.getTo();
         CageMatchManager cageMatchManager = this.instance.getWildPvPManager();
         if (cageMatchManager.hasWildPvP(toLocation.getChunk())) {
            if (player.hasPermission("cranked.admin")) return;
            if (player.hasPermission("essentials.tp.others")) return;

            CageMatch cageMatch = cageMatchManager.getWildPvP(toLocation.getChunk());
            if (!cageMatch.isParticipant(player)) {
               Location location = player.getLocation().clone().add(fromLocation.toVector().subtract(toLocation.toVector()).normalize().multiply(2.0D));
               if (location.getBlock().getType().isSolid()) {
                  location.setY(location.getWorld().getHighestBlockYAt(location));
               }

               player.teleport(location, TeleportCause.UNKNOWN);
               player.sendMessage(ChatColor.translateAlternateColorCodes('&', this.instance.getConfig().getString("Listeners.Move.Chunk.Match.Message")));
               player.playSound(player.getLocation(), Sound.FIREWORK_LAUNCH, 1.0F, 5.0F);
            }
         }
      }
   }
}
