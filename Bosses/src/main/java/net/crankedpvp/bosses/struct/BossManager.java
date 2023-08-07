package net.crankedpvp.bosses.struct;

import net.crankedpvp.bosses.interfaces.Incrementable;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.HashMap;
import java.util.UUID;

public class BossManager {

    private final HashMap<UUID, BossInfo> aliveBosses;

    public BossManager() {
        this.aliveBosses = new HashMap<>();
    }

    public void addBossToCache(LivingEntity entity, Boss boss) {
        this.aliveBosses.put(entity.getUniqueId(), new BossInfo(boss, entity));
    }

    public void removeBossFromCache(Entity entity) {
        this.aliveBosses.remove(entity.getUniqueId());
    }

    public Collection<BossInfo> getAllAliveBossesInfo() {
        return this.aliveBosses.values();
    }

    public Collection<UUID> getAllAliveBossesIds() {
        return this.aliveBosses.keySet();
    }

    public int getAliveBossesAmount() {
        int alive = 0;
        for(BossInfo boss : this.getAllAliveBossesInfo()) {
            if(boss.getBoss() instanceof Incrementable) alive++;
        }
        return alive;
    }

    public boolean isBoss(Entity entity) {
        if (!(entity instanceof LivingEntity)) return false;
        return this.aliveBosses.containsKey(entity.getUniqueId());
    }

    @Nullable
    public Boss getBoss(Entity entity) {
        if (!this.aliveBosses.containsKey(entity.getUniqueId())) {
            return null;
        }
        return this.aliveBosses.get(entity.getUniqueId()).getBoss();
    }

    public BossInfo getBossInfo(Entity entity) {
        return this.aliveBosses.get(entity.getUniqueId());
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

    public void updateDamageDealtToBossByPlayer(Entity boss, Player player, double damage) {
        this.getBossInfo(boss).updatePlayerDamage(player, damage);
    }
}
