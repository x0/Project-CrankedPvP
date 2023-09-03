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

public class WarpKothInventory {

    @Getter
    private ItemStack warpKothItemstack;

    @Getter
    private final EventsPlugin plugin;

    private final Gui warpKothInventory;

    public Gui getUI() {
        return this.warpKothInventory;
    }

    public WarpKothInventory(EventsPlugin plugin) {
        this.plugin = plugin;
        this.warpKothInventory = new Gui(3, "Warp Koth");
        this.warpKothInventory.setDefaultClickAction(event -> event.setCancelled(true));

        this.buildWarpKothItem();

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
        this.warpKothInventory.setItem(2, 5, new GuiItem(this.getWarpKothItemstack()));
        this.warpKothInventory.setItem(2, 3, new GuiItem(howToPlay));
        this.warpKothInventory.setItem(2, 7, new GuiItem(viewAllEvents, event -> {
            event.getWhoClicked().closeInventory();
            if(event.getWhoClicked() instanceof Player) {
                ((Player)event.getWhoClicked()).performCommand("events");
            }
        }));
    }

    private String getNextWarpKothString() {
        return this.plugin.getWarpKothManager().isActive() ? "Now" : TimeUtils.formatMillisecondsInFull(this.plugin.getTimeUntilNextWarpKoth());
    }

    private String getActiveString() {
        return this.plugin.getWarpKothManager().isActive() ? "&a&lACTIVE" : "&c&lINACTIVE";
    }


    public void updateInformationItem() {
        this.buildWarpKothItem();
        this.warpKothInventory.updateItem(2, 5, new GuiItem(this.getWarpKothItemstack()));
    }

    public void buildWarpKothItem() {
        this.warpKothItemstack = new ItemBuilder(Material.ENDER_PORTAL_FRAME, "&c&lWarp Koth &7(Information)",
                "&fCapture a zone for a certain amount of",
                "&ftime without leaving the zone to become",
                "&fthe King of the Hill with your team.",
                "",
                "&cInformation:",
                " &f• Located at &c/warp koth",
                " &f• Limited to &c1 Life",
                " &f• Keep Inventory Enabled",
                "",
                "&cRewards &7(Upon capture)",
                " &f• 3x Koth Lootbags",
                " &f• Gain &c+" + FactionData.Points.WARP_KOTH_CAPTURE + " &fFaction Points",
                "",
                "&cWarp Koth:",
                " &f• Event Status: " + this.getActiveString(),
                " &f• Next Event: &a" + this.getNextWarpKothString(),
                " &f• Captured Last: &c" + this.getLastFactionWon()
        ).colorize().build();
    }

    private String getLastFactionWon() {
        return (this.plugin.getWarpKothManager().getLastFactionCaptured() == null || !this.plugin.getWarpKothManager().getLastFactionCaptured().isNormal()) ? "None" : this.plugin.getWarpKothManager().getLastFactionCaptured().getTag();
    }

}
