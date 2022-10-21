package net.crankedpvp.holywhitescrolls;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class HolyWhitescrollAPI {

    public static boolean isHolyWhitescroll(ItemStack itemStack) {
        if(itemStack == null) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasNBTData()) return false;
        if(!nbtItem.hasKey("crankedCustomItem")) return false;
        return nbtItem.getString("crankedCustomItem").equals("holyWhiteScroll");
    }

    public static boolean hasHolyWhitescroll(ItemStack itemStack) {
        if(itemStack == null) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasNBTData()) return false;
        if(!nbtItem.hasKey("holyWhiteScrollEquipped")) return false;
        return nbtItem.getBoolean("holyWhiteScrollEquipped");
    }

    public static ItemStack removeHolyWhitescrollFromItem(ItemStack itemStack) {
        if(itemStack == null) return null;
        ItemBuilder itemBuilder = new ItemBuilder(itemStack);
        List<String> lore = itemBuilder.getLore();
        lore.removeIf(line -> line.equals(CC.translate("&f&lPROTECTED (&6&l*HOLY*&f&l)")));
        itemBuilder.setLore(lore);
        itemBuilder.addLore("");
        itemBuilder.addLore("&c&lCORRUPT &7(Holy White Scrolls Blocked)");
        itemBuilder.getLore().forEach(System.out::println);
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.removeKey("holyWhiteScrollEquipped");
        nbtItem.setBoolean("holyWhiteScrollCorrupt", true);
        return nbtItem.getItem();
    }

    public static ItemStack addHolyWhitescrollToItem(ItemStack itemStack) {
        if(itemStack == null) return null;
        ItemBuilder itemBuilder = new ItemBuilder(itemStack);
        itemBuilder.addLore("&f&lPROTECTED (&6&l*HOLY*&f&l)");
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setBoolean("holyWhiteScrollEquipped", true);
        return nbtItem.getItem();
    }

    public static boolean isCorrupt(ItemStack itemStack) {
        if(itemStack == null) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasNBTData()) return false;
        return nbtItem.getBoolean("holyWhiteScrollCorrupt");
    }


}
