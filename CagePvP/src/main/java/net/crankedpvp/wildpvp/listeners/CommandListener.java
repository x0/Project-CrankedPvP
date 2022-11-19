package net.crankedpvp.wildpvp.listeners;

import net.crankedpvp.wildpvp.CagePvPPlugin;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

import java.util.Iterator;

public class CommandListener implements Listener {
   private final CagePvPPlugin instance;

   public CommandListener(CagePvPPlugin instance) {
      this.instance = instance;
   }

   @EventHandler
   public void onPlayerCommandPreprocess(PlayerCommandPreprocessEvent event) {
      if (!event.getMessage().toLowerCase().startsWith("/wildpvp") && !event.getMessage().toLowerCase().startsWith("/1v1")) {
         if(event.getPlayer().hasPermission("cranked.admin")) return;
         Player player = event.getPlayer();
         FileConfiguration configLoad = this.instance.getConfig();
         Iterator var4 = configLoad.getStringList("Listeners.Command.AllowedCommands").iterator();

         String allowedCommand;
         do {
            if (!var4.hasNext()) {
               if (!this.instance.getWildPvPManager().hasWildPvP(player)) {
                  return;
               }

               event.setCancelled(true);
               player.sendMessage(ChatColor.translateAlternateColorCodes('&', configLoad.getString("Listeners.Command.Match.Message")));
               player.playSound(player.getLocation(), Sound.ANVIL_LAND, 1.0F, 1.0F);
               return;
            }

            allowedCommand = (String)var4.next();
         } while(!event.getMessage().split(" ")[0].toLowerCase().equalsIgnoreCase("/" + allowedCommand.toLowerCase()));

      }
   }
}
