package net.crankedpvp.itemflip.listeners;


import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.itemflip.CrankedItemFlipPlugin;
import net.crankedpvp.itemflip.data.ItemFlipData;
import net.crankedpvp.itemflip.data.ItemFlipPlayerData;
import net.crankedpvp.itemflip.enums.Color;
import net.crankedpvp.itemflip.inventory.ItemFlipTradeInventory;
import net.crankedpvp.itemflip.struct.ItemFlipRequest;
import net.crankedpvp.itemflip.tasks.TradeCountdownTask;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class ItemFlipLogicListener implements Listener {
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onClick(InventoryClickEvent event) {
        List<Integer> slots;
        List<ItemStack> items;
        if (event.getInventory().getTitle().equals(CC.Gray + "Active Item Flip")) {
            event.setCancelled(true);
            return;
        }
        if (event.getInventory().getTitle().contentEquals(CC.Gray + "Item Flip Inventory"))
            event.setCancelled(true);
        Player player = (Player)event.getWhoClicked();
        ItemFlipData data = ItemFlipData.findItemFlipData(player);
        if (data == null)
            return;
        event.setCancelled(true);
        if (data.isActive())
            return;
        int slot = event.getSlot();
        Inventory inventory = event.getInventory();
        ItemStack item = event.getCurrentItem();
        if (data.getData().get(0).getPlayer() == player) {
            slots = Arrays.asList(1, 2, 3, 9, 10, 11, 12, 18, 19, 20,
                    21, 27, 28, 29, 30);
            items = data.getData().get(0).getItems();
        } else {
            slots = Arrays.asList(5, 6, 7, 14, 15, 16, 17, 23, 24, 25,
                    26, 32, 33, 34, 35);
            items = data.getData().get(1).getItems();
        }
        if (inventory != event.getClickedInventory()) {
            if (item == null || item.getType() == Material.AIR)
                return;
            for(Integer integer : slots) {
                int pos = integer;
                if(inventory.getItem(pos) == null || inventory.getItem(pos).getType() == Material.AIR) {
                    player.playSound(player.getLocation(), Sound.ORB_PICKUP, 50.0F, 50.0F);
                    items.add(event.getCurrentItem().clone());
                    event.setCurrentItem(null);
                    ItemFlipPlayerData flip_data = (player == data.getData().get(0).getPlayer()) ? data.getData().get(0) : data.getData().get(1);
                    flip_data.setAccepted(false);
                    data.setCountdown(-1);
                    Inventory refresh_inventory = ItemFlipTradeInventory.getInventory(data);
                    for(int i = 0; i < refresh_inventory.getSize(); i++) {
                        ItemStack new_item = refresh_inventory.getItem(i);
                        inventory.setItem(i, new_item);
                    }
                    data.getData().get(0).getPlayer().updateInventory();
                    data.getData().get(1).getPlayer().updateInventory();
                    return;
                }
            }
            return;
        }
        if (item != null && item.getType() != Material.AIR && slots.contains(slot)) {
            items.remove(item);
            event.setCurrentItem(null);
            Inventory refresh_inventory = ItemFlipTradeInventory.getInventory(data);
            Bukkit.getScheduler().runTaskLater(CrankedItemFlipPlugin.getInstance(), () -> player.getInventory().addItem(new ItemStack[] { item }), 20L);
            ItemFlipPlayerData flip_data = (player == data.getData().get(0).getPlayer()) ? data.getData().get(0) : data.getData().get(1);
            flip_data.setAccepted(false);
            data.setCountdown(-1);
            player.playSound(player.getLocation(), Sound.ORB_PICKUP, 50.0F, 50.0F);
            for (int i = 0; i < refresh_inventory.getSize(); i++) {
                ItemStack new_item = refresh_inventory.getItem(i);
                inventory.setItem(i, new_item);
            }
            data.getData().get(0).getPlayer().updateInventory();
            data.getData().get(1).getPlayer().updateInventory();
            return;
        }
        if (item != null && item.getType() != Material.AIR && (new NBTItem(item)).hasKey("item_flip_color")) {
            Color color = Color.valueOf((new NBTItem(item)).getString("item_flip_color"));
            ItemFlipPlayerData flip_data = (player == data.getData().get(0).getPlayer()) ? data.getData().get(0) : data.getData().get(1);
            if (color == data.getData().get(0).getColor() || color == data.getData().get(1).getColor())
                return;
            flip_data.setColor(color);
            Inventory refresh_inventory = ItemFlipTradeInventory.getInventory(data);
            for (int i = 0; i < refresh_inventory.getSize(); i++) {
                ItemStack new_item = refresh_inventory.getItem(i);
                inventory.setItem(i, new_item);
            }
            data.getData().get(0).getPlayer().updateInventory();
            data.getData().get(1).getPlayer().updateInventory();
            return;
        }
        if ((slot == 0 && player == data.getData().get(0).getPlayer()) || (slot == 8 && player == data.getData().get(1).getPlayer())) {
            if (data.getCountdown() != -1 && (!data.getData().get(0).isAccepted() || !data.getData().get(1).isAccepted()))
                return;
            ItemFlipPlayerData flip_data = (player == data.getData().get(0).getPlayer()) ? data.getData().get(0) : data.getData().get(1);
            if (flip_data.getItems().size() == 0) {
                player.playSound(player.getLocation(), Sound.ITEM_BREAK, 0.75F, 2.0F);
                player.sendMessage(CC.RedB + "(!) " + CC.Red + "You must wager atleast one item!");
                return;
            }
            if (data.getData().get(0).isAccepted() && data.getData().get(1).isAccepted())
                data.setCountdown(-1);
            flip_data.setAccepted(!flip_data.isAccepted());
            player.playSound(player.getLocation(), Sound.ORB_PICKUP, 25.0F, 25.0F);
            Inventory refresh_inventory = ItemFlipTradeInventory.getInventory(data);
            for (int i = 0; i < refresh_inventory.getSize(); i++) {
                ItemStack new_item = refresh_inventory.getItem(i);
                inventory.setItem(i, new_item);
            }
            data.getData().get(0).getPlayer().updateInventory();
            data.getData().get(1).getPlayer().updateInventory();
            if (data.getData().get(0).isAccepted() && data.getData().get(1).isAccepted()) {
                data.setCountdown(10);
                (new TradeCountdownTask(data, inventory)).runTaskTimer(CrankedItemFlipPlugin.getInstance(), 20L, 20L);
            }
        }
    }

    @EventHandler
    public void onLeave(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        ItemFlipData data = ItemFlipData.findItemFlipData(player);
        if (data != null && data.isActive())
            data.remove();
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onInventoryClose(InventoryCloseEvent event) {
        Player player = (Player)event.getPlayer();
        ItemFlipData data = ItemFlipData.findItemFlipData(player);
        if (data == null || data.isActive())
            return;
        Player other = (player == data.getData().get(0).getPlayer()) ? data.getData().get(1).getPlayer() : data.getData().get(0).getPlayer();
        data.remove();
        other.sendMessage(CC.RedB + "(!) " + CC.Red + player.getName() + " has closed out of the Item Flip Inventory!");
        player.sendMessage(CC.RedB + "(!) " + CC.Red + "You have closed out of the item flip inventory!");
        other.closeInventory();
        data.getData().get(0).getItems().forEach(item -> data.getData().get(0).getPlayer().getInventory().addItem(new ItemStack[] { item }));
        data.getData().get(1).getItems().forEach(item -> data.getData().get(1).getPlayer().getInventory().addItem(new ItemStack[] { item }));
    }

    @EventHandler
    public void onFlipRequestLogout(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        ItemFlipRequest request = ItemFlipRequest.findInstance(player);
        if (request != null)
            request.remove();
    }

    @EventHandler
    public void onTeleport(PlayerTeleportEvent e) {
        if (e.getTo().getWorld().getName().equals("world") || e.getTo().getWorld().getName().equals("flat"))

        return;
        Player player = e.getPlayer();
        ItemFlipRequest request = ItemFlipRequest.findInstance(player);
        if (request == null) return;
        Player sender = request.getSender();
        Player receiver = request.getReceiver();
        request.remove();
        if (sender.isOnline())
            sender.sendMessage(CC.RedB + "(/ITEMFLIP) " + CC.Red + "Your Item Flip Request to " + receiver.getName() + " has expired!");
        if (receiver.isOnline())
            receiver.sendMessage(CC.RedB + "(/ITEMFLIP) " + CC.Red + sender.getName() + "'s Item Flip Request to you has expired!");
    }
}
