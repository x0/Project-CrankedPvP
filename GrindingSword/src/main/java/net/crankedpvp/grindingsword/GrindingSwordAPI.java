package net.crankedpvp.grindingsword;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.grindingsword.struct.Enchant;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class GrindingSwordAPI {

    public static boolean isGrindingSword(ItemStack itemStack) {
        if(ItemUtils.isAirOrNull(itemStack)) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasNBTData()) return false;
        if(!nbtItem.hasKey("crankedCustomItem")) return false;
        return nbtItem.getString("crankedCustomItem").equals("grindingSword");
    }

    public static UUID getGrindingSwordUUID(ItemStack itemStack) {
        if(!isGrindingSword(itemStack)) return null;
        NBTItem nbtItem = new NBTItem(itemStack);
        return UUID.fromString(nbtItem.getString("grindingSwordUUID"));
    }

    public static Map<Enchant, Integer> getEnchantsOnGrindingSword(ItemStack itemStack) {
        if(!isGrindingSword(itemStack)) return null;
        Map<Enchant, Integer> enchantIntegerMap = new HashMap<>();

        NBTItem nbtItem = new NBTItem(itemStack);
        NBTCompound nbtCompound = nbtItem.getCompound("grindingSwordEnchants");
        for(String enchantName : nbtCompound.getKeys()) {
            if(nbtCompound.getInteger(enchantName) < 1) continue;
            enchantIntegerMap.put(GrindingSwordPlugin.getInstance().getEnchantRegister().getEnchant(enchantName), nbtCompound.getInteger(enchantName));
        }

        return enchantIntegerMap;

    }

}
