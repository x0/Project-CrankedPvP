package net.crankedpvp.conquests.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.conquests.ConquestsPlugin;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class ConquestInventory {

    @Getter
    private final ConquestsPlugin plugin;

    private final Gui conquestInventory;

    public Gui getUI() {
        return this.conquestInventory;
    }

    public ConquestInventory(ConquestsPlugin plugin) {
        this.plugin = plugin;
        this.conquestInventory = new Gui(3, "Cranked Conquests");
        this.conquestInventory.setDefaultClickAction(event -> event.setCancelled(true));

        ItemStack howToPlay = new ItemBuilder(Material.SIGN, "&b&lHow to Play?",
                "&fThis is a competitive event which will",
                "&fstart once per week, where factions compete",
                "&fto control, and destroy the core.",
                "",
                "&fThe objective is to destroy the core,",
                "&fhowever you can &c&lONLY &fbreak the",
                "&fcore if your faction is the only faction",
                "&finside of the capture zone which surrounds",
                "&fthe core.",
                "",
                "&fYour faction must work together to clear",
                "&fenemy players from the capture zone before",
                "&fyou can attempt to break the core."
        ).colorize().build();
        this.conquestInventory.setItem(2, 4, new GuiItem(getNewInfoItemStack()));
        this.conquestInventory.setItem(2, 6, new GuiItem(howToPlay));
    }

    private String getNextConquestTimeString() {
        long millis = this.plugin.getCalendar().getTimeInMillis();
        if(this.plugin.getCalendar().getTimeInMillis() - System.currentTimeMillis() < 0) {
            millis = millis + (604800 * 1000);
        }
        return this.plugin.getConquestManager().isActive() ? "Now" : TimeUtils.formatMillisecondsInFull(millis - System.currentTimeMillis());
    }

    private String getActiveString() {
        return this.plugin.getConquestManager().isActive() ? "&a&lACTIVE" : "&c&lINACTIVE";
    }


    public void updateInformationItem() {
        this.conquestInventory.updateItem(2, 4, new GuiItem(getNewInfoItemStack()));
    }

    public ItemStack getNewInfoItemStack() {
        return new ItemBuilder(Material.ENDER_PORTAL_FRAME, "&d&lConquests &7(Information)",
                "&fOne of the most competitive events in",
                "&fall of Cranked. Conquer all enemies",
                "&fand control the point!",
                "",
                "&dInformation:",
                " &f• No ender pearls in the region",
                " &f• Lose points upon death &7(/pvp top)",
                " &f• Located at &d/warp conquest",
                "",
                "&dRewards &7(Upon capture)",
                " &f• 5x Conquest Lootbags",
                " &f• $100 USD Store Giftcard",
                "",
                "&dRewards &7(Until next capture)",
                " &f• 2.25x Grinding EXP Multiplier",
                " &f• 1.25x Underworld EXP Multiplier",
                "",
                "&dConquest:",
                " &f• Event Status: " + this.getActiveString(),
                " &f• Next Event: &a" + this.getNextConquestTimeString(),
                " &f• Captured Last: &d" + this.getLastFactionWon()
        ).colorize().build();
    }

    private String getLastFactionWon() {
        return this.plugin.getConquestManager().getLastFactionWon() == null ? "None" : this.plugin.getConquestManager().getLastFactionWon().getTag();
    }

}
