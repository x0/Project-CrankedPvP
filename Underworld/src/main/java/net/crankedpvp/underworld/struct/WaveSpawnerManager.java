package net.crankedpvp.underworld.struct;

import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.struct.NewSaveLoadManager;
import net.crankedpvp.underworld.UnderworldPlugin;
import org.bukkit.Location;

public class WaveSpawnerManager extends NewSaveLoadManager<Location, WaveSpawner> {

    public WaveSpawnerManager(UnderworldPlugin plugin) {
        super(plugin, StorageUtils.getInstance().getGson(), "data/", WaveSpawner.class);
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
}
