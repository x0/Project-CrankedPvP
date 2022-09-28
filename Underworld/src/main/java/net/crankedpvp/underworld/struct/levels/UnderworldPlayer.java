package net.crankedpvp.underworld.struct.levels;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.storageutils.struct.NewKeyToSave;

import java.util.UUID;
@Getter
@Setter
@AllArgsConstructor
public class UnderworldPlayer implements NewKeyToSave<UUID> {

    @Getter(AccessLevel.PRIVATE)
    @Setter(AccessLevel.PRIVATE)
    private UUID uuid;
    private int level;
    private int exp;

    @Override
    public UUID getKey() {
        return uuid;
    }

    @Override
    public void setKey(UUID uuid) {
        this.uuid = uuid;
    }
}
