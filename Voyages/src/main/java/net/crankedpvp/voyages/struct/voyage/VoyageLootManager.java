package net.crankedpvp.voyages.struct.voyage;

import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.struct.config.ConfigManager;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class VoyageLootManager {

    private final ConfigManager configManager;

    public VoyageLootManager(VoyagePlugin plugin) {
        this.configManager = plugin.getConfigManager();
    }

    public LootTableType getLootFromTier(final int numberOfCompletedRooms) {
        List<LootTableType> loot = new ArrayList<>();
        List<String> lootAsString = this.configManager.getConfig(ConfigManager.ConfigFile.SETTINGS).getStringList("settings.loot");

        for (String s : lootAsString) {
            loot.add(LootTableType.valueOf(s));
        }

        return loot.get(numberOfCompletedRooms - 1);
    }

    public List<ItemStack> getLootAsItemsFromTier(final int numberOfCompletedRooms) {
        LootTableType lootTableType = this.getLootFromTier(numberOfCompletedRooms);
        List<ItemStack> loot = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            loot.add(LootTableAPI.getRandomLootItem(lootTableType));
        }

        return loot;
    }
}
