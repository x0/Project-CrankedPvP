package net.crankedpvp.underworld.inventories.wavespawner;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.utils.WaveSpawnerUtils;
import net.kyori.adventure.text.Component;
import org.bukkit.Location;

@Getter
public class WaveSpawnerSelectLoot {

    private final LootTableType lootTableType;
    private final Location location;
    private PaginatedGui waveSpawnerLootUI;

    public WaveSpawnerSelectLoot(LootTableType lootTableType, Location location) {
        this.lootTableType = lootTableType;
        this.location = location;
        this.initialiseInventory();
    }

    private void initialiseInventory() {
        this.waveSpawnerLootUI = Gui.paginated()
                .title(Component.text("Wave Spawner Loot Table Settings"))
                .rows(6)
                .disableAllInteractions()
                .create();

        this.waveSpawnerLootUI.getFiller().fillBorder(new GuiItem(WaveSpawnerUtils.createFillerItem()));

        for (LootTableType lootTableType : LootTableType.values()) {
            ItemBuilder itemBuilder = new ItemBuilder(lootTableType.getMaterial()).setName(lootTableType.getFancy());

            if (lootTableType == this.lootTableType) itemBuilder.addLore("", "&a&lSELECTED").setGlowing().colorize();

            this.waveSpawnerLootUI.addItem(new GuiItem(itemBuilder.build(), event -> {
                UnderworldPlugin.getInstance().getWaveSpawnerManager().getFromCache(this.location).setLootTableType(lootTableType);
                waveSpawnerLootUI.close(event.getWhoClicked());
            }));
        }
    }
}
