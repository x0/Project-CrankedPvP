package net.crankedpvp.underworld.struct.wavespawner;

import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import net.crankedpvp.storageutils.struct.NewSaveLoadManager;
import net.crankedpvp.underworld.UnderworldPlugin;
import org.bukkit.Location;
import org.bukkit.Material;

import java.util.ArrayList;

public class WaveSpawnerManager extends NewSaveLoadManager<Location, WaveSpawner> {

    public WaveSpawnerManager(UnderworldPlugin plugin) {
        super(plugin, plugin.getGson(), "wave-spawner-data/", WaveSpawner.class);
    }

    public boolean containsKey(Location location) {
        return super.containsKey(location);
    }

    @Override
    public String serialize(Location key) {
        return LocationSerializerDeserializer.serialize(key);
    }

    @Override
    public Location deserialize(String key) {
        return LocationSerializerDeserializer.deserialize(key);
    }

    public WaveSpawner getFromCache(Location location) {
        return super.getFromCache(location);
    }

    public void removeFromCache(Location location) {
        super.removeFromCache(location);
    }

    public void removeAllHolograms() {
        for (WaveSpawner waveSpawner : this.getCacheValues()) {
            waveSpawner.removeHologram();
        }
    }

    public void loadAllHolograms() {
        for (WaveSpawner waveSpawner : this.getCacheValues()) {
            waveSpawner.initialiseHologram();
        }
    }

    public void loadDefaultWaveSpawnerValues() {
        for (WaveSpawner waveSpawner : this.getCacheValues()) {
            waveSpawner.setMobsFromWave(new ArrayList<>());
            waveSpawner.setCanCollectRewards(new ArrayList<>());
            waveSpawner.setRewardBecameAvailableAt(System.currentTimeMillis());
            waveSpawner.setSpawnerStatus(WaveSpawner.SpawnerStatus.COUNTDOWN);
            waveSpawner.setRewardAvailable(false);
            waveSpawner.setBossSpawner(false);
        }
    }

    public void removeWaveSpawner(Location location) {
        if (!this.containsKey(location)) return;

        this.getFromCache(location).removeHologram();
        this.removeFromCache(location);
        location.getBlock().setType(Material.AIR);
    }
}
