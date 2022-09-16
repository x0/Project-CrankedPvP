package net.crankedpvp.crankedarmor.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.Collection;

public class ArmorSetsInventory {
    private final Gui armorSetsInventory;

    public Gui getUI() {
        return this.armorSetsInventory;
    }

    Collection<ArmorSet> armorSets = CrankedArmor.getInstance().getArmorSetRegister().getArmorSets();

    public ArmorSetsInventory(Player player) {
        this.armorSetsInventory = new Gui(2, "Armor Sets");
        this.armorSetsInventory.setDefaultClickAction(event -> event.setCancelled(true));

        for(ArmorSet armorSet : armorSets) {
            this.armorSetsInventory.addItem(new GuiItem(armorSet.getDisplayItem(), event -> {
                player.closeInventory();
                ArmorSetSubCategory armorSetSubCategory = new ArmorSetSubCategory(player, armorSet.getID());
                armorSetSubCategory.getUI().open(player);
                player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
            }));
        }
    }

}
