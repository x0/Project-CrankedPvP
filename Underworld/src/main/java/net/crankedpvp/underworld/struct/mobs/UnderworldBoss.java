package net.crankedpvp.underworld.struct.mobs;

import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import net.crankedpvp.storageutils.utils.LocationDeserializer;
import net.crankedpvp.storageutils.utils.LocationSerializer;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.eventmanager.manager.EventManager;
import net.crankedpvp.underworld.eventmanager.struct.EventType;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawner;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.metadata.FixedMetadataValue;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public abstract class UnderworldBoss extends Boss {

    private final Map<UUID, Location> waveSpawnerLocations;

    public UnderworldBoss() {
        this.waveSpawnerLocations = new HashMap<>();
    }

    public abstract WaveSpawnerTier getWaveSpawnerTier();

    public abstract double getMinExp();

    public abstract double getMaxExp();

    public WaveSpawner getWaveSpawner(LivingEntity entity) {
        return UnderworldPlugin.getInstance().getWaveSpawnerManager().getFromCache(this.waveSpawnerLocations.get(entity.getUniqueId()));
    }

    public void removeFromCache(LivingEntity entity) {
        this.getWaveSpawner(entity).getMobsFromWave().removeIf(entityFromWaveSpawner -> entityFromWaveSpawner.getUniqueId().equals(entity.getUniqueId()));
        this.waveSpawnerLocations.remove(entity.getUniqueId());
    }

    public LivingEntity spawnBoss(Location spawnLocation, Location waveSpawnerLocation) {
        LivingEntity bossEntity = super.spawnBoss(spawnLocation);
        this.waveSpawnerLocations.put(bossEntity.getUniqueId(), waveSpawnerLocation);
        return bossEntity;
    }

    public double getRandomUnderworldEXPAmount() {
        double exp = ThreadLocalRandom.current().nextDouble(this.getMinExp(), this.getMaxExp());
        EventManager eventManager = UnderworldPlugin.getInstance().getEventManager();
        if(eventManager.isActive(EventType.UNDERWORLD_EXP)) exp = exp * eventManager.getMultiplier(EventType.UNDERWORLD_EXP);
        return exp;
    }

}
