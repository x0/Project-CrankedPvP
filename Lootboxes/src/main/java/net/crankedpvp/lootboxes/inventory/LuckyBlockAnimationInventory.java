package net.crankedpvp.lootboxes.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class LuckyBlockAnimationInventory {


    private CrankedLootboxes plugin;
    private final Gui luckyBlockInventory;

    public Gui getUI() {
        return this.luckyBlockInventory;
    }

    public LuckyBlockAnimationInventory(Player player, CrankedLootboxes plugin) {
        this.plugin = plugin;
        this.luckyBlockInventory = new Gui(6, "Lucky Block");
        this.luckyBlockInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.luckyBlockInventory.getFiller().fill(new GuiItem(createFillerItem()));
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("example"));
        item.setItemMeta(meta);
        return item;
    }

}
