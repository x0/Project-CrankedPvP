package net.crankedpvp.adminweapons;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class AdminWeaponsAPI {

    private static boolean isPlayerHoldingAdminWeapon(Player player) {
        ItemStack itemStack = player.getItemInHand();
        if(itemStack == null || itemStack.getType() == Material.AIR) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasNBTData()) return false;
        if(!nbtItem.hasKey("cosmicType")) return false;
        NBTCompound nbtCompound = nbtItem.getCompound("cosmicData");
        if(nbtCompound == null) return false;
        return nbtCompound.hasKey("adminWeaponType");
    }

    public static AdminWeapon getPlayersHeldAdminWeapon(Player player) {
        if(!isPlayerHoldingAdminWeapon(player)) return null;
        ItemStack itemStack = player.getItemInHand();
        NBTItem nbtItem = new NBTItem(itemStack);
        NBTCompound nbtCompound = nbtItem.getCompound("cosmicData");
        if(!AdminWeaponsPlugin.getInstance().getAdminWeaponRegister().isAdminWeapon(nbtCompound.getString("adminWeaponType"))) return null;
        return AdminWeaponsPlugin.getInstance().getAdminWeaponRegister().getAdminWeaponFromID(nbtCompound.getString("adminWeaponType"));
    }

    public static boolean hasAdminWeaponEquipped(Player player, String adminWeaponString) {
        AdminWeapon playersWeapon = getPlayersHeldAdminWeapon(player);
        if(playersWeapon == null) return false;
        AdminWeapon adminWeapon = AdminWeaponsPlugin.getInstance().getAdminWeaponRegister().getAdminWeaponFromID(adminWeaponString);
        if(adminWeapon == null) return false;
        return playersWeapon == adminWeapon;
    }

    public static ArmorSet getArmorSetFromID(String string) {
        return CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID(string);
    }
}
