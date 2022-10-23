package net.crankedpvp.envoys.inventory;

import dev.triumphteam.gui.components.GuiType;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.envoys.EnvoyPlugin;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;

public class EnvoyInventory {
    private final Gui envoyInventory;

    public Gui getUI() {
        return this.envoyInventory;
    }

    public EnvoyInventory() {
        this.envoyInventory = new Gui(GuiType.HOPPER, "Cranked Envoys");
        this.envoyInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.envoyInventory.setItem(1, new GuiItem(createInformationItem()));
        this.envoyInventory.setItem(3, new GuiItem(createPreviewLootItem(), event -> {
            event.getWhoClicked().closeInventory();
            LootPreviewInventory lootPreviewInventory = new LootPreviewInventory();
            lootPreviewInventory.getUI().open(event.getWhoClicked());
        }));
        //this.envoyInventory.setItem(Arrays.asList(0, 4), new GuiItem(createExitItem(), event -> event.getWhoClicked().closeInventory()));
        this.envoyInventory.setItem(Arrays.asList(2, 0, 4), new GuiItem(createFillerItem()));

    }

    private ItemStack createPreviewLootItem() {
        final ItemBuilder itemBuilder = new ItemBuilder(Material.CHEST, "&c&lEnvoy Loot");
        itemBuilder.setLore(Arrays.asList("&7Click to view the contents of",
                "&7the envoy event rewards"));
        return itemBuilder.colorize().build();

    }

    private ItemStack createInformationItem() {
        final ItemBuilder itemBuilder = new ItemBuilder(Material.PAPER, "&e&lEnvoy Information");
        String active = EnvoyPlugin.getInstance().getEnvoyManager().isActive() ? "&a&lACTIVE" : "&c&lINACTIVE";
        itemBuilder.setLore(Arrays.asList(
                "&7Envoys are &fpassive &7events where",
                "&7players roam the &cwarzone &7to find",
                "&7and destroy &fcrates&7, which are filled",
                "&7with &euseful &7loot to begin your",
                "&7journey.",
                "",
                "&7While searching for &eenvoy &7crates,",
                "&7it is possible for you to be attacked",
                "&7by &cenemy &7players who are also searching",
                "&7for &eenvoy &7crates. Be aware, and &agood &7luck.",
                "",
                "&7Envoys occur every &f25-35 minutes",
                "",
                "&fEnvoy Status: " + active));
        return itemBuilder.colorize().build();
    }

    private ItemStack createExitItem() {
        final ItemStack item = new ItemStack(Material.REDSTONE);
        final ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cExit envoy inventory"));
        item.setItemMeta(meta);
        return item;
    }

    private ItemStack createFillerItem() {
        final ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getWoolData());
        final ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cCranked&fPvP"));
        item.setItemMeta(meta);
        return item;
    }
}
