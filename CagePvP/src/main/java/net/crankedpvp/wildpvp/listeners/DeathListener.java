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
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

import java.util.Iterator;

public class DeathListener implements Listener {
   private final CagePvPPlugin instance;

   public DeathListener(CagePvPPlugin instance) {
      this.instance = instance;
   }

   @EventHandler
   public void onPlayerDeath(PlayerDeathEvent event) {
      Player player = event.getEntity();
      CombatTagManager combatTagManager = this.instance.getCombatTagManager();
      CageMatchManager cageMatchManager = this.instance.getWildPvPManager();
      ImmuneManager immuneManager = this.instance.getImmuneManager();
      FileConfiguration configLoad = this.instance.getConfig();
      if (cageMatchManager.hasWildPvP(player)) {
         CageMatch cageMatch = cageMatchManager.getWildPvP(player);
         if (cageMatch.hasJoined()) {
            cageMatch.setEnded(true);
            Player creator;
            Immune immune;
            Iterator var10;
            Player all;
            if (cageMatch.isJoined(player)) {
               creator = cageMatch.getCreator();
               cageMatch.hideBorder(player);
               cageMatch.hideBorder(creator);
               player.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Death.Lost.Message").replace("%player", creator.getName())));
               player.playSound(player.getLocation(), Sound.ENDERDRAGON_GROWL, 1.0F, 5.0F);
               if (configLoad.getBoolean("WildPvP.Match.Title")) {
                  TitleManager.sendTitle(player, ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Death.Lost.Title.Title")), ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Death.Lost.Title.SubTitle")), 0, 30, 10);
               }

               creator.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Death.Won.Message").replace("%player", player.getName())));
               creator.playSound(creator.getLocation(), Sound.ENDERDRAGON_GROWL, 1.0F, 5.0F);
               if (configLoad.getBoolean("WildPvP.Match.Title")) {
                  TitleManager.sendTitle(creator, ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Death.Won.Title.Title")), ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Death.Won.Title.SubTitle")), 0, 30, 10);
               }

               immune = immuneManager.createImmune(creator);
               immune.start();
               var10 = Bukkit.getOnlinePlayers().iterator();

               while(var10.hasNext()) {
                  all = (Player)var10.next();
                  if (!all.getUniqueId().equals(player.getUniqueId()) && !all.getUniqueId().equals(creator.getUniqueId())) {
                     all.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Death.Broadcast.Message").replace("%winner", creator.getName()).replace("%loser", player.getName())));
                  }
               }

               if (combatTagManager.isTagged(creator)) {
                  combatTagManager.removeTag(creator);
               }
            } else {
               creator = cageMatch.getJoined();
               cageMatch.hideBorder(player);
               cageMatch.hideBorder(creator);
               player.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Death.Lost.Message").replace("%player", creator.getName())));
               player.playSound(player.getLocation(), Sound.ENDERDRAGON_GROWL, 1.0F, 5.0F);
               if (configLoad.getBoolean("WildPvP.Match.Title")) {
                  TitleManager.sendTitle(player, ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Death.Lost.Title.Title")), ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Death.Lost.Title.SubTitle")), 0, 30, 10);
               }

               creator.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Death.Won.Message").replace("%player", player.getName())));
               creator.playSound(creator.getLocation(), Sound.ENDERMAN_TELEPORT, 1.0F, 5.0F);
               if (configLoad.getBoolean("WildPvP.Match.Title")) {
                  TitleManager.sendTitle(creator, ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Quit.Won.Title.Title")), ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Quit.Won.Title.SubTitle")), 0, 30, 10);
               }

               immune = immuneManager.createImmune(creator);
               immune.start();
               var10 = Bukkit.getOnlinePlayers().iterator();

               while(var10.hasNext()) {
                  all = (Player)var10.next();
                  if (!all.getUniqueId().equals(player.getUniqueId()) && !all.getUniqueId().equals(creator.getUniqueId())) {
                     all.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Death.Broadcast.Message").replace("%winner", creator.getName()).replace("%loser", player.getName())));
                  }
               }

               if (combatTagManager.isTagged(creator)) {
                  combatTagManager.removeTag(creator);
               }
            }
         } else {
            player.sendMessage(configLoad.getString("Listeners.Death.Alone.Message"));
            player.playSound(player.getLocation(), Sound.IRONGOLEM_HIT, 1.0F, 1.0F);
         }

         cageMatchManager.removeWildPvP(cageMatch);
      }
   }
}
