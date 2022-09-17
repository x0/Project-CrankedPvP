package net.crankedpvp.underworld.struct;

import com.gmail.filoghost.holographicdisplays.api.Hologram;
import com.gmail.filoghost.holographicdisplays.api.HologramsAPI;
import com.gmail.filoghost.holographicdisplays.api.line.TextLine;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.storageutils.struct.NewKeyToSave;
import net.crankedpvp.underworld.UnderworldPlugin;
import org.bukkit.Location;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
public class WaveSpawner implements NewKeyToSave<Location> {

    private List<BossToSpawn> bossesToSpawns;
    private Location location;
    private WaveSpawnerDifficulty waveSpawnerDifficulty;
    private int timeBetweenEachWaves;
    private LootTableType lootTableType;

    private transient Hologram hologram;
    private transient int timeUntilNextWave;

    public WaveSpawner(Location location, WaveSpawnerDifficulty waveSpawnerDifficulty, int timeBetweenEachWaves, LootTableType lootTableType, List<BossToSpawn> bossesToSpawn) {
        this.location = location;
        this.waveSpawnerDifficulty = waveSpawnerDifficulty;
        this.timeBetweenEachWaves = timeBetweenEachWaves;
        this.timeUntilNextWave = timeBetweenEachWaves;
        this.bossesToSpawns = bossesToSpawn;
        this.lootTableType = lootTableType;

        this.initialiseHologram();
    }

    public WaveSpawner(Location location, WaveSpawnerDifficulty waveSpawnerDifficulty, int timeBetweenEachWaves, LootTableType lootTableType, BossToSpawn... bossesToSpawn) {
        this(location, waveSpawnerDifficulty, timeBetweenEachWaves, lootTableType, Arrays.stream(bossesToSpawn).collect(Collectors.toList()));
    }

    public void initialiseHologram() {
        if (this.hologram != null) return;
        this.hologram = HologramsAPI.createHologram(UnderworldPlugin.getInstance(), this.location.clone().add(0.5, 2.5, 0.5));
        this.hologram.appendTextLine(CC.translate("&4&l▷ &c&lWave Spawner &4&l◁"));
        this.hologram.appendTextLine(CC.translate("&4&l * &fTime: &c" + TimeUtils.formatSeconds(this.timeUntilNextWave) + " &fleft"));
        this.hologram.appendTextLine(CC.translate("&4&l * &fDifficulty: &c" + this.waveSpawnerDifficulty.getFormatedName()));
        this.hologram.appendTextLine(CC.translate("&4&l * &fMobs:"));

        System.out.println(this.bossesToSpawns == null);
        System.out.println(this.bossesToSpawns.size());

        for (BossToSpawn bossToSpawn : this.bossesToSpawns) {
            System.out.println(bossToSpawn.getBoss().getBossDisplayName());
            this.hologram.appendTextLine(CC.translate("&8- &c" + bossToSpawn.getBoss().getName()));
        }
    }

    public void spawnWaveSpawnerBlock() {
        this.location.getBlock().setType(this.waveSpawnerDifficulty.getMaterial());
    }

    public void removeHologram() {
        if (this.hologram == null) return;
        if (this.hologram.isDeleted()) return;
        this.hologram.delete();
    }

    public void updateHologramAndTimeLeft() {
        this.decrementTimeLeft();
        this.updateHologramTime();
    }

    public void updateHologram() {
        ((TextLine) this.hologram.getLine(2)).setText(CC.translate("&4&l * &fDifficulty: &c" + this.waveSpawnerDifficulty.getFormatedName()));
    }

    private void decrementTimeLeft() {
        if (this.timeUntilNextWave <= 0) {
            this.timeUntilNextWave = this.timeBetweenEachWaves;
            return;
        }

        this.timeUntilNextWave--;
    }

    private void updateHologramTime() {
        if (this.hologram == null) return;
        ((TextLine) this.hologram.getLine(1)).setText(CC.translate("&4&l * &fTime: &c" + TimeUtils.formatSeconds(this.timeUntilNextWave) + " &fleft"));
    }

    @Override
    public Location getKey() {
        return this.location;
    }

    @Override
    public void setKey(Location key) {
        this.location = key;
    }

    @Override
    public String toString() {
        return "WaveSpawner{" +
                "location=" + location.toString() +
                ", blockMaterial=" + waveSpawnerDifficulty.name() +
                ", timeBetweenEachWaves=" + timeBetweenEachWaves +
                ", lootTableType=" + lootTableType.name() +
                '}';
    }
}
