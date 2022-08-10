package com.drtshock.playervaults.listeners;

import com.drtshock.playervaults.commands.SearchCommand;
import de.tr7zw.nbtapi.NBTItem;
import de.tr7zw.nbtapi.utils.ReflectionUtil;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;

public class PvSearchListener implements Listener {
    @EventHandler
    public void onInventoryClick2(InventoryClickEvent e) {
        Player p = (Player)e.getWhoClicked();
        InventoryView inventory = p.getOpenInventory();
        if (ChatColor.stripColor(inventory.getTopInventory().getName()).toLowerCase().contains("vaults (")) {
            e.setCancelled(true);
            if (e.getCurrentItem() == null) return;
            NBTItem nbtItem = new NBTItem(e.getCurrentItem());
            int vaultNr = nbtItem.getInteger("vaultNr");
            Player player = Bukkit.getPlayer(ChatColor.stripColor(inventory.getTopInventory().getName()).split(" ")[0]);
            SearchCommand.openVault(p, player.getUniqueId(), vaultNr);
        }

    }
}
