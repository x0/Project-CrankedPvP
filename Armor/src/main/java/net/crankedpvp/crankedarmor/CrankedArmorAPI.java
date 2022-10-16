package net.crankedpvp.crankedarmor;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.ArmorSetRegister;
import net.crankedpvp.crankedarmor.struct.cache.ArmorSetCache;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.cache.CacheManager;
import net.crankedpvp.crankedutils.utils.cache.CachedPlayer;
import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.Set;

public class CrankedArmorAPI {

    public static ArmorSet getSetTypeOnItem(ItemStack item) {
        if (item == null || item.getType() == Material.AIR)
            return null;
        NBTItem wrapper = new NBTItem(item);
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        return cosmicData.hasKey("armorSetType") ? ArmorSetRegister.getInstance().getArmorSetFromID(cosmicData.getString("armorSetType")) : null;
    }

    public static boolean hasSetTypeOnItem(ItemStack item) {
        if (item == null || item.getType() == Material.AIR)
            return false;
        NBTItem wrapper = new NBTItem(item);
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        return cosmicData.hasKey("armorSetType");
    }

    public static ArmorSet getCurrentArmorSet(Player player) {
        CachedPlayer cachedPlayer = CacheManager.getInstance().getCachedPlayer(player);
        if (cachedPlayer == null) return null;
        ArmorSetCache cache = (ArmorSetCache) cachedPlayer.getCache("armor_set");
        if (cache == null) return null;
        return cache.getCurrentArmorSet();
    }

    public static void refreshArmorSets(Player player) {
        CachedPlayer armorSetPlayer = CrankedUtils.getInstance().getCacheManager().getCachedPlayer(player);
        ArmorSetCache cache = (ArmorSetCache) (armorSetPlayer.hasCache("armor_set") ? armorSetPlayer.getCache("armor_set") : armorSetPlayer.registerCache(new ArmorSetCache(player)));
        cache.setCurrentArmorSet(null);
        cache.getArmorSets().clear();

        ItemStack[] armor = player.getInventory().getArmorContents();

        for (ItemStack item : armor) {
            if (item == null) continue;
            if (item.getType() == Material.AIR) continue;

            if (hasSetTypeOnItem(item)) {
                ArmorSet set = getSetTypeOnItem(item);
                //set.onUnequip(player);
                //cache.removeArmorSet(set);
                cache.addArmorSet(set);
                //set.onEquip(player);
            }

        }
    }
}
