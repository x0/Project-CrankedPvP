package net.crankedpvp.bosses.struct;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class BossManager {

    private final HashMap<Integer, Boss> aliveBosses;

    public BossManager() {
        this.aliveBosses = new HashMap<>();
    }

    public void addBossToCache(Entity entity, Boss boss) {
        this.aliveBosses.put(entity.getEntityId(), boss);
    }

    public void removeBossFromCache(Entity entity, Boss boss) {
        this.aliveBosses.remove(entity.getEntityId(), boss);
    }

    public Collection<Boss> getAllAliveBosses() {
        return this.aliveBosses.values();
    }

    public Collection<Integer> getAllAliveBossesIds() {
        return this.aliveBosses.keySet();
    }

    public boolean isBoss(Entity entity) {
        if (!(entity instanceof LivingEntity)) return false;
        return this.aliveBosses.containsKey(entity.getEntityId());
    }

    public Boss getBoss(Entity entity) {
        return this.aliveBosses.get(entity.getEntityId());
    }

    private void clearCache() {
        this.aliveBosses.clear();
    }

    public void killAllAliveBosses() {
        Bukkit.getServer().getWorlds()
                .stream()
                .flatMap(world -> world.getLivingEntities().stream())
                .filter(entity -> getAllAliveBossesIds().contains(entity.getEntityId()))
                .forEach(Entity::remove);
    }
}
