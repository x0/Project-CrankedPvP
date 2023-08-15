package com.drtshock.playervaults.data;

import com.drtshock.playervaults.PlayerVaults;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.struct.NewSaveLoadManager;

import java.util.UUID;

public class PlayerVaultsManager extends NewSaveLoadManager<UUID, PlayerVaultsPlayer> {
    public PlayerVaultsManager() {
        super(PlayerVaults.getInstance(), StorageUtils.getInstance().getGson(), "player-gui-data", PlayerVaultsPlayer.class);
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
