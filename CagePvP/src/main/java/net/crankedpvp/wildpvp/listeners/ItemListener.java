package net.crankedpvp.wildpvp.listeners;

import net.crankedpvp.wildpvp.CagePvPPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerPickupItemEvent;

public class ItemListener implements Listener {
   private final CagePvPPlugin instance;

   public ItemListener(CagePvPPlugin instance) {
      this.instance = instance;
   }

   @EventHandler
   public void onPlayerPickupItem(PlayerPickupItemEvent event) {
      if (!event.isCancelled()) {
         Player player = event.getPlayer();
         if (this.instance.getWildPvPManager().hasWildPvP(player)) {

            //for(String item : this.instance.getConfig().getStringList("WildPvP.Match.ItemPickupBlacklist")) {
               //if(event.getItem().getItemStack().getType().name().equalsIgnoreCase(item)) {
                  event.setCancelled(true);
                  //break;
               //}
            //}

         }
      }
   }
}
