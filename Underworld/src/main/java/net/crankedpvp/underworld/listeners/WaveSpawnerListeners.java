package net.crankedpvp.underworld.listeners;

import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.cratekeys.CrankedCrateKeysAPI;
import net.crankedpvp.cratekeys.CrankedCrateKeysPlugin;
import net.crankedpvp.cratekeys.enums.CrateType;
import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.inventories.WaveSpawnerSettingsUI;
import net.crankedpvp.underworld.struct.BossToSpawn;
import net.crankedpvp.underworld.struct.WaveSpawner;
import net.crankedpvp.underworld.struct.WaveSpawnerManager;
import net.crankedpvp.underworld.struct.WaveSpawnerDifficulty;
import net.crankedpvp.underworld.utils.WaveSpawnerUtils;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

import static net.crankedpvp.underworld.struct.WaveSpawnerStrings.WAVE_SPAWNER_DEFAULT_BOSS;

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

        WaveSpawnerSettingsUI waveSpawnerSettingsUI;

        if (WaveSpawnerUtils.hasWaveSpawnerLinkLocation(itemStack)) {
            waveSpawnerSettingsUI = new WaveSpawnerSettingsUI(event.getPlayer(),
                    event.getBlock().getLocation(),
                    this.waveSpawnerManager.getFromCache(WaveSpawnerUtils.getWaveSpawnerLinkLocation(itemStack)));
        } else {
            waveSpawnerSettingsUI = new WaveSpawnerSettingsUI(event.getPlayer(),
                    event.getBlock().getLocation(),
                    60,
                    WaveSpawnerDifficulty.EASY,
                    LootTableType.BOSS_TIER_ONE_DEMON,
                    BossToSpawn.builder().boss(WAVE_SPAWNER_DEFAULT_BOSS).build()
            );
        }

        waveSpawnerSettingsUI.getWaveSpawnerInventory().open(event.getPlayer());
    }

    @EventHandler
    public void onWaveSpawnerInteract(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        Material clickedBlockType = event.getClickedBlock().getType();
        if (clickedBlockType != Material.CHEST && clickedBlockType != Material.ENDER_CHEST && clickedBlockType != Material.BEACON) return;
        Location location = event.getClickedBlock().getLocation();
        if (!this.waveSpawnerManager.containsKey(location)) return;

        event.setCancelled(true);

        WaveSpawner waveSpawner = this.waveSpawnerManager.getFromCache(location);

        if (waveSpawner.isRewardAvailable()) {
            ItemStack randomLootItem = LootTableAPI.getRandomLootItem(waveSpawner.getLootTableType());
            PlayerUtils.giveOrDropProtectedItem(event.getPlayer(), randomLootItem, 10);
            waveSpawner.setRewardAvailable(false);
        }
    }
}
