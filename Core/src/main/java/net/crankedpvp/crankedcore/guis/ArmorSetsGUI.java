package net.crankedpvp.crankedcore.guis;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;

@Getter
public class ArmorSetsGUI {
    private final Gui armorSetsGUI;
    private final Player player;

    public ArmorSetsGUI(Player player) {
        this.player = player;
        this.armorSetsGUI = new Gui(1, "Cranked Armor Sets");
        addSetToGui("agares", "&a&lAgares", "&7Click to view the &aagares &7set", Material.GRASS);
        addSetToGui("draco", "&c&lDraco", "&7Click to view the &cdraco &7set", Material.REDSTONE);

        this.armorSetsGUI.setDefaultClickAction(event -> event.setCancelled(true));

    }

    private void addSetToGui(String id, String name, String lore, Material material) {
        this.armorSetsGUI.addItem(new GuiItem(new ItemBuilder(material, name, lore).colorize().build(), event -> {
            this.player.closeInventory();
            ArmorSetViewGUI armorSetViewGUI = new ArmorSetViewGUI(id);
            armorSetViewGUI.getArmorSetsGUI().open(this.player);
        }));
    }

}