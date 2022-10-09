package net.crankedpvp.underworld.struct.mobs;

import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;

public abstract class UnderworldBoss extends Boss {

    public abstract WaveSpawnerTier getWaveSpawnerTier();

    public abstract double getMinExp();

    public abstract double getMaxExp();
}
