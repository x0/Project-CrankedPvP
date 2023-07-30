package net.crankedpvp.killcounters.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.killcounters.KillCounterAPI;
import net.crankedpvp.killcounters.KillCounterPlugin;
import net.crankedpvp.killcounters.file.Language;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class CounterApplyListener implements Listener {

    private final KillCounterPlugin plugin;
    public CounterApplyListener(KillCounterPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void applyKillCounterOrb(InventoryClickEvent event) {
        if(event.getCursor() == null || event.getCurrentItem() == null || event.getCursor().getType() == Material.AIR || event.getCurrentItem().getType() == Material.AIR) return;
        if(!itemIsWeapon(event.getCurrentItem())) return;
        final NBTItem nbtClickedItem = new NBTItem(event.getCurrentItem());
        final NBTItem nbtCursorItem =  new NBTItem(event.getCursor());
        if(!nbtCursorItem.hasKey("savageCustomItem")) return;
        if(!nbtCursorItem.getString("savageCustomItem").equals("killCounter")) return;
        event.setCancelled(true);
        if(nbtClickedItem.hasKey("killCounterApplied")) {
            Language.KILLCOUNTER_ALREADY_APPLIED.send(event.getWhoClicked());
            ((Player) event.getWhoClicked()).getPlayer().playSound(event.getWhoClicked().getLocation(), Sound.ANVIL_LAND, 3F, 1.2F);
            return;
        }
        event.setCursor(removeHeldItem(event.getCursor(), 1));
        event.setCurrentItem(KillCounterAPI.addOrbToItem(event.getCurrentItem()));
        String displayName = event.getCurrentItem().getItemMeta().hasDisplayName() ? event.getCurrentItem().getItemMeta().getDisplayName() : event.getCurrentItem().getType().name();
        event.getWhoClicked().sendMessage(Language.KILLCOUNTER_APPLIED.getValue().replace("%item%", displayName));
        ((Player) event.getWhoClicked()).getPlayer().playSound(event.getWhoClicked().getLocation(), Sound.SUCCESSFUL_HIT, 5F, 1.2F);
    }

    private boolean itemIsWeapon(ItemStack itemStack) {
        return itemStack.getType().name().endsWith("_SWORD") || itemStack.getType().name().endsWith("_AXE") || itemStack.getType().name().endsWith("_HOE");
    }

    private ItemStack removeHeldItem(ItemStack itemStack, int amount) {
        if (itemStack.getAmount() > amount) {
            itemStack.setAmount(itemStack.getAmount() - amount);
            return itemStack;
        }
        return new ItemStack(Material.AIR);
    }
}
