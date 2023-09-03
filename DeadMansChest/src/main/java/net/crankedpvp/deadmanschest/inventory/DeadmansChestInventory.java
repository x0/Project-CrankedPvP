package net.crankedpvp.deadmanschest.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.deadmanschest.DeadmansChestPlugin;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class DeadmansChestInventory {

    @Getter
    private final DeadmansChestPlugin plugin;

    private final Gui deadMansChestInventory;

    public Gui getUI() {
        return this.deadMansChestInventory;
    }

    public DeadmansChestInventory(DeadmansChestPlugin plugin) {
        this.plugin = plugin;
        this.deadMansChestInventory = new Gui(3, "Dead Mans Chest");
        this.deadMansChestInventory.setDefaultClickAction(event -> event.setCancelled(true));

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
        this.deadMansChestInventory.setItem(2, 4, new GuiItem(getNewInfoItemStack()));
        this.deadMansChestInventory.setItem(2, 6, new GuiItem(howToPlay));
    }

    private String getNextChestTimeString() {
        long millis = this.plugin.getDeadmansChestManager().getNextDeadMansChest();
        /*
        if(this.plugin.getCalendar().getTimeInMillis() - System.currentTimeMillis() < 0) {
            millis = millis + (604800 * 1000);
        }
         */
        //return this.plugin.getDeadmansChestManager().isActive() ? "Now" : TimeUtils.formatMillisecondsInFull(millis - System.currentTimeMillis());
        return this.plugin.getDeadmansChestManager().isActive() ? "Now" : TimeUtils.formatMillisecondsInFull(this.plugin.getTimeUntilNextChest());
    }

    private String getActiveString() {
        return this.plugin.getDeadmansChestManager().isActive() ? "&a&lACTIVE" : "&c&lINACTIVE";
    }


    public void updateInformationItem() {
        this.deadMansChestInventory.updateItem(2, 4, new GuiItem(getNewInfoItemStack()));
    }

    public ItemStack getNewInfoItemStack() {
        return new ItemBuilder(Material.ENDER_CHEST, "&d&lDead Mans Chest &7(Information)",
                "&fA competitive event on Cranked. Conquer",
                "&fall enemies and destroy the chest",
                "",
                "&dInformation:",
                " &f• Located at &d/warp nether",
                " &f• Chest has 150 Health Points",
                " &f• Chest health is unique per faction",
                " &f• Gain +50 Faction Points &7(Capture)",
                "",
                "&dRewards &7(Upon capture)",
                " &f• 3x Dead Mans Chest Lootbags",
                " &f• $25 USD Store Giftcard",
                "",
                "&dDead Mans Chest:",
                " &f• Event Status: " + this.getActiveString(),
                " &f• Next Event: &a" + this.getNextChestTimeString(),
                " &f• Captured Last: &d" + this.getLastFactionWon()
        ).colorize().build();
    }

    private String getLastFactionWon() {
        return this.plugin.getDeadmansChestManager().getLastFactionWon() == null ? "None" : this.plugin.getDeadmansChestManager().getLastFactionWon().getTag();
    }

}
