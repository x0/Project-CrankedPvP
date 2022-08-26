package net.crankedpvp.underworld.struct;

import com.gmail.filoghost.holographicdisplays.api.Hologram;
import com.gmail.filoghost.holographicdisplays.api.HologramsAPI;
import com.gmail.filoghost.holographicdisplays.api.line.TextLine;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.bosses.struct.BossRegister;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.storageutils.utils.KeyToSave;
import net.crankedpvp.underworld.UnderworldPlugin;
import org.bukkit.Location;
import org.bukkit.Material;

@Getter
@Setter
public class WaveSpawner implements KeyToSave {

    private Location location;
    private Material blockMaterial;
    private int timeBetweenEachWaves;
    private String bossName;
    private LootTableType lootTableType;

    private transient Hologram hologram;
    private transient int timeUntilNextWave;

    public WaveSpawner(Location location, Material blockMaterial, int timeBetweenEachWaves, String bossName, LootTableType lootTableType) {
        this.location = location;
        this.blockMaterial = blockMaterial;
        this.timeBetweenEachWaves = timeBetweenEachWaves;
        this.timeUntilNextWave = timeBetweenEachWaves;
        this.bossName = bossName;
        this.lootTableType = lootTableType;

        this.hologram = HologramsAPI.createHologram(UnderworldPlugin.getInstance(), this.location.clone().add(0.5, 1.5, 0.5));
        this.hologram.appendTextLine(CC.translate("&4&l▷ &c&lWave Spawner &4&l◁"));
        this.hologram.appendTextLine(CC.translate("&4&l * &fMob: &c" + BossRegister.getInstance().getBossFromID(bossName).getName()));
        this.hologram.appendTextLine(CC.translate("&4&l * &fTime: &c" + TimeUtils.formatSeconds(timeUntilNextWave) + " &fleft"));
    }

    public void removeHologram() {
        this.hologram.delete();
    }

    public void updateHologramAndTimeLeft() {
        final TextLine textLine = (TextLine) this.hologram.getLine(2);
        textLine.setText(CC.translate("&4&l * &fTime: &c" + TimeUtils.formatSeconds(timeUntilNextWave) + " &fleft"));
    }

    private void updateTimeLeft() {

    }

    @Override
    public String getKey() {
        return LocationSerializerDeserializer.serialize(location);
    }

    @Override
    public void setKey(String key) {
        this.location = LocationSerializerDeserializer.deserialize(key);
    }
}
