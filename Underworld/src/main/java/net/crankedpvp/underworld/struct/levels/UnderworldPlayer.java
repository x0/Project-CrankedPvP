package net.crankedpvp.underworld.struct.levels;

import net.crankedpvp.storageutils.struct.NewKeyToSave;

import java.util.UUID;

public class UnderworldPlayer implements NewKeyToSave<UUID> {

    private UUID uuid;

    public UnderworldPlayer(UUID uuid) {
        this.uuid = uuid;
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
