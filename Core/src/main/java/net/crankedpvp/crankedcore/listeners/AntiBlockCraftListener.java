package net.crankedpvp.crankedcore.listeners;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.PrepareItemCraftEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.List;

public class AntiBlockCraftListener implements Listener {
    private List<Material> blockItems = Arrays.asList(Material.BOOK_AND_QUILL, Material.GOLDEN_APPLE, Material.HOPPER, Material.BOAT, Material.MINECART, Material.POWERED_MINECART, Material.POWERED_RAIL,Material.RAILS, Material.DETECTOR_RAIL);


    @EventHandler
    public void craftItem(PrepareItemCraftEvent e) {
        Material itemType = e.getRecipe().getResult().getType();
        if (blockItems.contains(itemType)) {
            e.getInventory().setResult(new ItemStack(Material.AIR));
            for (HumanEntity he : e.getViewers()) {
                if (he instanceof Player)
                    he.sendMessage(ChatColor.RED + "You are not allowed to craft this item!");
            }
        }
    }
}
