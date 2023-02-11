package net.crankedpvp.customblocks.utils;


import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.cratekeys.CrankedCrateKeysAPI;
import net.crankedpvp.cratekeys.enums.CrateKeyType;
import net.crankedpvp.cratekeys.items.CrateKeyItem;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;

public class CrateKeyAPI {
    public static HashMap<CrateKeyType, Integer> getCrateKeysInInventory(Inventory inventory) {
        HashMap<CrateKeyType, Integer> keys = new HashMap<>();

        for (ItemStack itemStack : inventory) {
            if (ItemUtils.isAirOrNull(itemStack)) continue;
            if (CrankedCrateKeysAPI.isCrateKey(itemStack)) {
                CrateKeyType crateType = CrateKeyItem.getCrateType(itemStack);
                if (keys.containsKey(crateType)) {
                    int amount = keys.get(crateType);
                    keys.put(crateType, amount + itemStack.getAmount());
                } else {
                    keys.put(crateType, itemStack.getAmount());
                }
            }
        }
        return keys;
    }
}
