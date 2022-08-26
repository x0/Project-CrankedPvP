package net.crankedpvp.underworld.listeners;

import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.inventories.WaveSpawnerSettingsUI;
import net.crankedpvp.underworld.struct.WaveSpawner;
import net.crankedpvp.underworld.struct.WaveSpawnerManager;
import net.crankedpvp.underworld.utils.WaveSpawnerUtils;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class WaveSpawnerListeners implements Listener {

    private final WaveSpawnerManager waveSpawnerManager;

    public WaveSpawnerListeners(UnderworldPlugin plugin) {
        this.waveSpawnerManager = plugin.getWaveSpawnerManager();
    }

    @EventHandler
    public void onWaveSpawnerPlace(BlockPlaceEvent event) {
        if (event.getBlock() == null) return;
        if (event.getBlock().getType() != Material.JUKEBOX) return;

        if (!WaveSpawnerUtils.isWaveSpawnerPlacer(event.getItemInHand())) return;

        event.setCancelled(true);

        if (!event.getPlayer().hasPermission("*")) return;

        ItemStack itemStack = event.getItemInHand();
        int time = WaveSpawnerUtils.getWaveSpawnerTimeFromWaveSpawnerPlacer(itemStack);
        Material material = WaveSpawnerUtils.getWaveSpawnerMaterialFromWaveSpawnerPlacer(itemStack);
        String boos = WaveSpawnerUtils.getWaveSpawnerBossFromWaveSpawnerPlacer(itemStack);
        LootTableType loot = WaveSpawnerUtils.getWaveSpawnerLootFromWaveSpawnerPlacer(itemStack);

        WaveSpawnerSettingsUI waveSpawnerSettingsUI = new WaveSpawnerSettingsUI(event.getPlayer(), event.getBlock().getLocation(), time, material, boos, loot);
        waveSpawnerSettingsUI.getWaveSpawnerInventory().open(event.getPlayer());
    }
}
