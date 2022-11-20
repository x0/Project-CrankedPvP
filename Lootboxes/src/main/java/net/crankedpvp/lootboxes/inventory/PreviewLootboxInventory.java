package net.crankedpvp.lootboxes.inventory;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.GuiUtil;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import net.crankedpvp.lootboxes.language.Language;
import net.crankedpvp.lootboxes.struct.Reward;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class PreviewLootboxInventory {
    private final PaginatedGui previewInventory;

    public PaginatedGui getUI() {
        return this.previewInventory;
    }

    public PreviewLootboxInventory(Player player, String name, CrankedLootboxes plugin) {
        this.previewInventory = new PaginatedGui(6, 28, "Cranked Preview Lootbox");
        this.previewInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.previewInventory.getFiller().fillBorder(new GuiItem(GuiUtil.createFillerItem()));
        ItemBuilder info = new ItemBuilder(Material.BOOK_AND_QUILL, "&aPreview Loot");
        if (player.hasPermission("cranked.admin")) {
            info.addLoreLine("&7Left-Click to add reward to your inventory");
            info.addLoreLine("&7Right-Click to remove a reward");
        }
        this.previewInventory.setItem(1, 5, new GuiItem(info.colorize().build()));
        this.previewInventory.setItem(1, 1, new GuiItem(GuiUtil.createExitItem(), event -> player.closeInventory()));
        this.previewInventory.setItem(1, 9, new GuiItem(GuiUtil.createExitItem(), event -> player.closeInventory()));
        this.previewInventory.setItem(6, 1, new GuiItem(GuiUtil.createPreviousItem(), event -> {
            this.previewInventory.previous();
            event.setCancelled(true);
        }));
        this.previewInventory.setItem(6, 9, new GuiItem(GuiUtil.createNextItem(), event -> {
            this.previewInventory.next();
            event.setCancelled(true);
        }));
        for (Reward reward : plugin.getLootboxRegister().getLootbox(name).getRewards()) {
            ItemStack item = reward.getItemStack();
            this.previewInventory.addItem(new GuiItem(item, event -> {
                if (player.hasPermission("cranked.admin")) {
                    if (event.isShiftClick() && event.isRightClick()) {
                        plugin.getLootboxManager().removeItemFromLootbox(player, item, name);
                        ItemStack itemStack = item.clone();
                        itemStack.setType(Material.BARRIER);
                        this.previewInventory.updateItem(event.getSlot(), new GuiItem(itemStack));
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

}
