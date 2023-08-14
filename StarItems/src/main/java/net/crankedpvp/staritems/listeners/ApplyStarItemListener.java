package net.crankedpvp.staritems.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.InventoryClickUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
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

        //if(event.isCancelled()) return;
        //if (event.getClickedInventory() != event.getWhoClicked().getInventory()) return;

        ItemStack cursor = event.getCursor();
        if(!StarItemsAPI.isStarItem(cursor)) return;
        //if (event.getClickedInventory() != event.getWhoClicked().getOpenInventory().getBottomInventory()) return;
        if(!InventoryClickUtils.canClickItem(event)) return;
        StarItem starItem = StarItemsAPI.getStarItemFromItemStack(cursor);

        Player player = (Player) event.getWhoClicked();
        assert starItem != null;
        if(!event.getCurrentItem().getType().name().endsWith(starItem.getArmorType().name())) {
        //if(starItem.getArmorTypes().stream().map(armorType -> armorType.name().toUpperCase(Locale.ROOT)).noneMatch(string -> event.getCurrentItem().getType().name().endsWith(string))) {
            player.sendMessage(CC.translate(StarItemsPlugin.prefix + "&cThis star item cannot be applied to this item type"));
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
        event.setCurrentItem(starItem.apply(event.getCurrentItem()));
        player.updateInventory();
        LeaderboardsAPI.getPlayerStats(player.getUniqueId()).incrementStarItemsApplied();
    }
}
