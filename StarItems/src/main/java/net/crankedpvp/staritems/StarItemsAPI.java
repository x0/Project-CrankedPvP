package net.crankedpvp.staritems;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import javax.annotation.Nullable;
import java.util.Map;

public class StarItemsAPI {

    public static boolean playerHasStarItemEquipped(Player player) {
        return itemHasStarItemEquipped(player.getInventory().getHelmet());
    }

    @Nullable
    public static StarItem getPlayersEquippedStarItem(Player player) {
        if(!playerHasStarItemEquipped(player)) return null;
        return getEquippedStarItem(player.getInventory().getHelmet());
    }

    @Nullable
    public static StarItem getEquippedStarItem(ItemStack itemStack) {
        if(!itemHasStarItemEquipped(itemStack)) return null;
        NBTItem nbtItem = new NBTItem(itemStack);
        return StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID(nbtItem.getString("starItem"));
    }

    public static boolean itemHasStarItemEquipped(ItemStack itemStack) {
        if(!ItemUtils.isHelmet(itemStack)) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasNBTData()) return false;
        return nbtItem.hasKey("starItem");
    }

    public static boolean isStarItem(ItemStack itemStack) {
        if(itemStack == null) return false;
        if(itemStack.getType() == Material.AIR) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasNBTData()) return false;
        if(!nbtItem.hasKey("cosmicType")) return false;
        if(!nbtItem.getString("cosmicType").equals("staritem")) return false;
        NBTCompound nbtCompound = nbtItem.getCompound("cosmicData");
        if(nbtCompound == null) return false;
        if(!StarItemsPlugin.getInstance().getStarItemManager().isStarItem(nbtCompound.getString("starItemType"))) return false;
        StarItem starItem = StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID(nbtCompound.getString("starItemType"));
        return starItem != null;
    }

    @Nullable
    public static StarItem getStarItemFromItemStack(ItemStack itemStack) {
        if(!isStarItem(itemStack)) return null;
        NBTItem nbtItem = new NBTItem(itemStack);
        NBTCompound nbtCompound = nbtItem.getCompound("cosmicData");
        if(nbtCompound == null) return null;
        if(!StarItemsPlugin.getInstance().getStarItemManager().isStarItem(nbtCompound.getString("starItemType"))) return null;
        return StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID(nbtCompound.getString("starItemType"));
    }

    public static void refreshStarItemForPlayer(Player player) {
        if(!playerHasStarItemEquipped(player)) {
            StarItemsPlugin.getInstance().getStarItemManager().getCachedPlayers().remove(player);
            return;
        }
        StarItem starItem = getPlayersEquippedStarItem(player);
        StarItemsPlugin.getInstance().getStarItemManager().getCachedPlayers().put(player, starItem);
    }

    @Nullable
    public static StarItem getStarItemFromCache(Player player) {
        Map<Player, StarItem> cachedPlayers = StarItemsPlugin.getInstance().getStarItemManager().getCachedPlayers();
        if(!cachedPlayers.containsKey(player)) return null;
        return cachedPlayers.get(player);
    }

    public static boolean playerHasStarItemInCache(Player player) {
        return StarItemsPlugin.getInstance().getStarItemManager().getCachedPlayers().containsKey(player);
    }

    public static boolean playerHasStarItem(Player player, StarItem starItem) {
        if(!playerHasStarItemInCache(player)) return false;
        return getStarItemFromCache(player) == starItem;
    }

    public static boolean playerHasStarItem(Player player, String starItemString) {
        StarItem starItem = StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID(starItemString);
        if(starItem == null) return false;
        if(!playerHasStarItem(player, starItem)) return false;
        return getStarItemFromCache(player) == starItem;
    }
}
