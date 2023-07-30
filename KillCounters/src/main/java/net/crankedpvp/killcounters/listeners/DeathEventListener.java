package net.crankedpvp.killcounters.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.killcounters.KillCounterAPI;
import net.crankedpvp.killcounters.KillCounterPlugin;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;


public class DeathEventListener implements Listener {

    private final KillCounterPlugin plugin;
    public DeathEventListener(KillCounterPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void killCounterIncrement(EntityDeathEvent event) {
        if(event.getEntity() == null) return;
        if(event.getEntity().getKiller() == null) return;
        if(!(event.getEntity() instanceof Player)) return;


        ItemStack itemStack = event.getEntity().getKiller().getItemInHand();

        if(itemStack == null) return;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.getBoolean("killCounterApplied")) return;
        if(!nbtItem.hasKey("killCount")) return;

        event.getEntity().getKiller().setItemInHand(KillCounterAPI.incrementKillsOnCounter(itemStack, 1));
        event.getEntity().getKiller().playSound(event.getEntity().getKiller().getLocation(), Sound.ORB_PICKUP, 2.0F, 2.0F);
    }
}
