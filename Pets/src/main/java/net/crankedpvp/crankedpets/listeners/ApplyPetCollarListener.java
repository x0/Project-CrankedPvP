package net.crankedpvp.crankedpets.listeners;

import net.crankedpvp.crankedpets.CollarAPI;
import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.CrankedPetsAPI;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class ApplyPetCollarListener implements Listener {

    private CrankedPets plugin;
    public ApplyPetCollarListener(CrankedPets plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void applyPetCollar(InventoryClickEvent event) {
        if(event.getCurrentItem() == null || event.getCurrentItem().getType() == Material.AIR || event.getCursor() == null || event.getCursor().getType() == Material.AIR) return;
        Player player = (Player) event.getWhoClicked();

        if(!CollarAPI.isPetCollar(event.getCursor())) return;
        event.setCancelled(true);
        if(!CrankedPetsAPI.isPet(event.getCurrentItem())) {
            player.sendMessage(CC.translate("&c&l(!) &cYou cannot apply a pet collar to this item"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        if(CollarAPI.hasPetCollar(event.getCurrentItem())) {
            player.sendMessage(CC.translate("&c&l(!) &cThis pet already has a collar applied"));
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

        event.setCurrentItem(CollarAPI.addCollarToPet(event.getCurrentItem()));
        player.sendMessage(CC.translate("&a&l(!) &aYou have successfully applied a pet collar to your pet"));
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
    }
}
