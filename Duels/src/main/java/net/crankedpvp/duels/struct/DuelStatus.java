package net.crankedpvp.duels.struct;

public enum DuelStatus {
    ACTIVE, SELECTING, CONFIRMING, INACTIVE, CANCELLED;

    public boolean isActive() {
        return this == ACTIVE;
    }
}
