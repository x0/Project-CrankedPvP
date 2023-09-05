package net.crankedpvp.underworld.struct.wavespawner;

import com.gmail.filoghost.holographicdisplays.api.Hologram;
import com.gmail.filoghost.holographicdisplays.api.HologramsAPI;
import com.gmail.filoghost.holographicdisplays.api.line.TextLine;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.storageutils.struct.NewKeyToSave;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.mobs.UnderworldBoss;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

@Getter
@Setter
public class WaveSpawner implements NewKeyToSave<Location> {

    private List<BossToSpawn> bossesToSpawn;
    private Location location;
    private WaveSpawnerTier waveSpawnerTier;
    private int timeBetweenEachWaves;
    private LootTableType lootTableType;
    private boolean bossSpawner;

    private transient Hologram hologram;
    private transient int timeUntilNextWave;

    private transient List<Entity> mobsFromWave;
    private transient List<Player> canCollectRewards;
    private transient SpawnerStatus spawnerStatus;
    private transient boolean rewardAvailable;
    private transient long rewardBecameAvailableAt;

    public WaveSpawner(Location location, WaveSpawnerTier waveSpawnerTier, int timeBetweenEachWaves, LootTableType lootTableType, boolean bossSpawner, List<BossToSpawn> bossesToSpawn) {
        this.location = location;
        this.waveSpawnerTier = waveSpawnerTier;
        this.timeBetweenEachWaves = timeBetweenEachWaves;
        this.timeUntilNextWave = timeBetweenEachWaves;
        this.bossesToSpawn = bossesToSpawn;
        this.lootTableType = lootTableType;
        this.bossSpawner = bossSpawner;

        this.mobsFromWave = new ArrayList<>();
        this.canCollectRewards = new ArrayList<>();
        this.spawnerStatus = SpawnerStatus.COUNTDOWN;
        this.rewardAvailable = false;
        this.rewardBecameAvailableAt = System.currentTimeMillis();

        this.initialiseHologram();
    }

    public WaveSpawner(Location location, WaveSpawnerTier waveSpawnerTier, int timeBetweenEachWaves, LootTableType lootTableType, boolean bossSpawner, BossToSpawn... bossesToSpawn) {
        this(location, waveSpawnerTier, timeBetweenEachWaves, lootTableType, bossSpawner, Arrays.stream(bossesToSpawn).collect(Collectors.toList()));
    }

    public void initialiseHologram() {
        if (this.hologram != null) return;
        this.hologram = HologramsAPI.createHologram(UnderworldPlugin.getInstance(), this.location.clone().add(0.5, 2, 0.5));
        this.hologram.appendTextLine(this.getHologramTitleString());
        this.hologram.appendTextLine(CC.translate("&4&l * &fTime: &c" + TimeUtils.formatSeconds(this.timeUntilNextWave) + " &fleft"));
    }

    public void waveInProgressHologram() {
        if (this.hologram == null) return;
        ((TextLine) this.hologram.getLine(1)).setText(CC.translate("&4&l * &fStatus: &cWave In Progress"));
    }

    public void CollectRewardHologram() {
        if (this.hologram == null) return;
        ((TextLine) this.hologram.getLine(1)).setText(CC.translate("&4&l * &fStatus: &cReward Available"));
    }

    public void removeHologram() {
        if (this.hologram == null) return;
        if (this.hologram.isDeleted()) return;
        this.hologram.delete();
    }

    public boolean canPlayerCollectReward(Player player) {
        return this.canCollectRewards.contains(player);
    }

    public void addToCanCollectReward(Player player) {
        this.canCollectRewards.add(player);
    }

    public boolean shouldRewardBeRemoved() {
        return System.currentTimeMillis() - this.rewardBecameAvailableAt > 60000;
    }

    public void resetCanCollectRewardsList() {
        this.canCollectRewards.clear();
    }

    public void clearMobsFromWave() {
        for (Entity entity : this.getMobsFromWave()) {
            entity.remove();
        }
        this.mobsFromWave.clear();
    }

    public void checkAndUpdateWaveSpawnerStatus() {
        if (this.spawnerStatus == null) return;
        switch (this.spawnerStatus) {
            case COUNTDOWN:
                if (this.timeUntilNextWave == 1) {
                    if (!location.isChunkLoaded() || PVPUtils.getNearbyPlayers(location, 20).isEmpty()) {
                        this.resetCountdownTime();
                        return;
                    }
                    this.waveInProgressHologram();
                    this.spawnerStatus = SpawnerStatus.WAVE_IN_PROGRESS;
                    this.spawnWave();
                    return;
                }

                this.decrementTimeLeft();
                this.updateHologramTime();
                return;
            case WAVE_IN_PROGRESS:
                if (this.checkIfMobsAreDead()) {
                    this.spawnerStatus = SpawnerStatus.REWARD_AVAILABLE;
                    this.rewardAvailable = true;
                    this.CollectRewardHologram();
                    this.setRewardBecameAvailableAt(System.currentTimeMillis());
                    return;
                }

                this.teleportMobsIfTooFar();
                return;
            case REWARD_AVAILABLE:
                if (!this.isRewardAvailable() || this.shouldRewardBeRemoved()) {
                    this.spawnerStatus = SpawnerStatus.COUNTDOWN;
                    this.resetCountdownTime();
                    this.updateHologramTime();
                }
        }
    }

    public boolean checkIfMobsAreDead() {
        this.mobsFromWave.removeIf(Entity::isDead);
        return this.mobsFromWave.isEmpty();
    }

    public void updateHologramTier() {
        ((TextLine) this.hologram.getLine(0)).setText(this.getHologramTitleString());
    }

    public String getHologramTitleString() {
        String title = isBossSpawner() ? "&nBoss&c&l" : "Wave";
        return CC.translate("&4&l▷ &c&l" + title + " &fSpawner &8(&fTier " + this.waveSpawnerTier.getColor() + this.waveSpawnerTier.getRomanNumber() + "&8) &4&l◁");
    }

    private void decrementTimeLeft() {
        if (this.timeUntilNextWave <= 1) {
            this.resetCountdownTime();
            return;
        }

        this.timeUntilNextWave--;
    }

    private void resetCountdownTime() {
        this.timeUntilNextWave = this.timeBetweenEachWaves;
    }

    private void updateHologramTime() {
        if (this.hologram == null) return;
        ((TextLine) this.hologram.getLine(1)).setText(CC.translate("&4&l * &fTime: &c" + TimeUtils.formatSeconds(this.timeUntilNextWave) + " &fleft"));
    }

    public void spawnWaveSpawnerBlock() {
        this.location.getBlock().setType(this.waveSpawnerTier.getMaterial());
    }

    private void spawnWave() {
        for (BossToSpawn bossesToSpawn : this.getBossesToSpawn()) {
            int random;

            if (bossesToSpawn.getMin() <= bossesToSpawn.getMax()) {
                random = ThreadLocalRandom.current().nextInt(bossesToSpawn.getMin(), bossesToSpawn.getMax() + 1);
            } else {
                random = ThreadLocalRandom.current().nextInt(1, bossesToSpawn.getMax() + 1);
            }

            for (int i = 0; i < random; i++) {
                if (!(bossesToSpawn.getBoss() instanceof UnderworldBoss)) {
                    Bukkit.getLogger().warning("INVALID BOSS SPAWNED, BOSS NEEDS TO BE UNDERWORLD BOSS DUMBASS");
                    break;
                }
                Entity entity = ((UnderworldBoss) bossesToSpawn.getBoss()).spawnBoss(this.getMobSpawnLocation(), this.getLocation());
                this.mobsFromWave.add(entity);
            }
        }
    }

    private void teleportMobsIfTooFar() {
        for (Entity entity : this.mobsFromWave) {
            if (entity.getLocation().distance(this.getLocation()) > 25) {
                entity.teleport(this.getMobSpawnLocation());
            }
        }
    }

    private Location getMobSpawnLocation() {
        Location cornerOne = this.getLocation().clone().add(3, 1, 3);
        Location cornerTwo = this.getLocation().clone().add(-3, 1, -3);
        return randomLocation(cornerOne, cornerTwo);
    }

    private Location randomLocation(Location min, Location max) {
        Location range = new Location(min.getWorld(), Math.abs(max.getX() - min.getX()), min.getY(), Math.abs(max.getZ() - min.getZ()));
        return new Location(min.getWorld(), (Math.random() * range.getX()) + (Math.min(min.getX(), max.getX())), range.getY(), (Math.random() * range.getZ()) + (Math.min(min.getZ(), max.getZ())));
    }

    @Override
    public Location getKey() {
        return this.location;
    }

    @Override
    public void setKey(Location key) {
        this.location = key;
    }

    @Override
    public String toString() {
        return "WaveSpawner{" +
                "bossesToSpawn=" + bossesToSpawn +
                ", location=" + location +
                ", waveSpawnerTier=" + waveSpawnerTier +
                ", timeBetweenEachWaves=" + timeBetweenEachWaves +
                ", lootTableType=" + lootTableType +
                ", timeUntilNextWave=" + timeUntilNextWave +
                ", mobsFromWave=" + mobsFromWave +
                ", canCollectRewards=" + canCollectRewards +
                ", spawnerStatus=" + spawnerStatus +
                '}';
    }

    public void resetSpawner() {
        this.clearMobsFromWave();
        this.setSpawnerStatus(WaveSpawner.SpawnerStatus.COUNTDOWN);
        this.resetCountdownTime();
        this.updateHologramTime();
    }

    public enum SpawnerStatus {
        WAVE_IN_PROGRESS, REWARD_AVAILABLE, COUNTDOWN
    }
}