package net.crankedpvp.bosses;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossPlaceCooldown;
import net.crankedpvp.bosses.struct.BossRegister;
import net.crankedpvp.crankedenchants.struct.cache.EnchantCooldownCache;
import net.crankedpvp.crankedutils.utils.cache.CacheManager;
import net.crankedpvp.crankedutils.utils.cache.CachedPlayer;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Optional;

import static net.crankedpvp.bosses.struct.BossPlaceCooldown.BOSS_PLACE_COOLDOWN_NAME;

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

    public static boolean isOnBossPlaceCooldown(Player player) {
        CachedPlayer cachedPlayer = CacheManager.getInstance().getCachedPlayer(player);

        if (!cachedPlayer.hasCache(BOSS_PLACE_COOLDOWN_NAME)) {
            return false;
        }

        return ((BossPlaceCooldown) cachedPlayer.getCache(BOSS_PLACE_COOLDOWN_NAME)).isActive();
    }

    public static void registerBossPlaceCooldown(Player player) {
        CachedPlayer cachedPlayer = CacheManager.getInstance().getCachedPlayer(player);
        cachedPlayer.registerCache(new BossPlaceCooldown());
    }
}
