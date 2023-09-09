package net.crankedpvp.crankedutils.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.inventory.CraftingInventory;
import org.bukkit.inventory.ItemStack;

public class DupePatch implements Listener {
    @EventHandler
    public void removeItemWhenOpen(InventoryOpenEvent event) {
        if(event.getPlayer() == null) return;
        if(event.getView().getTopInventory() instanceof CraftingInventory || event.getPlayer().getOpenInventory().getTopInventory() == null) return;
        ItemStack itemStack = event.getPlayer().getItemOnCursor();
        if(ItemUtils.isAirOrNull(itemStack)) return;
        event.getPlayer().setItemOnCursor(null);
        event.getPlayer().getInventory().addItem(itemStack);
    }

    @EventHandler
    public void preprocessCommand(PlayerCommandPreprocessEvent event) {
        if(event.getPlayer() == null) return;
        if(event.getMessage() == null) return;

        if(event.getMessage().startsWith("/")) {
            if(event.getPlayer().getOpenInventory().getTopInventory() instanceof CraftingInventory || event.getPlayer().getOpenInventory().getTopInventory() == null) return;
            event.setCancelled(true);
            if (event.getPlayer().isOp()) {
                event.getPlayer().sendMessage(CC.translate("&cYou cannot execute commands while inside of a GUI"));
            }
        }
    }
}
