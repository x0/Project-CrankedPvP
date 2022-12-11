package net.crankedpvp.help.inventory;

import dev.triumphteam.gui.components.GuiType;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

public class HelpInventory {

    private Player player;

    @Getter
    private final Gui helpMenuInventory;

    public HelpInventory(Player player) {
        this.player = player;
        this.helpMenuInventory = new Gui(GuiType.HOPPER, "CrankedPvP Help Menu");
        this.helpMenuInventory.setDefaultClickAction(event -> event.setCancelled(true));
        setupInformationItem();
        setupPvPHelpItem();
        setupFactionsHelpItem();

    }

    private void setupPvPHelpItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.DIAMOND_SWORD, "&c&lPvP Help",
                "&7This menu will show you the pvp",
                "&7related features on this server",
                "",
                "&7PvP related features include, but",
                "&7are not limited to: enchants, armor",
                "&7sets, pets, bosses, masks",
                "",
                "&a&l(!) &f&nClick&r &fto view pvp help"
        );
        this.helpMenuInventory.setItem(2, new GuiItem(itemBuilder.colorize().build(), event -> {
            this.player.closeInventory();
            PvPHelpInventory pvPHelpInventory = new PvPHelpInventory(this.player);
            pvPHelpInventory.getPvpHelpMenu().open(this.player);
            this.player.playSound(this.player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
        }));
    }

    private void setupFactionsHelpItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.DIAMOND_SWORD, "&a&lFactions Help",
                "&7This menu will show you the factions",
                "&7related features on this server",
                "",
                "&7Faction related features include, but",
                "&7are not limited to: shields, spawners",
                "&7bases, grace period, logs and upgrades",
                "",
                "&a&l(!) &f&nClick&r &fto view factions help"
        );
        this.helpMenuInventory.setItem(1, new GuiItem(itemBuilder.colorize().build(), event -> {
            this.player.closeInventory();
            FactionsHelpInventory factionsHelpInventory = new FactionsHelpInventory(this.player);
            factionsHelpInventory.getFactionsHelpInventory().open(this.player);
            this.player.playSound(this.player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
        }));
    }

    private void setupUnderworldHelpItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.EYE_OF_ENDER, "&c&lUnderworld Help",
                "&7This menu will show you the underworld",
                "&7related features on this server",
                "",
                "&7The underworld is a ",
                "",
                "&a&l(!) &f&nClick&r &fto view factions help"
        );
        this.helpMenuInventory.setItem(1, new GuiItem(itemBuilder.colorize().build(), event -> {
            this.player.closeInventory();
            FactionsHelpInventory factionsHelpInventory = new FactionsHelpInventory(this.player);
            factionsHelpInventory.getFactionsHelpInventory().open(this.player);
            this.player.playSound(this.player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
        }));
    }

    private void setupInformationItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.BOOK, "&b&lHelp Menu",
                "&7This inventory will guide you through",
                "&7all of the features on the server",
                "",
                "&7If you get stuck, or this menu does",
                "&7not give a sufficient amount of",
                "&7information, feel free to open a",
                "&7support ticket in the cranked discord",
                "",
                "&fDiscord: &7discord.gg/crankedpvp");
        this.helpMenuInventory.setItem(0, new GuiItem(itemBuilder.colorize().build()));
    }
}
