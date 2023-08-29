package net.crankedpvp.underworld.struct.mobs;

import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.eventmanager.calculator.EventCalculator;
import net.crankedpvp.underworld.eventmanager.manager.GlobalEventManager;
import net.crankedpvp.underworld.eventmanager.struct.EventType;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawner;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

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
        GlobalEventManager eventManager = UnderworldPlugin.getInstance().getGlobalEventManager();
        if(eventManager.isActive(EventType.UNDERWORLD_EXP)) exp = exp * eventManager.getMultiplier(EventType.UNDERWORLD_EXP);
        return exp;
    }

    public double getRandomUnderworldEXPAmount(Player player) {
        double exp = ThreadLocalRandom.current().nextDouble(this.getMinExp(), this.getMaxExp());
        exp = exp * EventCalculator.getInstance().getExtraEXPFor(player);
        return exp;
    }
}
