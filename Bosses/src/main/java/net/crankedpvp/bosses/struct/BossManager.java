package net.crankedpvp.bosses.struct;

import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;

import java.util.Collection;
import java.util.HashMap;

public class BossManager {

    private final HashMap<Integer, BossInfo> aliveBosses;

    public BossManager() {
        this.aliveBosses = new HashMap<>();
    }

    public void addBossToCache(LivingEntity entity, Boss boss) {
        this.aliveBosses.put(entity.getEntityId(), new BossInfo(boss, entity, BossPhase.PHASE_ONE));
    }

    public void removeBossFromCache(Entity entity) {
        this.aliveBosses.remove(entity.getEntityId());
    }

    public Collection<BossInfo> getAllAliveBossesInfo() {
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
        return this.aliveBosses.get(entity.getEntityId()).getBoss();
    }

    public BossPhase getBossPhase(Entity entity) {
        return this.aliveBosses.get(entity.getEntityId()).getBossPhase();
    }

    public void setBossPhase(Entity entity, BossPhase bossPhase) {
        this.aliveBosses.get(entity.getEntityId()).setBossPhase(bossPhase);
    }

    public BossInfo getBossInfo(Entity entity) {
        return this.aliveBosses.get(entity.getEntityId());
    }

    private void clearCache() {
        this.aliveBosses.clear();
    }

    public void killAllAliveBosses() {
        for (BossInfo bossInfo : this.getAllAliveBossesInfo()) {
            bossInfo.getLivingEntity().remove();
        }
        this.clearCache();
    }
}
