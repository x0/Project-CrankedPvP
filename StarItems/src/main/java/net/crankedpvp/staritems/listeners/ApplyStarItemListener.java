package net.crankedpvp.staritems.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class ApplyStarItemListener implements Listener {

    private StarItemsPlugin plugin;
    public ApplyStarItemListener(StarItemsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void inventoryClick(InventoryClickEvent event) {
        if(event.getCurrentItem() == null || event.getCurrentItem().getType() == Material.AIR) return;
        if(event.getCursor() == null || event.getCursor().getType() == Material.AIR) return;

        ItemStack cursor = event.getCursor();
        if(!StarItemsAPI.isStarItem(cursor)) return;
        StarItem starItem = StarItemsAPI.getStarItemFromItemStack(cursor);

        Player player = (Player) event.getWhoClicked();
        if(!event.getCurrentItem().getType().name().endsWith("HELMET")) {
            player.sendMessage(CC.translate(StarItemsPlugin.prefix + "&cThis star item can only be applied to helmets"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        event.setCancelled(true);
        if(StarItemsAPI.itemHasStarItemEquipped(event.getCurrentItem())) {
            player.sendMessage(CC.translate(StarItemsPlugin.prefix + "&cThis item already has a star item equipped"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        event.setCursor(ItemUtils.decreaseItemStackAmountByOne(cursor));

        ItemBuilder clickedItem = new ItemBuilder(event.getCurrentItem());
        assert starItem != null;
        clickedItem.addLore("&f&lSTAR ITEM: " + starItem.getDisplayName());
        NBTItem clickedItemNBT = new NBTItem(clickedItem.colorize().build());
        clickedItemNBT.setString("starItem", starItem.getID());
        event.setCurrentItem(clickedItemNBT.getItem());
        player.updateInventory();
    }
}
