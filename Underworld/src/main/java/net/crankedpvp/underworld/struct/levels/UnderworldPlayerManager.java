package net.crankedpvp.underworld.struct.levels;

import net.crankedpvp.storageutils.struct.NewSaveLoadManager;
import net.crankedpvp.underworld.UnderworldPlugin;

import java.util.UUID;

public class UnderworldPlayerManager extends NewSaveLoadManager<UUID, UnderworldPlayer> {

    public UnderworldPlayerManager() {
        super(UnderworldPlugin.getInstance(), UnderworldPlugin.getInstance().getGson(), "/player-data", UnderworldPlayer.class);
    }

    @Override
    public String serialize(UUID uuid) {
        return uuid.toString();
    }

    @Override
    public UUID deserialize(String s) {
        return UUID.fromString(s);
    }
}
