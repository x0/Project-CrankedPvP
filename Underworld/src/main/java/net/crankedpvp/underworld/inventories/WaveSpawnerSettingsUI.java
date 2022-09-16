package net.crankedpvp.underworld.inventories;

import dev.triumphteam.gui.components.GuiAction;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.items.WaveSpawnerItem;
import net.crankedpvp.underworld.struct.WaveSpawner;
import net.crankedpvp.underworld.struct.WaveSpawnerManager;
import net.crankedpvp.underworld.utils.WaveSpawnerUtils;
import net.kyori.adventure.text.Component;
import org.bukkit.DyeColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.ItemStack;

@Getter @Setter
public class WaveSpawnerSettingsUI {

    private Gui waveSpawnerInventory;
    private Material material;
    private int time;
    private final Player player;
    private final Location location;
    private final String boss;
    private final LootTableType loot;
    private final WaveSpawnerManager waveSpawnerManager;

    public WaveSpawnerSettingsUI(Player player, Location location, WaveSpawner waveSpawner) {
        this(player, location, waveSpawner.getTimeBetweenEachWaves(), waveSpawner.getBlockMaterial(), waveSpawner.getBossName(), waveSpawner.getLootTableType());
    }

    public WaveSpawnerSettingsUI(Player player, Location location, int time, Material material, String boss, LootTableType loot) {
        this.waveSpawnerManager = UnderworldPlugin.getInstance().getWaveSpawnerManager();
        this.player = player;
        this.location = location;
        this.time = time;
        this.material = material;
        this.boss = boss;
        this.loot = loot;

        this.initialiseInventory();
    }

    private void initialiseInventory() {
        this.waveSpawnerInventory = Gui.gui()
                .title(Component.text("Wave Spawner Settings"))
                .rows(6)
                .disableAllInteractions()
                .create();

        this.waveSpawnerInventory.getFiller().fillBorder(new GuiItem(WaveSpawnerUtils.createFillerItem()));

        this.waveSpawnerInventory.setItem(3, 3, new GuiItem(this.createEditBossItem()));
        this.waveSpawnerInventory.setItem(3, 5, new GuiItem(this.createEditTimeBetweenWavesItem(), this.getEditTimeAction()));
        this.waveSpawnerInventory.setItem(3, 7, new GuiItem(this.createEditBlockMaterialItem(), this.getEditMaterialAction()));
        this.waveSpawnerInventory.setItem(5, 3, new GuiItem(this.createEditLootItem()));
        this.waveSpawnerInventory.setItem(5, 7, new GuiItem(this.createGetNewWavePlacerItem(), this.getNewWavePlacerItemAction()));

        this.waveSpawnerInventory.setCloseGuiAction(this.getCloseInventoryAction());
    }

    private GuiAction<InventoryCloseEvent> getCloseInventoryAction() {
        return event -> {
            this.location.getBlock().setType(this.material);

            if (this.waveSpawnerManager.containsKey(location)) {
                this.waveSpawnerManager.getFromCache(location).setBlockMaterial(material);
                this.waveSpawnerManager.getFromCache(location).setTimeUntilNextWave(time);
                this.waveSpawnerManager.getFromCache(location).setBossName(boss);
                this.waveSpawnerManager.getFromCache(location).setLootTableType(loot);
            } else {
                this.waveSpawnerManager.addToCache(new WaveSpawner(
                        this.location,
                        this.material,
                        this.time,
                        this.boss,
                        this.loot
                ));
            }
        };
    }

    private GuiAction<InventoryClickEvent> getEditMaterialAction() {
        return event -> {
            if (ItemUtils.isAirOrNull(event.getCursor())) return;
            if (!event.getCursor().getType().isBlock()) return;
            this.material = event.getCursor().getType();

            this.waveSpawnerInventory.updateItem(3, 7, this.createEditBlockMaterialItem());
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
            PlayerUtils.giveOrDropProtectedItem(player, WaveSpawnerItem.getWaveSpawnerItem(time, material, boss, loot), 10);
        };
    }

    private ItemStack createEditBossItem() {
        return new ItemBuilder(new ItemStack(Material.DRAGON_EGG))
                .setName("&4Edit Boss")
                .setLore(
                        "",
                        "&7Left-Click to choose which",
                        "&7boss will be spawned every wave",
                        "",
                        "&cCurrent Boss: &7" + StringUtils.toNiceString(this.boss)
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

    private ItemStack createEditBlockMaterialItem() {
        return new ItemBuilder(new ItemStack(this.material))
                .setName("&4Edit Block Material")
                .setLore(
                        "",
                        "&7Left-Click with a block on your cursor",
                        "&7to choose what the wave block material",
                        "&7will be once placed",
                        "",
                        "&cCurrent Material: &7" + StringUtils.toNiceString(this.material.name())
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
