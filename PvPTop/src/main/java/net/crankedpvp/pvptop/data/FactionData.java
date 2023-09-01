package net.crankedpvp.pvptop.data;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.storageutils.struct.NewKeyToSave;

public class FactionData implements NewKeyToSave<String> {

    private String factionId;

    @Getter @Setter
    private int points;

    public void removePoints(int points) {
        this.points = this.points - points;
    }

    public void addPoints(int points) {
        this.points = this.points + points;
    }

    public FactionData(String factionId, int points) {
        this.factionId = factionId;
        this.points = points;
    }

    @Override
    public String getKey() {
        return this.factionId;
    }

    @Override
    public void setKey(String string) {
        this.factionId = string;
    }
}
