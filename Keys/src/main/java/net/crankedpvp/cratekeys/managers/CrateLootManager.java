package net.crankedpvp.cratekeys.managers;

import lombok.Getter;
import net.crankedpvp.cratekeys.CrankedCrateKeysAPI;
import net.crankedpvp.cratekeys.enums.CrateType;
import org.bukkit.inventory.ItemStack;

import java.util.LinkedHashMap;
import java.util.Map;

@Getter
public class CrateLootManager {
    private  LinkedHashMap<CrateType, Map<ItemStack, Double>> cachedCrateLoot;

    public CrateLootManager() {
        cachedCrateLoot = new LinkedHashMap<>();
        for (CrateType crateType : CrateType.values()) {
            cachedCrateLoot.put(crateType, CrankedCrateKeysAPI.getItems(crateType));
        }
    }

}
