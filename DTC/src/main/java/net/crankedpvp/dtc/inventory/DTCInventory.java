package net.crankedpvp.dtc.inventory;

import dev.triumphteam.gui.components.GuiType;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.GuiUtil;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class DTCInventory {

    private final Gui dtcInventory;

    public Gui getUI() {
        return this.dtcInventory;
    }

    public DTCInventory() {
        this.dtcInventory = new Gui(GuiType.HOPPER, "Destroy The Core");
        this.dtcInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.dtcInventory.getFiller().fillBottom(new GuiItem(GuiUtil.createFillerItem()));
        this.dtcInventory.getFiller().fillTop(new GuiItem(GuiUtil.createFillerItem()));
        ItemStack info = new ItemBuilder(Material.BOOK_AND_QUILL, "&6Destroy The Core Info",
                "&7The &eDestroy The Core &7event (DTC) is",
                "&7a small scale event whereby players",
                "&7attack a &fbeacon &7spawned randomly",
                "&7within the &4warzone&7.",
                "",
                "&7Once the beacon has been &ffully",
                "&7destroyed, it's &fcontents &7will",
                "&7spill onto the ground for &fanyone",
                "&7to loot, so be &aquick!").colorize().build();
        this.dtcInventory.setItem(1, new GuiItem(info));

        ItemStack rewards = new ItemBuilder(Material.CHEST, "&d&lLoot Table", "&7Click to view all potential rewards", "&7from the destroy the core event").colorize().build();
        this.dtcInventory.setItem(3, new GuiItem(rewards));
    }
}
