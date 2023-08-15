package com.drtshock.playervaults.data;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.storageutils.struct.NewKeyToSave;
import org.bukkit.Bukkit;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Getter @Setter
public class PlayerVaultsPlayer implements NewKeyToSave<UUID> {

    private UUID playerUUID;
    private Map<Integer, PlayerVaultItem> playerVaultItemMap;
    private String name;

    public PlayerVaultsPlayer(UUID uuid) {
        this(uuid, new HashMap<>());
    }

    public PlayerVaultsPlayer(UUID uuid, Map<Integer, PlayerVaultItem> playerVaultItemMap) {
        this.playerUUID = uuid;
        this.playerVaultItemMap = playerVaultItemMap;
        this.name = Bukkit.getOfflinePlayer(uuid).getName();
    }

    @Override
    public UUID getKey() {
        return playerUUID;
    }

    @Override
    public void setKey(UUID uuid) {
        this.playerUUID = uuid;
    }
}
