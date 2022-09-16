package net.crankedpvp.crankedcore.guis;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;

@Getter
public class ArmorSetViewGUI {
    private final Gui armorSetsGUI;

    public ArmorSetViewGUI(String armorSetID) {
        this.armorSetsGUI = new Gui(1, "Cranked Armor Sets");
        this.armorSetsGUI.setDefaultClickAction(event -> event.setCancelled(true));
        ArmorSet armorSet = CrankedArmor.getInstance().getArmorRegister().getSetFromID(armorSetID);
        armorSet.getSetItemsWithData().forEach(item -> this.armorSetsGUI.addItem(new GuiItem(item)))
    }

}