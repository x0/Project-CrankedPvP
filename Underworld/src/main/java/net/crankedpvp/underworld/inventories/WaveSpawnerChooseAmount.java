package net.crankedpvp.underworld.inventories;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.underworld.struct.BossToSpawn;
import net.crankedpvp.underworld.struct.WaveSpawner;
import net.crankedpvp.underworld.utils.WaveSpawnerUtils;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;

import java.util.List;

@Getter
public class WaveSpawnerChooseAmount {

    private final Boss boss;
    private final List<BossToSpawn> bossesToSpawn;
    private Gui waveSpawnerBossInventory;

    private int min;
    private int max;

    public WaveSpawnerChooseAmount(List<BossToSpawn> bossesToSpawn, Boss boss) {
        this.bossesToSpawn = bossesToSpawn;
        this.boss = boss;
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
        this.waveSpawnerBossInventory.setItem(3, 3, new GuiItem(Material.ARROW, event -> {
            this.min++;
        }));

        this.waveSpawnerBossInventory.setItem(3, 5, new GuiItem(Material.ARROW, event -> {
            this.max++;
        }));

        this.waveSpawnerBossInventory.setItem(5, 4, new GuiItem(Material.STONE_BUTTON, event -> {
            this.addBossToSpawn(BossToSpawn
                    .builder()
                    .boss(boss.getID())
                    .min(this.min)
                    .max(this.max)
                    .build()
            );

            WaveSpawnerSelectBossUI waveSpawnerSelectBossUI = new WaveSpawnerSelectBossUI(this.bossesToSpawn);
            waveSpawnerSelectBossUI.getWaveSpawnerBossInventory().open(event.getWhoClicked());
        }));


    }

    public void addBossToSpawn(BossToSpawn boss) {
        this.bossesToSpawn.add(boss);
    }

    public void removeBossToSpawn(Boss boss) {
        this.bossesToSpawn.removeIf(bossToSpawn -> boss.getID().equals(bossToSpawn.getBoss().getID()));
    }
}
