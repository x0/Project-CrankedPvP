package net.crankedpvp.underworld.inventories.wavespawner;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.crankedpvp.underworld.struct.wavespawner.BossToSpawn;
import net.crankedpvp.underworld.utils.WaveSpawnerUtils;
import net.kyori.adventure.text.Component;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;

import java.util.List;

@Getter
public class WaveSpawnerChooseAmount {

    private final Boss boss;
    private final Location location;
    private final List<BossToSpawn> bossesToSpawn;
    private Gui waveSpawnerBossInventory;

    private int min;
    private int max;

    public WaveSpawnerChooseAmount(List<BossToSpawn> bossesToSpawn, Boss boss, Location location) {
        this.bossesToSpawn = bossesToSpawn;
        this.boss = boss;
        this.location = location;
        this.min = 1;
        this.max = 3;
        this.initialiseInventory();
    }

    private void initialiseInventory() {
        this.waveSpawnerBossInventory = Gui.gui()
                .title(Component.text("Wave Spawner Boss Amount Settings"))
                .rows(6)
                .disableAllInteractions()
                .create();

        this.waveSpawnerBossInventory.getFiller().fillBorder(new GuiItem(WaveSpawnerUtils.createFillerItem()));

        this.waveSpawnerBossInventory.setItem(3, 4, new GuiItem(this.getArrow("min", this.min), event -> {
            if (event.getClick() == ClickType.LEFT)
                this.min++;
            else if (event.getClick() == ClickType.RIGHT)
                this.min--;

            this.waveSpawnerBossInventory.updateItem(3, 4, this.getArrow("min", this.min));
        }));

        this.waveSpawnerBossInventory.setItem(3, 6, new GuiItem(this.getArrow("max", this.max), event -> {
            if (event.getClick() == ClickType.LEFT)
                this.max++;
            else if (event.getClick() == ClickType.RIGHT)
                this.max--;

            this.waveSpawnerBossInventory.updateItem(3, 6, this.getArrow("max", this.max));
        }));

        this.waveSpawnerBossInventory.setItem(5, 5, new GuiItem(new ItemBuilder(Material.INK_SACK).setDurability((short) 10).setName("&a&lCONFIRM").colorize().build(), event -> {
            this.addBossToSpawn(BossToSpawn
                    .builder()
                    .boss(boss.getID())
                    .min(this.min)
                    .max(this.max)
                    .build()
            );

            WaveSpawnerSelectBossUI waveSpawnerSelectBossUI = new WaveSpawnerSelectBossUI(this.bossesToSpawn, this.location);
            waveSpawnerSelectBossUI.getWaveSpawnerBossInventory().open(event.getWhoClicked());
        }));


    }

    public void addBossToSpawn(BossToSpawn boss) {
        this.bossesToSpawn.add(boss);
    }

    public void removeBossToSpawn(Boss boss) {
        this.bossesToSpawn.removeIf(bossToSpawn -> boss.getID().equals(bossToSpawn.getBoss().getID()));
    }

    public ItemStack getArrow(String name, int value) {
        return new ItemBuilder(
                SkullUtils.getSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTYwYTVhYjBlYjNlYWY0ZTI3NmI4Zjc2M2VlNDdkMjQxYzRhZjAwOTFjYzFiMDQ1ZDk5NGNkNTExNDE3YWY3YyJ9fX0="))
                .setName("&a&lEdit " + name + " Value")
                .setLore("", "&7Left Click to add 1", "&7Right Click to remove 1", "", "&7Value: &a" + value)
                .colorize()
                .build()
                ;
    }
}
