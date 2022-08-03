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

public class CurrentLootboxInventory {

    private CrankedLootboxes plugin;
    private final Gui currentLootboxInventory;

    public Gui getUI() {
        return this.currentLootboxInventory;
    }

    public CurrentLootboxInventory(Player player, CrankedLootboxes plugin) {
        this.plugin = plugin;
        this.currentLootboxInventory = new Gui(6, "Cranked Weekly Lootbox");
        this.currentLootboxInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.currentLootboxInventory.getFiller().fill(new GuiItem(createFillerItem()));
        ItemStack lootbox = this.plugin.getLootboxRegister().getWeeklyLootbox() == null ? this.plugin.getLootboxRegister().select(this.plugin.getLootboxRegister().getLootboxObjects()).createLootbox(1) : this.plugin.getLootboxRegister().getWeeklyLootbox().createLootbox(1);
        this.currentLootboxInventory.setItem(3, 5, new GuiItem(this.plugin.getLootboxRegister().getWeeklyLootbox().createLootbox(1)));
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("example"));
        item.setItemMeta(meta);
        return item;
    }

}
