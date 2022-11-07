package net.crankedpvp.wildpvp.listeners;

import net.crankedpvp.wildpvp.CagePvPPlugin;
import net.crankedpvp.wildpvp.immune.ImmuneManager;
import net.crankedpvp.wildpvp.wildpvp.CageMatch;
import net.crankedpvp.wildpvp.wildpvp.CageMatchManager;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.ThrownPotion;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PotionSplashEvent;

import java.util.Iterator;

public class PotionListener implements Listener {
   private final CagePvPPlugin instance;

   public PotionListener(CagePvPPlugin instance) {
      this.instance = instance;
   }

   @EventHandler
   public void onPotionSplash(PotionSplashEvent event) {
      if (event.getAffectedEntities().size() != 0) {
         ThrownPotion thrownPotion = event.getPotion();
         CageMatchManager cageMatchManager = this.instance.getWildPvPManager();
         ImmuneManager immuneManager = this.instance.getImmuneManager();
         Iterator<LivingEntity> affectedEntitiesIterator = event.getAffectedEntities().iterator();
         if (thrownPotion.getShooter() != null && thrownPotion.getShooter() instanceof Player) {
            Player shooter = (Player)thrownPotion.getShooter();
            if (cageMatchManager.hasWildPvP(shooter)) {
               CageMatch cageMatch = cageMatchManager.getWildPvP(shooter);

               while(affectedEntitiesIterator.hasNext()) {
                  LivingEntity livingEntity = (LivingEntity)affectedEntitiesIterator.next();
                  if (livingEntity instanceof Player) {
                     Player player = (Player)livingEntity;
                     if (!player.getUniqueId().equals(shooter.getUniqueId()) && !cageMatch.isParticipant(player)) {
                        affectedEntitiesIterator.remove();
                        event.setIntensity(livingEntity, 0.0D);
                     }
                  }
               }
            } else {
               LivingEntity livingEntity;
               Player player;
               if (immuneManager.hasImmune(shooter)) {
                  while(affectedEntitiesIterator.hasNext()) {
                     livingEntity = (LivingEntity)affectedEntitiesIterator.next();
                     if (livingEntity instanceof Player) {
                        player = (Player)livingEntity;
                        if (!player.getUniqueId().equals(shooter.getUniqueId())) {
                           affectedEntitiesIterator.remove();
                           event.setIntensity(livingEntity, 0.0D);
                        }
                     }
                  }
               } else {
                  while(true) {
                     do {
                        do {
                           do {
                              if (!affectedEntitiesIterator.hasNext()) {
                                 return;
                              }

                              livingEntity = (LivingEntity)affectedEntitiesIterator.next();
                           } while(!(livingEntity instanceof Player));

                           player = (Player)livingEntity;
                        } while(player.getUniqueId().equals(shooter.getUniqueId()));
                     } while(!cageMatchManager.hasWildPvP(player) && !immuneManager.hasImmune(player));

                     affectedEntitiesIterator.remove();
                     event.setIntensity(livingEntity, 0.0D);
                  }
               }
            }
         } else {
            while(true) {
               LivingEntity livingEntity;
               Player player;
               do {
                  do {
                     if (!affectedEntitiesIterator.hasNext()) {
                        return;
                     }

                     livingEntity = (LivingEntity)affectedEntitiesIterator.next();
                  } while(!(livingEntity instanceof Player));

                  player = (Player)livingEntity;
               } while(!cageMatchManager.hasWildPvP(player) && !immuneManager.hasImmune(player));

               affectedEntitiesIterator.remove();
               event.setIntensity(livingEntity, 0.0D);
            }
         }

      }
   }
}
