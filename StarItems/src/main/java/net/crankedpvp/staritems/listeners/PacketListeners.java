package net.crankedpvp.staritems.listeners;

import net.crankedpvp.crankedutils.events.ArmorEquipEvent;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.staritems.staritems.Chroma;
import net.crankedpvp.staritems.staritems.FounderStar;
import net.crankedpvp.staritems.staritems.Prisma;
import net.crankedpvp.staritems.struct.StarItem;
import net.crankedpvp.staritems.tasks.ChromaPacketTask;
import net.crankedpvp.staritems.tasks.FounderStarPacketTask;
import net.crankedpvp.staritems.tasks.PrismaPacketTask;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class PacketListeners implements Listener {

    private StarItemsPlugin plugin;
    public PacketListeners(StarItemsPlugin plugin) {
        this.plugin = plugin;
    }



    @EventHandler(priority = EventPriority.LOWEST)
    public void onJoin(PlayerJoinEvent event) {
        if(event.getPlayer() == null) return;
        Bukkit.getScheduler().runTaskLater(this.plugin, () -> {
            for(StarItem starItem : StarItemsAPI.getStarItemFromCache(event.getPlayer())) {
                if(starItem instanceof Chroma) {
                    ChromaPacketTask.playersWithChromaEquipped.put(event.getPlayer(), event.getPlayer().getInventory().getHelmet());
                } else if(starItem instanceof Prisma) {
                    PrismaPacketTask.playersWithPrismaEquipped.put(event.getPlayer(),  event.getPlayer().getInventory().getChestplate());
                } else if(starItem instanceof FounderStar) {
                    FounderStarPacketTask.playersWithFounderStarEquipped.put(event.getPlayer(),  event.getPlayer().getInventory().getHelmet());
                }
            }
        }, 40L);
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onLeave(PlayerQuitEvent event) {
        if(event.getPlayer() == null) return;
        for(StarItem starItem : StarItemsAPI.getStarItemFromCache(event.getPlayer())) {
            if(starItem instanceof Chroma) {
                ChromaPacketTask.playersWithChromaEquipped.remove(event.getPlayer());
            } else if(starItem instanceof Prisma) {
                PrismaPacketTask.playersWithPrismaEquipped.remove(event.getPlayer());
            } else if(starItem instanceof FounderStar) {
                FounderStarPacketTask.playersWithFounderStarEquipped.remove(event.getPlayer());
            }
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void armorChangeEvent(ArmorEquipEvent event) {

        if (event.getOldArmorPiece() != null && event.getOldArmorPiece().getType() != Material.AIR) {
            if (StarItemsAPI.itemHasStarItemEquipped(event.getOldArmorPiece())) {
                StarItem starItem = StarItemsAPI.getEquippedStarItem(event.getOldArmorPiece().clone());
                if(starItem instanceof Chroma) {
                    ChromaPacketTask.playersWithChromaEquipped.remove(event.getPlayer());
                } else if(starItem instanceof Prisma) {
                    PrismaPacketTask.playersWithPrismaEquipped.remove(event.getPlayer());
                } else if(starItem instanceof FounderStar) {
                    FounderStarPacketTask.playersWithFounderStarEquipped.put(event.getPlayer(),  event.getPlayer().getInventory().getHelmet());
                }
            }
        }
        if (event.getNewArmorPiece() != null && event.getNewArmorPiece().getType() != Material.AIR) {
            if (StarItemsAPI.itemHasStarItemEquipped(event.getNewArmorPiece())) {
                StarItem starItem = StarItemsAPI.getEquippedStarItem(event.getNewArmorPiece());
                if(starItem instanceof Chroma) {
                    ChromaPacketTask.playersWithChromaEquipped.put(event.getPlayer(), event.getNewArmorPiece().clone());
                } else if(starItem instanceof Prisma) {
                    PrismaPacketTask.playersWithPrismaEquipped.put(event.getPlayer(), event.getNewArmorPiece().clone());
                } else if(starItem instanceof FounderStar) {
                    FounderStarPacketTask.playersWithFounderStarEquipped.remove(event.getPlayer());
                }
            }
        }
    }
}
