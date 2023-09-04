package net.crankedpvp.deadmanschest.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.deadmanschest.DeadmansChestPlugin;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.pvptop.data.FactionData;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class DeadmansChestInventory {

    @Getter
    private ItemStack deadMansChestItemStack;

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

        this.buildDeadmansChestItem();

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
        this.deadMansChestInventory.setItem(2, 5, new GuiItem(this.getDeadMansChestItemStack()));
        this.deadMansChestInventory.setItem(2, 3, new GuiItem(howToPlay));
        this.deadMansChestInventory.setItem(2, 7, new GuiItem(viewAllEvents, event -> {
            event.getWhoClicked().closeInventory();
            if(event.getWhoClicked() instanceof Player) {
                ((Player)event.getWhoClicked()).performCommand("events");
            }
        }));
    }

    private String getNextChestTimeString() {
        return this.plugin.getDeadmansChestManager().isActive() ? "Now" : TimeUtils.formatMillisecondsInFull(this.plugin.getTimeUntilNextChest());
    }

    private String getActiveString() {
        return this.plugin.getDeadmansChestManager().isActive() ? "&a&lACTIVE" : "&c&lINACTIVE";
    }


    public void updateInformationItem() {
        this.buildDeadmansChestItem();
        this.deadMansChestInventory.updateItem(2, 5, new GuiItem(this.getDeadMansChestItemStack()));
    }

    public void buildDeadmansChestItem() {
        this.deadMansChestItemStack = new ItemBuilder(Material.ENDER_CHEST, "&d&lDead Mans Chest &7(Information)",
                "&fA competitive event on Cranked. Conquer",
                "&fall enemies and destroy the chest",
                "",
                "&dInformation:",
                " &f• Located at &d/warp nether",
                " &f• Chest has &d150 &fHealth Points",
                " &f• Chest health is &dunique &fper faction",
                "",
                "&dRewards &7(Upon capture)",
                " &f• 3x Dead Mans Chest Lootbags",
                " &f• Gain &d+" + FactionData.Points.DEADMANS_CHEST.getPoints() + " &fFaction Points",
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
