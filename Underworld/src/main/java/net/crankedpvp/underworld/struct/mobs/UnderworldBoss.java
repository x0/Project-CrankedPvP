package net.crankedpvp.underworld.struct.mobs;

import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import net.crankedpvp.storageutils.utils.LocationDeserializer;
import net.crankedpvp.storageutils.utils.LocationSerializer;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawner;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.metadata.FixedMetadataValue;

public abstract class UnderworldBoss extends Boss {

    public abstract WaveSpawnerTier getWaveSpawnerTier();

    public abstract double getMinExp();

    public abstract double getMaxExp();

    public WaveSpawner getWaveSpawner(LivingEntity entity) {
        if (!entity.hasMetadata("waveSpawnerLocation")) return null;
        return UnderworldPlugin.getInstance().getWaveSpawnerManager().getFromCache(LocationSerializerDeserializer.deserialize(String.valueOf(entity.getMetadata("waveSpawnerLocation").get(0).value())));
    }

    public LivingEntity spawnBoss(Location spawnLocation, Location waveSpawnerLocation) {
        LivingEntity bossEntity = super.spawnBoss(spawnLocation);
        bossEntity.setMetadata("waveSpawnerLocation", new FixedMetadataValue(UnderworldPlugin.getInstance(), LocationSerializerDeserializer.serialize(waveSpawnerLocation)));
        return bossEntity;
    }
}
