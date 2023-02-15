package net.crankedpvp.underworld.inventories.wavespawner;

import dev.triumphteam.gui.components.GuiAction;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.items.WaveSpawnerItem;
import net.crankedpvp.underworld.struct.wavespawner.BossToSpawn;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawner;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerManager;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import net.crankedpvp.underworld.utils.WaveSpawnerUtils;
import net.kyori.adventure.text.Component;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Getter @Setter
public class WaveSpawnerSettingsUI {

    private Gui waveSpawnerInventory;
    private WaveSpawnerTier waveSpawnerTier;
    private int time;
    private boolean bossSpawner;
    private final Player player;
    private final Location location;
    private List<BossToSpawn> bossesToSpawn;
    private final LootTableType loot;
    private final WaveSpawnerManager waveSpawnerManager;

    public WaveSpawnerSettingsUI(Player player, Location location, WaveSpawner waveSpawner) {
        this(player, location, waveSpawner.getTimeBetweenEachWaves(), waveSpawner.getWaveSpawnerTier(), waveSpawner.getLootTableType(), waveSpawner.isBossSpawner(), waveSpawner.getBossesToSpawn());
    }

    public WaveSpawnerSettingsUI(Player player, Location location, int time, WaveSpawnerTier waveSpawnerTier, LootTableType lootList, boolean bossSpawner, BossToSpawn... bossesToSpawn) {
        this(player, location, time, waveSpawnerTier, lootList, bossSpawner, Arrays.stream(bossesToSpawn).collect(Collectors.toList()));
    }

    public WaveSpawnerSettingsUI(Player player, Location location, int time, WaveSpawnerTier waveSpawnerTier, LootTableType lootList, boolean bossSpawner, List<BossToSpawn> bossesToSpawn) {
        this.waveSpawnerManager = UnderworldPlugin.getInstance().getWaveSpawnerManager();
        this.player = player;
        this.location = location;
        this.time = time;
        this.waveSpawnerTier = waveSpawnerTier;
        this.bossesToSpawn = bossesToSpawn;
        this.loot = lootList;
        this.bossSpawner = bossSpawner;

        this.initialiseInventory();
    }

    private void initialiseInventory() {
        this.waveSpawnerInventory = Gui.gui()
                .title(Component.text("Wave Spawner Settings"))
                .rows(6)
                .disableAllInteractions()
                .create();

        this.waveSpawnerInventory.getFiller().fillBorder(new GuiItem(WaveSpawnerUtils.createFillerItem()));

        this.waveSpawnerInventory.setItem(1, 5, new GuiItem(this.createFixWaveSpawnerItem(), this.getFixAction()));
        this.waveSpawnerInventory.setItem(3, 3, new GuiItem(this.createEditBossItem(), this.getEditBossAction()));
        this.waveSpawnerInventory.setItem(3, 5, new GuiItem(this.createEditTimeBetweenWavesItem(), this.getEditTimeAction()));
        this.waveSpawnerInventory.setItem(3, 7, new GuiItem(this.createEditBlockDifficultyItem(), this.getEditDifficultyAction()));
        this.waveSpawnerInventory.setItem(5, 3, new GuiItem(this.createEditLootItem(), this.getEditLootTableAction()));
        this.waveSpawnerInventory.setItem(5, 5, new GuiItem(createIsBossSpawnerItem(), this.getIsBossSpawnerAction()));
        this.waveSpawnerInventory.setItem(5, 7, new GuiItem(this.createGetNewWavePlacerItem(), this.getNewWavePlacerItemAction()));

        this.waveSpawnerInventory.setCloseGuiAction(this.getCloseInventoryAction());
    }

    private GuiAction<InventoryCloseEvent> getCloseInventoryAction() {
        return event -> {
            this.location.getBlock().setType(this.waveSpawnerTier.getMaterial());

            if (this.waveSpawnerManager.containsKey(location)) {
                WaveSpawner waveSpawner = this.waveSpawnerManager.getFromCache(location);

                waveSpawner.setWaveSpawnerTier(waveSpawnerTier);
                waveSpawner.setTimeBetweenEachWaves(time);
                waveSpawner.setBossesToSpawn(bossesToSpawn);
                waveSpawner.setLootTableType(loot);
                waveSpawner.setBossSpawner(bossSpawner);

                waveSpawner.spawnWaveSpawnerBlock();
                waveSpawner.updateHologramTier();
            } else {
                this.waveSpawnerManager.addToCache(new WaveSpawner(
                        this.location,
                        this.waveSpawnerTier,
                        this.time,
                        this.loot,
                        this.bossSpawner,
                        this.bossesToSpawn
                ));
            }
        };
    }

    private GuiAction<InventoryClickEvent> getEditBossAction() {
        return event -> {
            WaveSpawnerSelectBossUI waveSpawnerSelectBossUI = new WaveSpawnerSelectBossUI(this.bossesToSpawn, this.location);
            waveSpawnerSelectBossUI.getWaveSpawnerBossInventory().open(event.getWhoClicked());
        };
    }

    private GuiAction<InventoryClickEvent> getEditLootTableAction() {
        return event -> {
            WaveSpawnerSelectLoot WaveSpawnerSelectLoot = new WaveSpawnerSelectLoot(this.loot, this.location);
            WaveSpawnerSelectLoot.getWaveSpawnerLootUI().open(event.getWhoClicked());
        };
    }


    private GuiAction<InventoryClickEvent> getEditDifficultyAction() {
        return event -> {
            this.waveSpawnerTier = this.waveSpawnerTier.next();

            this.waveSpawnerInventory.updateItem(3, 7, this.createEditBlockDifficultyItem());
        };
    }

    private GuiAction<InventoryClickEvent> getIsBossSpawnerAction() {
        return event -> {
            this.bossSpawner = !this.bossSpawner;

            this.waveSpawnerInventory.updateItem(5, 5, this.createIsBossSpawnerItem());
        };
    }

    private GuiAction<InventoryClickEvent> getEditTimeAction() {
        return event -> {
            switch (event.getClick()) {
                case RIGHT:
                    this.time -= 1;
                    break;
                case LEFT:
                    this.time += 1;
                    break;
                case SHIFT_LEFT:
                    this.time += 60;
                    break;
                case SHIFT_RIGHT:
                    this.time -= 60;
                    break;
            }

            this.waveSpawnerInventory.updateItem(3, 5, this.createEditTimeBetweenWavesItem());
        };
    }

    private GuiAction<InventoryClickEvent> getNewWavePlacerItemAction() {
        return event -> {
            PlayerUtils.giveOrDropProtectedItem(player, WaveSpawnerItem.getWaveSpawnerItem(this.getLocation()), 10);
        };
    }

    private GuiAction<InventoryClickEvent> getFixAction() {
        return event -> {
            this.location.getBlock().setType(this.waveSpawnerTier.getMaterial());

            if (this.waveSpawnerManager.containsKey(location)) {
                WaveSpawner waveSpawner = this.waveSpawnerManager.getFromCache(location);

                waveSpawner.resetCanCollectRewardsList();
                waveSpawner.clearMobsFromWave();

                waveSpawner.spawnWaveSpawnerBlock();
                waveSpawner.updateHologramTier();
            }
        };
    }

    private ItemStack createFixWaveSpawnerItem() {
        return new ItemBuilder(new ItemStack(Material.GOLD_SWORD))
                .setName("&4Fix Wave Spawner")
                .setLore(
                        "",
                        "&7Left-Click attempts fix any potential issues",
                        "&7with this wave spawner"
                )
                .colorize()
                .build();
    }

    private ItemStack createIsBossSpawnerItem() {
        return new ItemBuilder(new ItemStack(Material.GOLD_SWORD))
                .setName("&4Is Boss Spawner")
                .setLore(
                        "",
                        "&7Left-Click to choose if",
                        "&7the spawner will be a boss spawner",
                        "",
                        "&cIs Boss Spawner: &7" + this.isBossSpawner()
                )
                .colorize()
                .build();
    }

    private ItemStack createEditBossItem() {
        return new ItemBuilder(new ItemStack(Material.DRAGON_EGG))
                .setName("&4Edit Boss")
                .setLore(
                        "",
                        "&7Left-Click to choose which",
                        "&7boss will be spawned every wave"
                )
                .colorize()
                .build();
    }

    private ItemStack createEditTimeBetweenWavesItem() {
        return new ItemBuilder(new ItemStack(Material.WATCH))
                .setName("&4Edit Time Between Waves")
                .setLore(
                        "",
                        "&7Left-Click to choose",
                        "&7the time between each wave",
                        "",
                        "&cCurrent Time: &7" + TimeUtils.formatSeconds(this.time)
                )
                .colorize()
                .build();
    }

    private ItemStack createEditBlockDifficultyItem() {
        return new ItemBuilder(new ItemStack(Material.CHEST))
                .setName("&4Edit Spawner Difficulty")
                .setLore(
                        "",
                        "&7Left-Click to cycle through",
                        "&7the different difficulties",
                        "",
                        "&cCurrent Difficulty: &7" + this.waveSpawnerTier.getFormatedName()
                )
                .colorize()
                .build();
    }

    private ItemStack createEditLootItem() {
        return new ItemBuilder(new ItemStack(Material.HOPPER_MINECART))
                .setName("&4Edit Loot")
                .setLore(
                        "",
                        "&7Left-Click to choose",
                        "&7the loot that will be given",
                        "&7at the end of a wave",
                        "",
                        "&cCurrent Loot: &7" + StringUtils.toNiceString(this.loot.name())
                )
                .colorize()
                .build();
    }

    private ItemStack createGetNewWavePlacerItem() {
        return new ItemBuilder(new ItemStack(Material.JUKEBOX))
                .setName("&4New Wave Spawner Placer")
                .setLore(
                        "",
                        "&7Left-Click to get a new",
                        "&7wave spawner placer with",
                        "&7your current settings"
                )
                .colorize()
                .build();
    }
}
