package net.crankedpvp.holywhitescrolls.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.InventoryClickUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.holywhitescrolls.HolyWhitescrollAPI;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class ApplyHolyWhitescroll implements Listener {

    @EventHandler
    public void applyHolyWhitescroll(InventoryClickEvent event) {
        if(event.getCurrentItem() == null || event.getCurrentItem().getType() == Material.AIR || event.getCursor() == null || event.getCursor().getType() == Material.AIR) return;
        Player player = (Player) event.getWhoClicked();

        if(!HolyWhitescrollAPI.isHolyWhitescroll(event.getCursor())) return;
        //if (event.getClickedInventory() != event.getWhoClicked().getOpenInventory().getBottomInventory()) return;
        if(!InventoryClickUtils.canClickItem(event)) return;
        event.setCancelled(true);
        if(!ItemUtils.isWeapon(event.getCurrentItem()) && !ItemUtils.isArmor(event.getCurrentItem())) {
            player.sendMessage(CC.translate("&c&l(!) &cYou cannot apply a holy white scroll to this item"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        if(HolyWhitescrollAPI.hasHolyWhitescroll(event.getCurrentItem())) {
            player.sendMessage(CC.translate("&c&l(!) &cThere is already a holy white scroll equipped on this item"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        if(HolyWhitescrollAPI.isCorrupt(event.getCurrentItem())) {
            player.sendMessage(CC.translate("&c&l(!) &cThis item is corrupt and no more holy white scrolls can be applied"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }


        ItemStack cursor = event.getCursor();
        int amount = cursor.getAmount();
        if (amount <= 1) {
            event.setCursor(null);
        } else {
            cursor.setAmount(amount - 1);
            event.setCursor(cursor);
        }

        event.setCurrentItem(HolyWhitescrollAPI.addHolyWhitescrollToItem(event.getCurrentItem()));
        player.sendMessage(CC.translate("&a&l(!) &aYou have successfully applied a holy white scroll to this item"));
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
    }
}
