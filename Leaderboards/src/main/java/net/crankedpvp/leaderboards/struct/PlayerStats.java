package net.crankedpvp.leaderboards.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.storageutils.struct.NewKeyToSave;

import java.util.UUID;

@Getter @AllArgsConstructor
public class PlayerStats implements NewKeyToSave<UUID> {

    private UUID uuid;
    private final int kills;
    private final int deaths;

    public double getKDR() {
        if(this.deaths <= 1) return this.kills;
        if(this.kills == 0) return 0.0D;
        return (double) this.kills / this.deaths;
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
