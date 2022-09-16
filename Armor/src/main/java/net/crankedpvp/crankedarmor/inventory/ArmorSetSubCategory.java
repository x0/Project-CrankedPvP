package net.crankedpvp.crankedarmor.inventory;

import dev.triumphteam.gui.components.GuiType;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class ArmorSetSubCategory {
    private final Gui armorSetsInventory;

    public Gui getUI() {
        return this.armorSetsInventory;
    }

    public ArmorSetSubCategory(Player player, String setName) {
        this.armorSetsInventory = new Gui(1, "Armor Set: " + setName);
        this.armorSetsInventory.setDefaultClickAction(event -> event.setCancelled(true));
        ArmorSet armorSet = CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID(setName);
        armorSet.getSetItemsWithData().forEach(itemStack -> this.armorSetsInventory.addItem(new GuiItem(itemStack)));
        this.armorSetsInventory.setItem(8, new GuiItem(createBackButton(), event -> {
            player.closeInventory();
            ArmorSetsInventory armorSetsInventory = new ArmorSetsInventory(player);
            armorSetsInventory.getUI().open(player);
            player.playSound(player.getLocation(), Sound.BAT_TAKEOFF, 2.0F, 2.0F);
        }));
    }

    private ItemStack createBackButton() {
        return new ItemBuilder(Material.ARROW, "&c<-- Go Back").setGlowing().colorize().build();
    }
}
