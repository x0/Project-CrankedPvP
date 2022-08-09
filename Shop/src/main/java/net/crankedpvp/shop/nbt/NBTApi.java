package net.crankedpvp.shop.nbt;

import de.tr7zw.nbtapi.NBTItem;
import org.bukkit.inventory.ItemStack;

public class NBTApi {
	
	public static ItemStack setKey(ItemStack i, String key, String value) {
		NBTItem il = new NBTItem(i);
		il.setString(key, value);
		return il.getItem();
	}
	
	public static String getKey(ItemStack i, String key) {
		NBTItem il = new NBTItem(i);
		return il.getString(key);
	}
	
	public static boolean containsKey(ItemStack i, String key) {
		NBTItem il = new NBTItem(i);
		return il.hasKey(key);
	}

}
