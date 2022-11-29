package net.crankedpvp.voyages.utils;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.inventory.ItemStack;

import static net.crankedpvp.voyages.struct.items.PortalSummoner.VOYAGE_PORTAL_SUMMONER_MATERIAL;
import static net.crankedpvp.voyages.utils.NbtTags.DATA_STRING;
import static net.crankedpvp.voyages.utils.NbtTags.VOYAGE_PORTAL_SUMMONER_STRING;

public class VoyageUtils {

    public static boolean isVoyageSummoner(ItemStack itemStack) {
        if (ItemUtils.isAirOrNull(itemStack)) return false;
        if (itemStack.getType() != VOYAGE_PORTAL_SUMMONER_MATERIAL) return false;

        NBTItem nbtItem = new NBTItem(itemStack);

        if (!nbtItem.hasKey(DATA_STRING)) return false;
        return nbtItem.getString(DATA_STRING).equals(VOYAGE_PORTAL_SUMMONER_STRING);
    }
}
