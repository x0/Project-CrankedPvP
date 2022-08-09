package net.crankedpvp.trade.utils;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

import net.crankedpvp.trade.TradePlugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class CosmicGUI {
    public static Set<String> allGUINames = new HashSet();
    public static Map<UUID, CosmicGUI> activeGUIs = new ConcurrentHashMap();
    public CosmicGUI parentGUI;
    protected String title;
    protected int size;
    protected Player player;
    protected Inventory inventory;
    private Map<Integer, InventoryItem> inventoryItems;
    private String owningPluginName;
    private Runnable closeRunnable;

    public CosmicGUI(Player player, String title, int size) {
        this(player, title, size, InventoryType.CHEST);
    }

    public CosmicGUI(Player player, String title, int size, InventoryType type) {
        this.inventoryItems = new HashMap();
        this.inventory = type == InventoryType.CHEST ? Bukkit.createInventory((InventoryHolder)null, size, title) : Bukkit.createInventory((InventoryHolder)null, type);
        this.player = player;
        this.size = size;
        this.title = title;
        allGUINames.add(this.title);
    }

    public static CosmicGUI getActiveGUI(UUID uuid) {
        return (CosmicGUI)activeGUIs.get(uuid);
    }

    public static void removeGUI(UUID uuid) {
        activeGUIs.remove(uuid);
    }

    public void onUnknownItemClick(InventoryClickEvent event) {
    }

    public abstract void redraw();

    public void openGUI(JavaPlugin owning) {
        this.owningPluginName = owning.getName();
        CosmicGUI currentlyActive = (CosmicGUI)activeGUIs.get(this.player.getUniqueId());
        if (currentlyActive != null) {
            Bukkit.getLogger().info("Closing already open menu first!");
            Bukkit.getScheduler().scheduleSyncDelayedTask(owning, () -> {
                currentlyActive.close();
                activeGUIs.put(this.player.getUniqueId(), this);
                this.redraw();
                this.player.openInventory(this.inventory);
            });
        } else {
            activeGUIs.put(this.player.getUniqueId(), this);
            this.redraw();
            this.player.openInventory(this.inventory);
        }
    }

    public void setItem(int slot, InventoryItem inventoryItem) {
        if (inventoryItem != null && inventoryItem.getItem() != null) {
            this.inventoryItems.put(slot, inventoryItem);
            this.inventory.setItem(slot, inventoryItem.getItem());
        } else {
            this.removeItem(slot);
        }
    }

    public void closeWithDelay() {
        this.closeWithDelay((Consumer)null);
    }

    public void closeWithDelay(Consumer<Player> afterClose) {
        Bukkit.getScheduler().scheduleSyncDelayedTask(TradePlugin.getInstance(), () -> {
            this.player.closeInventory();
            if (afterClose != null) {
                afterClose.accept(this.player);
            }

        }, 1L);
    }

    public void setItem(int slot, ItemStack item, Runnable runnable) {
        this.setItem(slot, (new InventoryItem(item)).click(runnable));
    }

    public void onInventoryClose() {
        if (this.closeRunnable != null) {
            this.closeRunnable.run();
        }

    }

    public void close() {
        this.onInventoryClose();
        this.player.closeInventory();
    }

    public void removeItem(int slot) {
        this.inventory.setItem(slot, (ItemStack)null);
        this.inventoryItems.remove(slot);
    }

    public CosmicGUI setOnClose(Runnable runnable) {
        this.closeRunnable = runnable;
        return this;
    }

    public boolean isInventory(Inventory inventory) {
        return this.inventory.equals(inventory);
    }

    public CosmicGUI getParentGUI() {
        return this.parentGUI;
    }

    public CosmicGUI setParentGUI(CosmicGUI parent) {
        this.parentGUI = parent;
        return this;
    }

    public Map<Integer, InventoryItem> getInventoryItems() {
        return this.inventoryItems;
    }

    public String getOwningPluginName() {
        return this.owningPluginName;
    }

    public void setOwningPluginName(String owningPluginName) {
        this.owningPluginName = owningPluginName;
    }

    public Runnable getCloseRunnable() {
        return this.closeRunnable;
    }
}
