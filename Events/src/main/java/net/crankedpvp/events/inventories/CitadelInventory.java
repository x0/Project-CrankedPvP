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

public class CitadelInventory {

    @Getter
    private ItemStack citadelItemStack;

    @Getter
    private final EventsPlugin plugin;

    private final Gui citadelInventory;

    public Gui getUI() {
        return this.citadelInventory;
    }

    public CitadelInventory(EventsPlugin plugin) {
        this.plugin = plugin;
        this.citadelInventory = new Gui(3, "Citadel");
        this.citadelInventory.setDefaultClickAction(event -> event.setCancelled(true));

        this.buildCitadelItem();

        ItemStack howToPlay = new ItemBuilder(Material.SIGN, "&b&lHow to Play?",
                "&fThis is a competitive event which will",
                "&fstart twice per day, where factions compete",
                "&fto control, and destroy the chest",
                "",
                "&fThe objective is to destroy the chest,",
                "&fhowever you can &c&lONLY &fbreak the",
                "&fchest if your faction is the only faction",
                "&finside of the capture zone which surrounds",
                "&fthe dead mans chest.",
                "",
                "&fYour faction must work together to clear",
                "&fenemy players from the capture zone before",
                "&fyou can attempt to break the chest."
        ).colorize().build();


        ItemStack viewAllEvents = new ItemBuilder(Material.ARROW, "&d&lAll Events",
                "&fClick here to view all of the",
                "&fevents currently active on Cranked"
        ).colorize().build();
        this.citadelInventory.setItem(2, 5, new GuiItem(this.getCitadelItemStack()));
        this.citadelInventory.setItem(2, 3, new GuiItem(howToPlay));
        this.citadelInventory.setItem(2, 7, new GuiItem(viewAllEvents, event -> {
            event.getWhoClicked().closeInventory();
            if(event.getWhoClicked() instanceof Player) {
                ((Player)event.getWhoClicked()).performCommand("events");
            }
        }));
    }

    private String getNextCitadelString() {
        return this.plugin.getCitadelManager().isActive() ? "Now" : TimeUtils.formatMillisecondsInFull(this.plugin.getTimeUntilNextCitadel());
    }

    private String getActiveString() {
        return this.plugin.getCitadelManager().isActive() ? "&a&lACTIVE" : "&c&lINACTIVE";
    }


    public void updateInformationItem() {
        this.buildCitadelItem();
        this.citadelInventory.updateItem(2, 5, new GuiItem(this.getCitadelItemStack()));
    }

    public void buildCitadelItem() {
        this.citadelItemStack = new ItemBuilder(Material.BEACON, "&e&lCitadel &7(Information)",
                "&fOne of the most competitive events on",
                "&fCranked. Similar to a KOTH, team up with",
                "&fyour faction to take control of the capture",
                "&fzone located at /warp citadel.",
                "",
                "&eInformation:",
                " &f• Located at &e/warp citadel",
                " &f• Capture Time is &e10 Minutes",
                " &f• Ender Pearls are &cdisabled &fat this event",
                " &f• Enchants are &cdisabled &fat this event",
                " &f• Masks are &cdisabled &fat this event",
                " &f• Pets are &cdisabled &fat this event",
                " &f• Star Items are &cdisabled &fat this event",
                " &f• Armor Sets are &cdisabled &fat this event",
                " &f• Bard Sets are &aenabled &fat this event",
                "",
                "&eRewards &7(Upon capture)",
                " &f• 5x Citadel Lootbags",
                " &f• Gain &e+" + FactionData.Points.CITADEL_CAPTURE.getPoints() + " &fFaction Points",
                "",
                "&eRewards &7(Until next capture)",
                " &f• Grinding EXP Multiplier &7(2.25x)",
                " &f• Underworld EXP Multiplier &7(1.25x)",
                " &f• Underworld Chest Loot Multiplier &7(1.25x)",
                "",
                "&eCitadel:",
                " &f• Event Status: " + this.getActiveString(),
                " &f• Next Event: &a" + this.getNextCitadelString(),
                " &f• Captured Last: &d" + this.getLastFactionWon()
        ).colorize().build();
    }

    private String getLastFactionWon() {
        return (this.plugin.getCitadelManager().getLastFactionCaptured() == null || !this.plugin.getCitadelManager().getLastFactionCaptured().isNormal()) ? "None" : this.plugin.getCitadelManager().getLastFactionCaptured().getTag();
    }

}
