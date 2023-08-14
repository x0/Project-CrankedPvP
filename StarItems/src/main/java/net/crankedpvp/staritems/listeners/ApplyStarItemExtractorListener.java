package net.crankedpvp.staritems.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.InventoryClickUtils;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class ApplyStarItemExtractorListener implements Listener {

    private StarItemsPlugin plugin;
    public ApplyStarItemExtractorListener(StarItemsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void inventoryClick(InventoryClickEvent event) {
        if(event.getCurrentItem() == null || event.getCurrentItem().getType() == Material.AIR) return;
        if(event.getCursor() == null || event.getCursor().getType() == Material.AIR) return;

        //if(event.isCancelled()) return;
        //if (event.getClickedInventory() != event.getWhoClicked().getInventory()) return;

        ItemStack cursor = event.getCursor();
        if(!StarItemsAPI.isStarItemExtractor(event.getCursor())) return;
        //if (event.getClickedInventory() != event.getWhoClicked().getOpenInventory().getBottomInventory()) return;
        if(!InventoryClickUtils.canClickItem(event)) return;
        StarItem starItem = StarItemsAPI.getEquippedStarItem(event.getCurrentItem());
        Player player = (Player) event.getWhoClicked();
        if(starItem == null) {
            player.sendMessage(CC.translate(StarItemsPlugin.prefix + "&cThis item does not have a star item equipped"));
            return;
        }
        if(!InventoryUtils.hasAvaliableSlot(player, 1)) {
            player.sendMessage(CC.translate(StarItemsPlugin.prefix + "&cYou do not have enough inventory slots to extract a star item"));
            return;
        }
        event.setCancelled(true);
        player.getInventory().addItem(starItem.buildItem());
        event.setCursor(ItemUtils.decreaseItemStackAmountByOne(cursor));
        event.setCurrentItem(starItem.unapply(event.getCurrentItem()));

        player.updateInventory();
    }
}
