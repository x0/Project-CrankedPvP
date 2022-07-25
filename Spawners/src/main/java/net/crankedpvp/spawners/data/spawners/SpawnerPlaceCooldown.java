package net.crankedpvp.spawners.data.spawners;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class SpawnerPlaceCooldown extends CurrentCooldown {

    public SpawnerPlaceCooldown() {
        super("spawner-cooldown", 500L);
    }
}
