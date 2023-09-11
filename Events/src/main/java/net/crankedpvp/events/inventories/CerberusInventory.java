package net.crankedpvp.events.inventories;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.events.EventsPlugin;
import net.crankedpvp.pvptop.data.FactionData;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class CerberusInventory {


    @Getter
    private ItemStack cerberusItemStack;

    @Getter
    private final EventsPlugin plugin;

    private final Gui cerberusInventory;

    public Gui getUI() {
        return this.cerberusInventory;
    }

    public CerberusInventory(EventsPlugin plugin) {
        this.plugin = plugin;
        this.cerberusInventory = new Gui(3, "Cerberus");
        this.cerberusInventory.setDefaultClickAction(event -> event.setCancelled(true));

        this.buildCerberusItem();

        ItemStack howToPlay = new ItemBuilder(Material.SIGN, "&b&lHow to Play?",
                ""
        ).colorize().build();


        ItemStack viewAllEvents = new ItemBuilder(Material.ARROW, "&d&lAll Events",
                "&fClick here to view all of the",
                "&fevents currently active on Cranked"
        ).colorize().build();
        this.cerberusInventory.setItem(2, 5, new GuiItem(this.getCerberusItemStack()));
        this.cerberusInventory.setItem(2, 3, new GuiItem(howToPlay));
        this.cerberusInventory.setItem(2, 7, new GuiItem(viewAllEvents, event -> {
            event.getWhoClicked().closeInventory();
            if(event.getWhoClicked() instanceof Player) {
                ((Player)event.getWhoClicked()).performCommand("events");
            }
        }));
    }

    private String getNextCerberusString() {
        return this.plugin.getCerberusManager().isActive() ? "Now" : TimeUtils.formatMillisecondsInFull(this.plugin.getTimeUntilNextCerberus());
    }

    private String getActiveString() {
        return this.plugin.getCerberusManager().isActive() ? "&a&lACTIVE" : "&c&lINACTIVE";
    }


    public void updateInformationItem() {
        this.buildCerberusItem();
        this.cerberusInventory.updateItem(2, 5, new GuiItem(this.getCerberusItemStack()));
    }

    public void buildCerberusItem() {
        this.cerberusItemStack = new ItemBuilder(Material.MONSTER_EGG, "&6&lCerberus &7(Information)",
                "&fThe Cerberus is the most challenging",
                "&fboss on Cranked. Group up with your",
                "&ffaction to take it on. It is difficult!",
                "",
                "&6Information:",
                " &f• Located in the &6Warzone",
                " &f• Cerberus has &61,000 HP",
                "",
                "&6Rewards &7(Upon capture)",
                " &f• 3x Cerberus Lootbags",
                " &f• Gain &6+" + FactionData.Points.CERBERUS_KILLED.getPoints() + " &fFaction Points",
                "",
                "&6Cerberus:",
                " &f• Event Status: " + this.getActiveString(),
                " &f• Next Event: &a" + this.getNextCerberusString(),
                " &f• Killed Last: &6" + this.getLastFactionWon()
        ).colorize().build();
    }

    private String getLastFactionWon() {
        return (this.plugin.getCerberusManager().getLastFactionCaptured() == null || !this.plugin.getCerberusManager().getLastFactionCaptured().isNormal()) ? "None" : this.plugin.getCerberusManager().getLastFactionCaptured().getTag();
    }

}
