package net.crankedpvp.underworld.struct;

import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.utils.SaveLoadManager;
import net.crankedpvp.underworld.UnderworldPlugin;
import org.bukkit.Location;

public class WaveSpawnerManager extends SaveLoadManager<WaveSpawner> {

    public WaveSpawnerManager(UnderworldPlugin plugin) {
        super(plugin, StorageUtils.getInstance().getGson(), "data/", WaveSpawner.class);
    }

    public boolean containsKey(Location location) {
        return super.containsKey(LocationSerializerDeserializer.serialize(location));
    }

    public WaveSpawner getFromCache(Location location) {
        return super.getFromCache(LocationSerializerDeserializer.serialize(location));
    }

    public void removeFromCache(Location location) {
        super.removeFromCache(LocationSerializerDeserializer.serialize(location));
    }

    public void removeAllHolograms() {
        for (WaveSpawner waveSpawner : this.getCacheValues()) {
            waveSpawner.removeHologram();
        }
    }
}
