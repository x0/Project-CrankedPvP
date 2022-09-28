package net.crankedpvp.envoys.inventory;

import dev.triumphteam.gui.components.GuiType;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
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
        this.envoyInventory.setItem(2, new GuiItem(createInformationItem()));
        this.envoyInventory.setItem(Arrays.asList(0, 4), new GuiItem(createExitItem(), event -> event.getWhoClicked().closeInventory()));
        this.envoyInventory.setItem(Arrays.asList(1, 3), new GuiItem(createFillerItem()));

    }

    private ItemStack createInformationItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.PAPER, "&e&lEnvoy Information");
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
                "&7for &eenvoy &7crates. Be aware, and &agood &7luck."));
        return itemBuilder.colorize().build();
    }

    private ItemStack createExitItem() {
        ItemStack item = new ItemStack(Material.FENCE_GATE);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cExit envoy inventory"));
        item.setItemMeta(meta);
        return item;
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getWoolData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cCranked&fPvP"));
        item.setItemMeta(meta);
        return item;
    }
}
