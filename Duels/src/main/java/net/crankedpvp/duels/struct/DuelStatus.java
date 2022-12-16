package net.crankedpvp.duels.struct;

public enum DuelStatus {
    ACTIVE, SELECTING, CONFIRMING, INACTIVE;

    public boolean isActive() {
        return this == ACTIVE;
    }
}
