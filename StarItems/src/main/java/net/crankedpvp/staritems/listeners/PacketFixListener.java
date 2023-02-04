package net.crankedpvp.staritems.listeners;

import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.staritems.tasks.ChromaPacketTask;
import net.crankedpvp.staritems.tasks.FounderStarPacketTask;
import net.crankedpvp.staritems.tasks.PrismaPacketTask;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.PlayerInventory;

public class PacketFixListener implements Listener {

    private StarItemsPlugin plugin;
    public PacketFixListener(StarItemsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void inventoryCloseEvent(InventoryCloseEvent event) {
        if(event.getPlayer() == null || !(event.getPlayer() instanceof Player)) return;
        System.out.println("here?");
        Player player = (Player) event.getPlayer();
        if(event.getInventory() == null) return;
        System.out.println("here?");
        if(!(event.getInventory() instanceof PlayerInventory)) return;
        System.out.println("is instance");
        if(!ChromaPacketTask.playersWithChromaEquipped.containsKey(player)) return;
        ChromaPacketTask.playPacket(player);

        if(!FounderStarPacketTask.playersWithFounderStarEquipped.containsKey(player)) return;
        FounderStarPacketTask.playPacket(player);

        if(!PrismaPacketTask.playersWithPrismaEquipped.containsKey(player)) return;
        PrismaPacketTask.playPacket(player);
    }
}
