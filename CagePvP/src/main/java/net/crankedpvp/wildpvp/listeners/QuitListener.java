package net.crankedpvp.wildpvp.listeners;

import net.crankedpvp.wildpvp.CagePvPPlugin;
import net.crankedpvp.wildpvp.combattag.CombatTagManager;
import net.crankedpvp.wildpvp.immune.Immune;
import net.crankedpvp.wildpvp.immune.ImmuneManager;
import net.crankedpvp.wildpvp.utils.TitleManager;
import net.crankedpvp.wildpvp.wildpvp.CageMatch;
import net.crankedpvp.wildpvp.wildpvp.CageMatchManager;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.Iterator;

public class QuitListener implements Listener {
   private final CagePvPPlugin instance;

   public QuitListener(CagePvPPlugin instance) {
      this.instance = instance;
   }

   @EventHandler(
      priority = EventPriority.LOWEST
   )
   public void onPlayerQuit(PlayerQuitEvent event) {
      Player player = event.getPlayer();
      this.instance.getPlayerDataManager().removePlayerData(player);
      CombatTagManager combatTagManager = this.instance.getCombatTagManager();
      CageMatchManager cageMatchManager = this.instance.getWildPvPManager();
      ImmuneManager immuneManager = this.instance.getImmuneManager();
      FileConfiguration configLoad = this.instance.getConfig();
      if (immuneManager.hasImmune(player)) {
         Immune immune = immuneManager.getImmune(player);
         immune.setCancelled(true);
         immuneManager.removeImmune(immune);
      }

      if (cageMatchManager.hasWildPvP(player)) {
         CageMatch cageMatch = cageMatchManager.getWildPvP(player);
         cageMatch.setEnded(true);
         if (cageMatch.hasJoined()) {
            Player joined;
            if (!combatTagManager.isTagged(player)) {
               if (cageMatch.isJoined(player)) {
                  joined = cageMatch.getCreator();
                  cageMatch.teleportToJoinLocation(player);
                  cageMatch.hideBorder(joined);
                  joined.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Quit.Left.Message").replace("%player", player.getName())));
                  joined.playSound(joined.getLocation(), Sound.IRONGOLEM_HIT, 1.0F, 1.0F);

               } else {
                  joined = cageMatch.getJoined();
                  cageMatch.teleportToJoinLocation(joined);
                  cageMatch.hideBorder(joined);
                  joined.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Quit.Left.Message").replace("%player", player.getName())));
                  joined.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Quit.Teleported.Message").replace("%player", player.getName())));
                  joined.playSound(joined.getLocation(), Sound.ENDERMAN_TELEPORT, 1.0F, 1.0F);

               }
               if (configLoad.getBoolean("WildPvP.Match.Title")) {
                  TitleManager.sendTitle(joined, ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Quit.Left.Title.Title")), ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Quit.Left.Title.SubTitle")), 0, 30, 10);
               }
            } else {
               Immune immune;
               Iterator var10;
               Player all;
               if (cageMatch.isJoined(player)) {
                  joined = cageMatch.getCreator();

               } else {
                  joined = cageMatch.getJoined();

               }
               cageMatch.hideBorder(joined);
               joined.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Quit.Won.Message").replace("%player", player.getName())));
               joined.playSound(joined.getLocation(), Sound.ENDERDRAGON_GROWL, 1.0F, 5.0F);
               if (configLoad.getBoolean("WildPvP.Match.Title")) {
                  TitleManager.sendTitle(joined, ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Quit.Won.Title.Title")), ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Quit.Won.Title.SubTitle")), 0, 30, 10);
               }
               combatTagManager.removeTag(joined);
               immune = immuneManager.createImmune(joined);
               immune.start();
               var10 = Bukkit.getOnlinePlayers().iterator();
               while(var10.hasNext()) {
                  all = (Player)var10.next();
                  if (!all.getUniqueId().equals(joined.getUniqueId())) {
                     all.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Quit.Broadcast.Message").replace("%winner", joined.getName()).replace("%loser", player.getName())));
                  }
               }
            }
            if (combatTagManager.isTagged(joined)) {
               combatTagManager.removeTag(joined);
            }
         }

         cageMatchManager.removeWildPvP(cageMatch);
      }

   }
}
