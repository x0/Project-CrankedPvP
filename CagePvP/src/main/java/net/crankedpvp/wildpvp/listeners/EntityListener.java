package net.crankedpvp.wildpvp.listeners;

import net.crankedpvp.wildpvp.CagePvPPlugin;
import net.crankedpvp.wildpvp.immune.ImmuneManager;
import net.crankedpvp.wildpvp.wildpvp.CageMatch;
import net.crankedpvp.wildpvp.wildpvp.CageMatchManager;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class EntityListener implements Listener {
   private final CagePvPPlugin instance;

   public EntityListener(CagePvPPlugin instance) {
      this.instance = instance;
   }

   @EventHandler
   public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
      if (!event.isCancelled()) {
         Player damaged;
         Player damager;
         if (event.getEntity() instanceof Player && event.getDamager() instanceof Player) {
            damaged = (Player)event.getEntity();
            damager = (Player)event.getDamager();
         } else {
            label64: {
               if (event.getEntity() instanceof Player && event.getDamager() instanceof Projectile) {
                  Projectile projectile = (Projectile)event.getDamager();
                  if (projectile.getShooter() != null && projectile.getShooter() instanceof Player) {
                     damaged = (Player)event.getEntity();
                     damager = (Player)projectile.getShooter();
                     if (damaged.getUniqueId().equals(damager.getUniqueId())) {
                        return;
                     }
                     break label64;
                  }

                  return;
               }

               return;
            }
         }

         CageMatchManager cageMatchManager = this.instance.getWildPvPManager();
         ImmuneManager immuneManager = this.instance.getImmuneManager();
         FileConfiguration configLoad = this.instance.getConfig();
         if (immuneManager.hasImmune(damager)) {
            event.setCancelled(true);
            damager.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Damage.Immune.Immune.Message")));
            damager.playSound(damager.getLocation(), Sound.VILLAGER_NO, 1.0F, 1.0F);
         } else if (immuneManager.hasImmune(damaged)) {
            event.setCancelled(true);
            damager.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Damage.Immune.Player.Message")));
            damager.playSound(damager.getLocation(), Sound.VILLAGER_NO, 1.0F, 1.0F);
         } else if (cageMatchManager.hasWildPvP(damager)) {
            CageMatch cageMatch = cageMatchManager.getWildPvP(damager);
            if (cageMatch.isParticipant(damaged)) {
               if (cageMatch.isGrace()) {
                  event.setCancelled(true);
                  damager.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Damage.Grace.Message")));
                  damager.playSound(damager.getLocation(), Sound.VILLAGER_NO, 1.0F, 1.0F);
               }

            } else {
               event.setCancelled(true);
               damager.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Damage.Match.Participant.Message")));
               damager.playSound(damager.getLocation(), Sound.VILLAGER_NO, 1.0F, 1.0F);
            }
         } else if (cageMatchManager.hasWildPvP(damaged)) {
            event.setCancelled(true);
            damager.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Damage.Match.Player.Message")));
            damager.playSound(damager.getLocation(), Sound.VILLAGER_NO, 1.0F, 1.0F);
         }
      }
   }
}
