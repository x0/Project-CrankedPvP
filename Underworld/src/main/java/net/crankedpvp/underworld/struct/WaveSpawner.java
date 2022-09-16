package net.crankedpvp.underworld.struct;

import com.gmail.filoghost.holographicdisplays.api.Hologram;
import com.gmail.filoghost.holographicdisplays.api.HologramsAPI;
import com.gmail.filoghost.holographicdisplays.api.line.TextLine;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossRegister;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.storageutils.struct.NewKeyToSave;
import net.crankedpvp.underworld.UnderworldPlugin;
import org.bukkit.Location;
import org.bukkit.Material;

@Getter
@Setter
public class WaveSpawner implements NewKeyToSave<Location> {

    private Boss boss;
    private Location location;
    private Material blockMaterial;
    private int timeBetweenEachWaves;
    private LootTableType lootTableType;

    private transient Hologram hologram;
    private transient int timeUntilNextWave;

    public WaveSpawner(Location location, Material blockMaterial, int timeBetweenEachWaves, Boss boss, LootTableType lootTableType) {
        this.location = location;
        this.blockMaterial = blockMaterial;
        this.timeBetweenEachWaves = timeBetweenEachWaves;
        this.timeUntilNextWave = timeBetweenEachWaves;
        this.boss = boss;
        this.lootTableType = lootTableType;

        this.initialiseHologram();
    }

    public WaveSpawner(Location location, Material blockMaterial, int timeBetweenEachWaves, String bossID, LootTableType lootTableType) {
        this(location, blockMaterial, timeBetweenEachWaves, BossRegister.getInstance().getBossFromID(bossID), lootTableType);
    }

    public void initialiseHologram() {
        if (this.hologram != null) return;
        this.hologram = HologramsAPI.createHologram(UnderworldPlugin.getInstance(), this.location.clone().add(0.5, 2.5, 0.5));
        this.hologram.appendTextLine(CC.translate("&4&l▷ &c&lWave Spawner &4&l◁"));
        this.hologram.appendTextLine(CC.translate("&4&l * &fMob: &c" + boss.getName()));
        this.hologram.appendTextLine(CC.translate("&4&l * &fTime: &c" + TimeUtils.formatSeconds(timeUntilNextWave) + " &fleft"));
    }

    public void removeHologram() {
        if (this.hologram == null) return;
        if (this.hologram.isDeleted()) return;
        this.hologram.delete();
    }

    public void updateHologramAndTimeLeft() {
        final TextLine textLine = (TextLine) this.hologram.getLine(2);
        textLine.setText(CC.translate("&4&l * &fTime: &c" + TimeUtils.formatSeconds(this.timeUntilNextWave) + " &fleft"));
    }

    private void updateTimeLeft() {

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
                ", blockMaterial=" + blockMaterial.name() +
                ", timeBetweenEachWaves=" + timeBetweenEachWaves +
                ", boss=" + boss.getID() +
                ", lootTableType=" + lootTableType.name() +
                '}';
    }
}
