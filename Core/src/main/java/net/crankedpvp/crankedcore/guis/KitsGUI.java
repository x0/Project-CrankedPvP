package net.crankedpvp.crankedcore.guis;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class KitsGUI {
    @Getter
    private Gui gui;
    public KitsGUI(Player player) {
        this.gui = new Gui(1, "CrankedPvP Kits");
        this.gui.setDefaultClickAction(event -> event.setCancelled(true));
    }

    public GuiItem getFillterItem() {
        return new GuiItem(new ItemBuilder(Material.STAINED_GLASS_PANE, 1, (byte)7, "&7 ").colorize().build());
    }
}
