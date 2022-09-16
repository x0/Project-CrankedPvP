package net.crankedpvp.crankedcore.listeners;

import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class EnderpearlStackListener implements Listener {


    @EventHandler
    public void onInventoryClickWithEnderpearl(InventoryClickEvent event) {
        if (ItemUtils.isAirOrNull(event.getCursor())) return;
        if (ItemUtils.isAirOrNull(event.getCurrentItem())) return;

        ItemStack cursor = event.getCursor();
        ItemStack current = event.getCurrentItem();

        if (current.hasItemMeta()) return;
        if (cursor.hasItemMeta()) return;

        if (cursor.getType() != Material.ENDER_PEARL) return;
        if (current.getType() != Material.ENDER_PEARL) return;

        event.setCancelled(true);

        event.setCursor(null);
        event.setCurrentItem(new ItemStack(Material.ENDER_PEARL, current.getAmount() + cursor.getAmount()));
    }
}
