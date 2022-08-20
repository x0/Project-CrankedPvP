package net.crankedpvp.bosses;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossRegister;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.inventory.ItemStack;

import java.util.Optional;

public class BossAPI {

    public static boolean isBossEgg(ItemStack itemStack) {
        if (ItemUtils.isAirOrNull(itemStack)) return false;

        NBTItem nbtItem = new NBTItem(itemStack);

        if (!nbtItem.hasKey("cosmicData")) return false;
        return nbtItem.getString("cosmicData").equals("boss-egg");
    }

    public static boolean isBossEgg(NBTItem nbtItem) {
        if (!nbtItem.hasKey("cosmicData")) return false;
        return nbtItem.getString("cosmicData").equals("boss-egg");
    }

    public static Optional<Boss> getBossFromEgg(ItemStack itemStack) {
        if (ItemUtils.isAirOrNull(itemStack)) return Optional.empty();

        NBTItem nbtItem = new NBTItem(itemStack);

        if (!isBossEgg(itemStack)) return Optional.empty();

        return Optional.of(BossRegister.getInstance().getBossFromID(nbtItem.getString("boss-type")));
    }
}
