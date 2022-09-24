package net.crankedpvp.crankedmasks.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedmasks.CrankedMasks;
import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Collection;

public class MasksInventory {
    private final Gui masksInventory;

    public Gui getUI() {
        return this.masksInventory;
    }

    Collection<Mask> masks = CrankedMasks.getInstance().getMasksRegister().getMasks();

    public MasksInventory(Player player) {
        this.masksInventory = new Gui(6, "Cranked Masks");
        this.masksInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.masksInventory.getFiller().fillBorder(new GuiItem(createFillerItem()));
        this.masksInventory.updateItem(6, 5, new GuiItem(createExitItem(), event -> player.closeInventory()));
        this.masksInventory.updateItem(1, 5, new GuiItem(createInformationItem()));

        for(Mask mask : masks) {
            this.masksInventory.addItem(new GuiItem(mask.getItem(), event -> {
                if(player.hasPermission("cranked.admin")) player.getInventory().addItem(mask.getItem());
            }));
        }
    }

    private ItemStack createExitItem() {
        ItemStack item = new ItemStack(Material.BED);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cExit Masks menu"));
        item.setItemMeta(meta);
        return item;
    }

    private ItemStack createInformationItem() {
        return new ItemBuilder(Material.BOOK, "&a&lCranked Masks",
                "&7Masks are items which can be",
                "&7equipped to your helmet to",
                "&7give it special effects and a",
                "&7cool visual override.",
                "",
                "&7Each mask has it's own abilities",
                "&7and can stack with other masks in",
                "&7multi-masks. Which are simply",
                "&7multiple masks inside one item")
                .colorize().build();
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cCranked&fPvP"));
        item.setItemMeta(meta);
        return item;
    }
}
