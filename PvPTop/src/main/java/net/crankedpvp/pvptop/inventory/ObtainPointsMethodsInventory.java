package net.crankedpvp.pvptop.inventory;

import com.massivecraft.factions.Faction;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.GuiUtil;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.pvptop.PvPTopPlugin;
import net.crankedpvp.pvptop.data.FactionData;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.text.DecimalFormat;

public class ObtainPointsMethodsInventory {

    private static final DecimalFormat moneyFormat = new DecimalFormat("#,###");

    private final Gui obtainPointsMethodInventory;

    public Gui getUI() {
        return this.obtainPointsMethodInventory;
    }

    public ObtainPointsMethodsInventory() {
        this.obtainPointsMethodInventory = new Gui(3, "Obtain Points Methods");
        this.obtainPointsMethodInventory.setDefaultClickAction(event -> event.setCancelled(true));

        this.obtainPointsMethodInventory.getFiller().fillBorder(GuiUtil.createFillerGuiItem());

        this.obtainPointsMethodInventory.addItem(new GuiItem(this.buildKillsItemStack()));
        this.obtainPointsMethodInventory.addItem(new GuiItem(this.buildDeathsItemStack()));
        this.obtainPointsMethodInventory.addItem(new GuiItem(this.buildDeadmansChestCapturedItemStack()));
        this.obtainPointsMethodInventory.addItem(new GuiItem(this.buildKothsCapturedItemStack()));
    }


    private ItemStack buildKillsItemStack() {
        return new ItemBuilder(Material.GOLD_SWORD, "&aPlayer Kills",
                "&f+" + FactionData.KILL_POINTS + " &bFaction Point"
        ).colorize().build();
    }

    private ItemStack buildKothsCapturedItemStack() {
        return new ItemBuilder(Material.WOOL, 1, DyeColor.RED.getWoolData(), "&aKOTH Capture",
                "&f+" + FactionData.KOTH_CAPTURE_POINTS + " &bFaction Points"
        ).colorize().build();
    }

    private ItemStack buildDeadmansChestCapturedItemStack() {
        return new ItemBuilder(Material.ENDER_CHEST, "&aDead Mans Chest Capture",
                "&f+" + FactionData.DEADMANS_CHEST_POINTS + " &bFaction Points").colorize().build();
    }

    private ItemStack buildDeathsItemStack() {
        return new ItemBuilder(Material.INK_SACK, 1, DyeColor.RED.getDyeData(), "&cPlayer Deaths",
                "&f-" + FactionData.DEATH_POINTS + " &bFaction Point"
        ).colorize().build();
    }
}
