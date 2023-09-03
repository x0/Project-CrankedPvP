package net.crankedpvp.pvptop.inventory;

import com.massivecraft.factions.Faction;
import com.massivecraft.factions.Factions;
import de.tr7zw.nbtapi.NBTItem;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.GuiUtil;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.pvptop.PvPTopPlugin;
import net.crankedpvp.pvptop.data.FactionData;
import net.crankedpvp.spawners.SpawnerPlugin;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.text.DecimalFormat;

public class PvPTopInventory {

    private static final DecimalFormat moneyFormat = new DecimalFormat("#,###");

    private final Gui pvpTopInventory;

    public Gui getUI() {
        return this.pvpTopInventory;
    }

    public PvPTopInventory(PvPTopPlugin plugin) {
        this.pvpTopInventory = new Gui(6, "PvP Top");
        this.pvpTopInventory.setDefaultClickAction(event -> event.setCancelled(true));

        this.pvpTopInventory.getFiller().fillBorder(GuiUtil.createFillerGuiItem());
        this.pvpTopInventory.getFiller().fillBetweenPoints(2, 2, 2, 8, GuiUtil.createFillerGuiItem());
        this.pvpTopInventory.getFiller().fillBetweenPoints(5, 2, 5, 8, GuiUtil.createFillerGuiItem());


        ItemStack info = new ItemBuilder(Material.BOOK, "&b&lTop Point Factions",
                "&fThe top factions amongst Cranked are",
                "&flisted below, sorted by &bFaction Points"
        ).colorize().build();

        ItemStack facPoints = new ItemBuilder(Material.SIGN, "&b&lFaction Points",
                "&bFaction Points &fdetermine the best",
                "&fpvp factions on Cranked"
        ).colorize().build();

        ItemStack questionMark = new ItemBuilder(Material.SKULL_ITEM, "&f&l???"
        ).colorize().build();

        this.pvpTopInventory.setItem(1, 5, new GuiItem(info));
        this.pvpTopInventory.setItem(6, 4, new GuiItem(facPoints));
        this.pvpTopInventory.setItem(6, 6, new GuiItem(questionMark));


        int count = 1;
        for(FactionData value : plugin.getUpdateLeaderboardTask().getSortedFactionData()) {
            this.pvpTopInventory.addItem(new GuiItem(this.buildItemOfFactionData(value, count)));
            count++;
            if(count == 15) return;
        }
    }

    private ItemStack buildItemOfFactionData(FactionData value, int count) {
        Faction faction = Factions.getInstance().getFactionById(value.getKey());
        if(faction == null) {
            PvPTopPlugin.getInstance().getPvpTopManager().removeFromCache(value);
            return new ItemStack(Material.SKULL_ITEM);
        }
        net.crankedpvp.spawners.data.ftop.FactionData factionData = SpawnerPlugin.getInstance().getFactionsTopManager().getFactionData(faction);
        if(factionData == null) return new ItemBuilder(getSkull(faction.getLeader().getName())).setName("&3" + faction.getTag() + " &7(Points #" + count + ")").colorize().build();
        ItemBuilder itemBuilder = new ItemBuilder(getSkull(faction.getLeader().getName()))
                .setName("&3" + faction.getTag() + " &7(Points #" + count + ")")
                .setLore(
                        "",
                        "&b&lInformation",
                        " &f• Leader: &3" + faction.getLeader().getName(),
                        " &f• Richest Member: &3" + factionData.getRichestPlayer(),
                        "",
                        "&b&lStatistics",
                        " &f• Faction Points: &3" + moneyFormat.format(value.getPoints()),
                        " &f• Spawner Value: &3$" + moneyFormat.format(factionData.getSpawnerValue()),
                        " &f• Spawner Count: &3" + moneyFormat.format(factionData.getSpawnerCount())
                );

        return itemBuilder.colorize().build();
    }

    private ItemStack getSkull(String playerName) {
        ItemStack playerSkull = new ItemStack(Material.SKULL_ITEM, 1, (short) 3);
        NBTItem nbtItem = new NBTItem(playerSkull);
        nbtItem.setString("SkullOwner", playerName);
        return nbtItem.getItem();
    }

}
