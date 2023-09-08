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
                "&fThis is a competitive event where",
                "&fplayers all meet at &c/warp koth &fin",
                "&fattempt to control the point.",
                "",
                "&fThe objective is to take control of",
                "&fthe capture zone for the required amount",
                "&fof time. However, there are extra rules",
                "&fat the /warp koth.",
                "",
                "&fFor example, you will only get one life.",
                "&fIf you die at /warp koth, you cannot return",
                "&fto the warp until the next /warp koth starts.",
                "&fHowever, if you die, you will not lose any items."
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
        this.warpKothItemstack = new ItemBuilder(Material.ENDER_PORTAL_FRAME, "&5&lWarp Koth &7(Information)",
                "&fThis is a KOTH that runs in an alternate",
                "&fworld. Keep inventory is enabled, but if",
                "&fyou die, you cannot return until the next koth",
                "",
                "&5Information:",
                " &f• Located at &5/warp koth",
                " &f• Limited to &51 Life",
                " &f• Keep Inventory Enabled",
                "",
                "&5Rewards &7(Upon capture)",
                " &f• 1x Warp Koth Lootbag",
                " &f• Gain &5+" + FactionData.Points.WARP_KOTH_CAPTURE.getPoints() + " &fFaction Points",
                "",
                "&5Warp Koth:",
                " &f• Event Status: " + this.getActiveString(),
                " &f• Next Event: &a" + this.getNextWarpKothString(),
                " &f• Captured Last: &5" + this.getLastFactionWon()
        ).colorize().build();
    }

    private String getLastFactionWon() {
        return (this.plugin.getWarpKothManager().getLastFactionCaptured() == null || !this.plugin.getWarpKothManager().getLastFactionCaptured().isNormal()) ? "None" : this.plugin.getWarpKothManager().getLastFactionCaptured().getTag();
    }

}
