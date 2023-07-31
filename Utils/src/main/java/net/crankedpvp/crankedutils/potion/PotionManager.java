package net.crankedpvp.crankedutils.potion;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Getter
public class PotionManager {
    private final Map<UUID, CrankedPotionPlayer> potionPlayerMap;

    public PotionManager() {
        this.potionPlayerMap = new HashMap<>();
    }

    public CrankedPotionPlayer getCrankedPotionPlayer(UUID uuid) {
        if (!potionPlayerMap.containsKey(uuid)) {
            CrankedPotionPlayer crankedPotionPlayer = new CrankedPotionPlayer(uuid);
            potionPlayerMap.put(uuid, crankedPotionPlayer);
        }
        return potionPlayerMap.get(uuid);
    }

}
