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

public class FactionPointsBreakdownInventory {

    private static final DecimalFormat moneyFormat = new DecimalFormat("#,###");

    private final Faction faction;
    private final FactionData factionData;


    private final Gui pointsBreakdownInventory;

    public Gui getUI() {
        return this.pointsBreakdownInventory;
    }

    public FactionPointsBreakdownInventory(Faction faction) {
        this.faction = faction;
        this.factionData = PvPTopPlugin.getInstance().getPvpTopManager().getOrCreate(faction);
        this.pointsBreakdownInventory = new Gui(3, faction.getTag() + " Points Breakdown");
        this.pointsBreakdownInventory.setDefaultClickAction(event -> event.setCancelled(true));

        this.pointsBreakdownInventory.getFiller().fillBorder(GuiUtil.createFillerGuiItem());

        ItemStack info = new ItemBuilder(Material.BOOK, "&f" + faction.getTag())
                .setLore(
                        "",
                        "&b&lInformation",
                        " &f• Leader: &3" + faction.getLeader().getName(),
                        "",
                        "&b&lStatistics",
                        " &f• Faction Points: &3" + moneyFormat.format(factionData.calculateAllPoints())
                )
        .colorize().build();

        this.pointsBreakdownInventory.setItem(1, 5, new GuiItem(info));

        this.pointsBreakdownInventory.addItem(new GuiItem(this.buildKillsItemStack()));
        this.pointsBreakdownInventory.addItem(new GuiItem(this.buildDeathsItemStack()));
        this.pointsBreakdownInventory.addItem(new GuiItem(this.buildDeadmansChestCapturedItemStack()));
        this.pointsBreakdownInventory.addItem(new GuiItem(this.buildKothsCapturedItemStack()));
    }


    private ItemStack buildKillsItemStack() {
        return new ItemBuilder(Material.GOLD_SWORD, "&aPlayer Kills",
                "&f+" + FactionData.KILL_POINTS + " &bFaction Point",
                "",
                " &f• Total: &e" + this.factionData.getKills(),
                " &f• Points Gained: &8(&a+" + (this.factionData.getKills() * FactionData.KILL_POINTS) + "&8)"
        ).colorize().build();
    }

    private ItemStack buildKothsCapturedItemStack() {
        return new ItemBuilder(Material.WOOL, 1, DyeColor.RED.getWoolData(), "&aKOTH Capture",
                "&f+" + FactionData.KOTH_CAPTURE_POINTS + " &bFaction Points",
                "",
                " &f• Total: &e" + this.factionData.getKothsCaptured(),
                " &f• Points Gained: &8(&a+" + (this.factionData.getKothsCaptured() * FactionData.KOTH_CAPTURE_POINTS) + "&8)"
        ).colorize().build();
    }

    private ItemStack buildDeadmansChestCapturedItemStack() {
        return new ItemBuilder(Material.ENDER_CHEST, "&aDead Mans Chest Capture",
                "&f+" + FactionData.DEADMANS_CHEST_POINTS + " &bFaction Points",
                "",
                " &f• Total: &e" + this.factionData.getDeadmansChestCaptured(),
                " &f• Points Gained: &8(&a+" + (this.factionData.getDeadmansChestCaptured() * FactionData.DEADMANS_CHEST_POINTS) + "&8)"
        ).colorize().build();
    }

    private ItemStack buildDeathsItemStack() {
        return new ItemBuilder(Material.INK_SACK, 1, DyeColor.RED.getDyeData(), "&cPlayer Deaths",
                "&f-" + FactionData.DEATH_POINTS + " &bFaction Point",
                "",
                " &f• Total: &e" + this.factionData.getDeaths(),
                " &f• Points Gained: &8(&c-" + (this.factionData.getDeaths() * FactionData.DEATH_POINTS) + "&8)"
        ).colorize().build();
    }
}
