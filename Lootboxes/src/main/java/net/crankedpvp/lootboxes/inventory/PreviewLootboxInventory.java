package net.crankedpvp.lootboxes.inventory;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import net.crankedpvp.lootboxes.language.Language;
import net.crankedpvp.lootboxes.struct.Reward;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class PreviewLootboxInventory {
    private final PaginatedGui previewInventory;

    public PaginatedGui getUI() {
        return this.previewInventory;
    }

    public PreviewLootboxInventory(Player player, String name, CrankedLootboxes plugin) {
        this.previewInventory = new PaginatedGui(6, 36, "Cranked Preview Lootbox");
        this.previewInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.previewInventory.getFiller().fillBottom(new GuiItem(createFillerItem()));
        this.previewInventory.getFiller().fillTop(new GuiItem(createFillerItem()));
        ItemStack prevPage = (new ItemBuilder(Material.ARROW, "&c<- Previous Page", "&7Right-Click&7 to go to the previous page.")).colorize().build();
        ItemStack nextPage = (new ItemBuilder(Material.ARROW, "&aNext Page ->", "&7Right-Click&7 to go to the next page.")).colorize().build();
        ItemBuilder info = new ItemBuilder(Material.BOOK_AND_QUILL, "&aPreview Loot");
        if (player.hasPermission("preview.*")) {
            info.addLoreLine("&7Left-Click to add reward to your inventory");
            info.addLoreLine("&7Right-Click to remove a reward");
        }
        this.previewInventory.setItem(1, 5, new GuiItem(info.colorize().build()));
        this.previewInventory.setItem(1, 1, new GuiItem(createExitItem(), event -> player.closeInventory()));
        this.previewInventory.setItem(1, 9, new GuiItem(createExitItem(), event -> player.closeInventory()));
        this.previewInventory.setItem(6, 1, new GuiItem(prevPage, event -> {
            this.previewInventory.previous();
            event.setCancelled(true);
        }));
        this.previewInventory.setItem(6, 9, new GuiItem(nextPage, event -> {
            this.previewInventory.next();
            event.setCancelled(true);
        }));
        for (Reward reward : plugin.getLootboxRegister().getLootbox(name).getRewards()) {
            ItemStack item = reward.getItemStack();
            this.previewInventory.addItem(new GuiItem(item, event -> {
                if (player.hasPermission("lootboxes.admin")) {
                    if (event.isRightClick()) {
                        plugin.getLootboxManager().removeItemFromLootbox(player, item, name);
                        ItemStack itemStack = this.previewInventory.getInventory().getItem(event.getSlot());
                        itemStack.setType(Material.BARRIER);
                        this.previewInventory.setItem(event.getSlot(), new GuiItem(itemStack));
                        player.sendMessage(CC.translate(Language.PREFIX.getMessage() + "&cDeleted " + item.getItemMeta().getDisplayName() + "&r &cfrom " + name));
                        player.playSound(player.getLocation(), Sound.ANVIL_BREAK, 2.0F, 2.0F);
                    }
                    if (event.isLeftClick()) {
                        player.getInventory().addItem(item);
                        player.sendMessage(CC.translate(Language.PREFIX.getMessage() + "&a+ " + item.getItemMeta().getDisplayName()));
                        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
                    }
                }
            }));
        }
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cCranked&fPvP"));
        item.setItemMeta(meta);
        return item;
    }

    private ItemStack createExitItem() {
        return (new ItemBuilder(Material.FENCE_GATE, "&cExit Preview")).colorize().build();
    }

    private ItemStack createDeletedItem() {
        return (new ItemBuilder(Material.BARRIER, "&c&oItem Deleted")).colorize().build();
    }
}
