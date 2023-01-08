package net.crankedpvp.crankedarmor;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.ArmorSetRegister;
import net.crankedpvp.crankedarmor.struct.cache.ArmorSetCache;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.cache.CacheManager;
import net.crankedpvp.crankedutils.utils.cache.CachedPlayer;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import javax.annotation.Nullable;
import java.util.Objects;

public class CrankedArmorAPI {

    public static boolean isHeroicUpgrade(ItemStack itemStack) {
        if(ItemUtils.isAirOrNull(itemStack)) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasKey("crankedCustomItem")) return false;
        return Objects.equals(nbtItem.getString("crankedCustomItem"), "heroicUpgrade");
    }

    public static boolean isHeroicPiece(ItemStack itemStack) {
        if(!isArmorSet(itemStack)) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getBoolean("heroic");
    }

    public static boolean isArmorSet(ItemStack itemStack) {
        if(!ItemUtils.isArmor(itemStack)) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        NBTCompound cosmicData = nbtItem.getCompound("cosmicData");
        if(cosmicData == null) return false;
        return cosmicData.hasKey("armorSetType");
    }

    public static ArmorSet getArmorSetFromItem(ItemStack itemStack) {
        if(!isArmorSet(itemStack)) return null;
        NBTItem nbtItem = new NBTItem(itemStack);
        NBTCompound cosmicData = nbtItem.getCompound("cosmicData");
        if(cosmicData == null) return null;
        return CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID(cosmicData.getString("armorSetType"));
    }

    public static ArmorSet getArmorSetFromHeroicUpgrade(ItemStack itemStack) {
        if(!isHeroicUpgrade(itemStack)) return null;
        NBTItem nbtItem = new NBTItem(itemStack);
        return CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID(nbtItem.getString("heroicType"));
    }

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

    @Nullable
    public static ArmorSet getArmorSetFromWeaponInHand(Player player) {
        if(player == null) return null;
        if(ItemUtils.isAirOrNull(player.getItemInHand())) return null;
        NBTItem nbtItem = new NBTItem(player.getItemInHand());
        NBTCompound nbtCompound = nbtItem.getCompound("cosmicData");
        if(nbtCompound == null) return null;
        if(!nbtCompound.hasKey("weaponType")) return null;
        return CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID(nbtCompound.getString("weaponType"));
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

    public static boolean isPlayersWeaponSameAsSet(Player player) {
        if(getArmorSetFromWeaponInHand(player) == null) return false;
        if(getCurrentArmorSet(player) == null) return false;
        return Objects.equals(getArmorSetFromWeaponInHand(player), getCurrentArmorSet(player));
    }

}
