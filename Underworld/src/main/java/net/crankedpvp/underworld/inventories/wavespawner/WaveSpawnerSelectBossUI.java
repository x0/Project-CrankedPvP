package net.crankedpvp.underworld.inventories.wavespawner;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossRegister;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.mobs.UnderworldBoss;
import net.crankedpvp.underworld.struct.wavespawner.BossToSpawn;
import net.crankedpvp.underworld.utils.WaveSpawnerUtils;
import net.kyori.adventure.text.Component;
import org.bukkit.Location;

import java.util.List;

@Getter
public class WaveSpawnerSelectBossUI {

    private final List<BossToSpawn> bossesToSpawn;
    private final Location location;
    private PaginatedGui waveSpawnerBossInventory;

    public WaveSpawnerSelectBossUI(List<BossToSpawn> bossesToSpawn, Location location) {
        this.bossesToSpawn = bossesToSpawn;
        this.location = location;
        this.initialiseInventory();
    }

    private void initialiseInventory() {
        this.waveSpawnerBossInventory = Gui.paginated()
                .title(Component.text("Wave Spawner Boss Settings"))
                .rows(6)
                .disableAllInteractions()
                .create();

        this.waveSpawnerBossInventory.getFiller().fillBorder(new GuiItem(WaveSpawnerUtils.createFillerItem()));

        this.waveSpawnerBossInventory.setCloseGuiAction(event -> {
            UnderworldPlugin.getInstance().getWaveSpawnerManager().getFromCache(location).setBossesToSpawn(this.bossesToSpawn);
        });

        for (Boss boss : BossRegister.getInstance().getRegisteredBosses().values()) {
            if (!(boss instanceof UnderworldBoss)) continue;
            ItemBuilder itemBuilder = new ItemBuilder(boss.getSpawnEgg());
            boolean selected = this.containsBoss(boss);

            if (selected) itemBuilder.addLore("", "&a&lSELECTED").setGlowing().colorize();

            this.waveSpawnerBossInventory.addItem(new GuiItem(itemBuilder.build(), event -> {
                if (!selected) {
                    WaveSpawnerChooseAmount waveSpawnerChooseAmount = new WaveSpawnerChooseAmount(this.bossesToSpawn, boss, this.location);
                    waveSpawnerChooseAmount.getWaveSpawnerBossInventory().open(event.getWhoClicked());
                    return;
                }

                this.waveSpawnerBossInventory.updateItem(event.getSlot(), boss.getSpawnEgg());
                this.bossesToSpawn.removeIf(bossToSpawn -> bossToSpawn.getBoss().getID().equals(boss.getID()));
            }));
        }
    }

    public boolean containsBoss(Boss boss) {
        return this.bossesToSpawn.stream().anyMatch(bossesToSpawn -> boss.getID().equals(bossesToSpawn.getBoss().getID()));
    }

}
