package net.crankedpvp.crankedcore.guis;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedenchants.inventories.GkitsUI;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class KitsGUI {

    private final Player player;

    @Getter
    private final Gui gui;

    public KitsGUI(Player player) {
        this.player = player;
        this.gui = new Gui(1, "Cranked Kits");
        this.gui.setDefaultClickAction(event -> event.setCancelled(true));
        setupMainKitsItem();
        setupGodlyKitsItem();
    }

    private void setupGodlyKitsItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.CHEST, "&b&lDefault Kits",
                "&7Click to view the default",
                "&7kits on cranked");
        this.gui.setItem(1, 3, new GuiItem(itemBuilder.colorize().build(), event -> {
            this.player.closeInventory();
            GkitsUI gkitsUI = new GkitsUI(this.player);
            gkitsUI.getGkitsUI().open(this.player);
        }));
    }

    private void setupMainKitsItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.CHEST, "&c&lGodly Kits",
                "&7Click to view the default",
                "&7kits on cranked");
        this.gui.setItem(1, 7, new GuiItem(itemBuilder.colorize().build(), event -> {
            this.player.closeInventory();
            GkitsUI gkitsUI = new GkitsUI(this.player);
            gkitsUI.getGkitsUI().open(this.player);
        }));
    }
}
