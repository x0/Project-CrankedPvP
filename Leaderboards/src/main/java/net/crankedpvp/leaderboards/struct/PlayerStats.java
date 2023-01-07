package net.crankedpvp.leaderboards.struct;

import lombok.Getter;
import net.crankedpvp.storageutils.struct.NewKeyToSave;

import java.util.UUID;

@Getter
public class PlayerStats implements NewKeyToSave<UUID> {

    private UUID uuid;
    private int kills;
    private int deaths;
    private int petsUsed;
    private int starItemsApplied;
    private int envoysOpened;
    private int bossKills;
    private long mobKills;
    private long expGained;
    private int coresBroken;
    private double shardsSpent;
    private int underworldMobsKilled;
    private int underworldEssenceGained;
    private int underworldSkipsUsed;
    private int crateKeysOpened;

    public PlayerStats(UUID uuid) {
        this.uuid = uuid;
        this.kills = 0;
        this.deaths = 0;
        this.petsUsed = 0;
        this.starItemsApplied = 0;
        this.envoysOpened = 0;
        this.bossKills = 0;
        this.mobKills = 0;
        this.expGained = 0;
        this.coresBroken = 0;
        this.shardsSpent = 0;
        this.underworldMobsKilled = 0;
        this.underworldEssenceGained = 0;
        this.underworldSkipsUsed = 0;
        this.crateKeysOpened = 0;
    }

    public double getKDR() {
        if(this.deaths <= 1) return this.kills;
        if(this.kills == 0) return 0.0D;
        return (double) this.kills / this.deaths;
    }

    public double getAverageXPPerMobKilled() {
        if(this.mobKills == 0 || this.expGained == 1) return 0.0D;
        return (double) this.expGained / this.mobKills;
    }

    public void incrementKills() {
        this.kills++;
    }

    public void incrementDeaths() {
        this.deaths++;
    }

    public void incrementPetsUsed() {
        this.petsUsed++;
    }

    public void incrementStarItemsApplied() {
        this.starItemsApplied++;
    }

    public void incrementEnvoysOpened() {
        this.envoysOpened++;
    }

    public void incrementBossKills() {
        this.bossKills++;
    }

    public void incrementCoresBroken() {
        this.coresBroken++;
    }

    public void incrementUnderworldSkipsUsed() {
        this.underworldSkipsUsed++;
    }

    public void incrementUnderworldMobsKilled() {
        this.underworldMobsKilled++;
    }

    public void addMobsKilled(int mobsKilled) {
        this.mobKills = this.mobKills + mobsKilled;
    }

    public void addShardsSpent(double shardsSpent) {
        this.shardsSpent = this.shardsSpent + shardsSpent;
    }

    public void addEXPGained(int expGained) {
        this.expGained = this.expGained + expGained;
    }

    public void addUnderworldEssenceGained(int essenceGained) {
        this.underworldEssenceGained = this.underworldEssenceGained + essenceGained;
    }

    public void addCrateKeysOpened(int crateKeysOpened) {
        this.crateKeysOpened = this.crateKeysOpened + crateKeysOpened;
    }


    @Override
    public UUID getKey() {
        return uuid;
    }

    @Override
    public void setKey(UUID uuid) {
        this.uuid = uuid;
    }

}
