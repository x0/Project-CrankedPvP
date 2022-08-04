package com.massivecraft.factions.gui;


import com.massivecraft.factions.Faction;
import com.massivecraft.factions.FactionsPlugin;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.metadata.FixedMetadataValue;

public class FDisbandConfirmGUI {
    private Faction faction;
    private final PaginatedGui confirmGUI;

    public FDisbandConfirmGUI(Player player, Faction faction) {
        this.confirmGUI = new PaginatedGui(1, 9, "Faction Disband Confirm Menu");
        this.faction = faction;


        ItemStack confirm = new ItemBuilder(Material.getMaterial("STAINED_GLASS_PANE"), 1, (short) DyeColor.LIME.getWoolData()).setName(CC.GreenB + "Confirm").addLore(CC.Gray + "Confirm disbanding of " + CC.GreenB + this.faction.getTag() + CC.Gray + "!").build();
        ItemStack cancel = new ItemBuilder(Material.getMaterial("STAINED_GLASS_PANE"), CC.RedB + "Cancel", CC.Gray + "Click to cancel faction disband.").setColor(DyeColor.RED).build();

        this.confirmGUI.setItem(3, new GuiItem(confirm,event -> {
            player.closeInventory();
            player.setMetadata("disband_confirm", new FixedMetadataValue(FactionsPlugin.getInstance(), System.currentTimeMillis()));
            player.performCommand("f disband");
        }));
        this.confirmGUI.setItem(5, new GuiItem(cancel,event -> {
            player.closeInventory();
            player.sendMessage(CC.RedB + "(!) " + CC.Red + "Disband cancelled.");
        }));

    }

    public PaginatedGui getConfirmGUI() {
        return confirmGUI;
    }
}


