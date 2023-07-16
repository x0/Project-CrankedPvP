package net.crankedpvp.staritems.listeners;

import net.crankedpvp.staritems.StarItemsPlugin;
import org.bukkit.event.Listener;

public class PacketListeners implements Listener {

    private StarItemsPlugin plugin;
    public PacketListeners(StarItemsPlugin plugin) {
        this.plugin = plugin;
    }


/*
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

 */

    /*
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

     */

    /*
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
                    FounderStarPacketTask.playersWithFounderStarEquipped.remove(event.getPlayer());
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
                    FounderStarPacketTask.playersWithFounderStarEquipped.put(event.getPlayer(),  event.getNewArmorPiece().clone());
                }
            }
        }
    }

     */
}
