package net.crankedpvp.help.inventory;

import dev.triumphteam.gui.components.GuiType;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.help.HelpPlugin;
import org.bukkit.Material;
import org.bukkit.Sound;

public class HelpInventory {

    @Getter
    private final Gui helpMenuInventory;

    public HelpInventory() {
        this.helpMenuInventory = new Gui(GuiType.HOPPER, "CrankedPvP Help Menu");
        this.helpMenuInventory.setDefaultClickAction(event -> event.setCancelled(true));
        setupInformationItem();
        setupPvPHelpItem();
        setupFactionsHelpItem();
        setupUnderworldHelpItem();
        setupStartingHelpItem();

    }

    private void setupStartingHelpItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.PAPER, "&a&lGetting Started",
                "&7This menu will show you the basics",
                "&7of the features on the server",
                "",
                "&a&l(!) &f&nClick&r &fto get started"
        );
        this.helpMenuInventory.setItem(1, new GuiItem(itemBuilder.colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            StartHelpInventory startHelpInventory = HelpPlugin.getInstance().getInventoryManager().getStartHelpInventory();
            startHelpInventory.getStartingHelpInventory().open(event.getWhoClicked());
            SoundUtils.playSoundIfPlayer(event.getWhoClicked(), Sound.CHEST_OPEN);
        }));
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
        this.helpMenuInventory.setItem(3, new GuiItem(itemBuilder.colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            PvPHelpInventory pvPHelpInventory = HelpPlugin.getInstance().getInventoryManager().getPvPHelpInventory();
            pvPHelpInventory.getPvpHelpMenu().open(event.getWhoClicked());
            SoundUtils.playSoundIfPlayer(event.getWhoClicked(), Sound.CHEST_OPEN);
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
        this.helpMenuInventory.setItem(2, new GuiItem(itemBuilder.colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            FactionsHelpInventory factionsHelpInventory = HelpPlugin.getInstance().getInventoryManager().getFactionsHelpInventory();
            factionsHelpInventory.getFactionsHelpInventory().open(event.getWhoClicked());
            SoundUtils.playSoundIfPlayer(event.getWhoClicked(), Sound.CHEST_OPEN);
        }));
    }

    private void setupUnderworldHelpItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.EYE_OF_ENDER, "&c&lUnderworld Help",
                "&7This menu will show you the underworld",
                "&7related features on this server",
                "",
                "&7The underworld is a PvE zone where",
                "&7players fight mobs & collect rewards",
                "&7scaling up based on their underworld tier",
                "",
                "&7The higher underworld tier you are, the",
                "&7better the rewards you will receive from",
                "&7both underworld mobs and underworld chests",
                "",
                "&a&l(!) &f&nClick&r &fto view underworld help"
        );
        this.helpMenuInventory.setItem(4, new GuiItem(itemBuilder.colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            SoundUtils.playSoundIfPlayer(event.getWhoClicked(), Sound.CHEST_OPEN);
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
