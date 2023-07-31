package net.crankedpvp.warzonechests.inventories;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.warzonechests.struct.WarzoneChest;
import org.bukkit.Bukkit;
import org.bukkit.inventory.Inventory;

import java.util.concurrent.ThreadLocalRandom;

@Getter
public class LootGUI {

    private final Inventory gui;
    private final long timeOfCreation;
    @Setter
    private boolean firstOpen;

    public LootGUI() {
        this.gui = Bukkit.createInventory(null, 27, "Warzone Chest");
        this.timeOfCreation = System.currentTimeMillis();
        this.firstOpen = true;
        this.populateGui();
    }

    private void populateGui() {
        for (int i = 0; i < randomAmountOfItems(); i++) {
            this.gui.setItem(randomSlot(), LootTableAPI.getRandomLootItem(WarzoneChest.getLOOT_TABLE_TYPE()));
        }
    }

    private int randomAmountOfItems() {
        return ThreadLocalRandom.current().nextInt(3, 5);
    }

    private int randomSlot() {
        return ThreadLocalRandom.current().nextInt(3, 25);
    }
}
