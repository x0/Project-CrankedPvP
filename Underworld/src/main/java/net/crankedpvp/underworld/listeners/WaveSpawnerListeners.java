package net.crankedpvp.underworld.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
import net.crankedpvp.lootfilter.LootFilterAPI;
import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.eventmanager.struct.EventType;
import net.crankedpvp.underworld.inventories.wavespawner.WaveSpawnerSettingsUI;
import net.crankedpvp.underworld.struct.events.UnderworldWaveSpawnerGetLootEvent;
import net.crankedpvp.underworld.struct.items.TreasureItemBuilder;
import net.crankedpvp.underworld.struct.player.UnderworldPlayer;
import net.crankedpvp.underworld.struct.wavespawner.BossToSpawn;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawner;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerManager;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import net.crankedpvp.underworld.utils.WaveSpawnerUtils;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import xyz.xenondevs.particle.ParticleBuilder;
import xyz.xenondevs.particle.ParticleEffect;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

import static net.crankedpvp.underworld.struct.wavespawner.UnderworldStrings.WAVE_SPAWNER_DEFAULT_BOSS;

public class WaveSpawnerListeners implements Listener {

    private final static List<Material> WAVE_SPAWNER_BLOCKS;

    static {
        WAVE_SPAWNER_BLOCKS = Arrays.stream(WaveSpawnerTier.values())
                .map(WaveSpawnerTier::getMaterial)
                .collect(Collectors.toList());
    }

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
                    WaveSpawnerTier.TIER_I,
                    LootTableType.UNDERWORLD_TIER_1,
                    false,
                    BossToSpawn.builder().boss(WAVE_SPAWNER_DEFAULT_BOSS).build()
            );
        }

        waveSpawnerSettingsUI.getWaveSpawnerInventory().open(event.getPlayer());
    }

    @EventHandler
    public void onWaveSpawnerBreak(BlockBreakEvent event) {
        if (event.getBlock() == null) return;
        if (!WAVE_SPAWNER_BLOCKS.contains(event.getBlock().getType())) return;
        Location location = event.getBlock().getLocation();
        if (!this.waveSpawnerManager.containsKey(location)) return;

        event.setCancelled(true);

        if (!event.getPlayer().hasPermission("*")) return;

        this.waveSpawnerManager.removeWaveSpawner(event.getBlock().getLocation());
    }

    @EventHandler
    public void onWaveSpawnerInteract(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        if (!WAVE_SPAWNER_BLOCKS.contains(event.getClickedBlock().getType())) return;
        Location location = event.getClickedBlock().getLocation().clone();
        if (!this.waveSpawnerManager.containsKey(location)) return;

        event.setCancelled(true);

        WaveSpawner waveSpawner = this.waveSpawnerManager.getFromCache(location);
        Player player = event.getPlayer();
        UnderworldPlayer underworldPlayer = UnderworldPlugin.getInstance().getUnderworldPlayerManager().getOrCreate(player);

        if (waveSpawner.isRewardAvailable()) {
            if (!waveSpawner.canPlayerCollectReward(player)) {
                player.sendMessage(CC.translate("&4&lUnderworld &8➥ &7You have not done enough damage to the mobs to claim this reward"));
                player.getWorld().playSound(player.getLocation(), Sound.VILLAGER_NO, 1, 1);
                return;
            }
            if (waveSpawner.getLootTableType() != null) {
                Location waveSpawnerLocation = waveSpawner.getLocation().clone();
                waveSpawnerLocation.add(0.5, 0.6, 0.5);
                for (int i = 0; i < (int) ((ThreadLocalRandom.current().nextInt(2, 4)) * UnderworldPlugin.getInstance().getGlobalEventManager().getMultiplier(EventType.CHEST_LOOT)); i++) {
                    ItemStack randomLootItem = LootTableAPI.getRandomLootItem(waveSpawner.getLootTableType());
                    if (randomLootItem == null) continue;
                    LootFilterAPI.giveLootTableItem(event.getPlayer(), waveSpawner.getLootTableType(), randomLootItem);
                    //PlayerUtils.dropProtectedItem(event.getPlayer(), waveSpawnerLocation, randomLootItem, 10);
                }
                if (Math.random() <= 0.05) {
                    LootFilterAPI.giveLootTableItem(event.getPlayer(), waveSpawner.getLootTableType(), new TreasureItemBuilder(waveSpawner.getWaveSpawnerTier().ordinal() + 1).build());
                    //PlayerUtils.dropProtectedItem(event.getPlayer(), waveSpawnerLocation, new TreasureItemBuilder(waveSpawner.getWaveSpawnerTier().ordinal() + 1).build(), 10);
                }
                int amountOfEssenceGiven = underworldPlayer.giveRandomAmountOfEssence();
                LeaderboardsAPI.getPlayerStats(player.getUniqueId()).addUnderworldEssenceGained(amountOfEssenceGiven);
                player.sendMessage(CC.translate("&4&lUnderworld &8➥ &7Collected &c" + amountOfEssenceGiven + " essence&7 from the chest, the next wave will start shortly"));
                UnderworldWaveSpawnerGetLootEvent underworldWaveSpawnerGetLootEvent = new UnderworldWaveSpawnerGetLootEvent(underworldPlayer, waveSpawner);
                Bukkit.getServer().getPluginManager().callEvent(underworldWaveSpawnerGetLootEvent);
            }
            player.getWorld().playSound(player.getLocation(), Sound.ITEM_PICKUP, 1, 1);
            location.add(0.5, 0.6, 0.5);
            new ParticleBuilder(ParticleEffect.FIREWORKS_SPARK, location).setAmount(100).setSpeed(0.2f).setLocation(location).display(player);
            waveSpawner.setRewardAvailable(false);
            waveSpawner.resetCanCollectRewardsList();
            return;
        }


        if (player.hasPermission("*")) {
            if (!this.waveSpawnerManager.containsKey(location)) return;
            WaveSpawnerSettingsUI waveSpawnerSettingsUI = new WaveSpawnerSettingsUI(player, location, waveSpawner);
            waveSpawnerSettingsUI.getWaveSpawnerInventory().open(player);
        }
    }
}
