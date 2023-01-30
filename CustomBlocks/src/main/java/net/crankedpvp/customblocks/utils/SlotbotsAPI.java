package net.crankedpvp.customblocks.utils;

import net.crankedpvp.cratekeys.CrankedCrateKeysAPI;
import net.crankedpvp.cratekeys.enums.CrateKeyType;
import net.crankedpvp.cratekeys.items.CrateKeyItem;
import net.crankedpvp.slotbot.SlotBotAPI;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class SlotbotsAPI {
    public static int getSlotsInInv(Player player) {
        int slots =0;
        for (ItemStack itemStack : player.getInventory()) {
            if (SlotBotAPI.isSlotBot(itemStack)) {
                slots += itemStack.getAmount();
            }
        }
        return slots;
    }
}
