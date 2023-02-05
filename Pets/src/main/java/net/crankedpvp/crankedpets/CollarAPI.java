package net.crankedpvp.crankedpets;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class CollarAPI {

    public static ItemStack buildCollar(int amount) {
        ItemBuilder itemBuilder = new ItemBuilder(Material.LEASH, amount, (short)0, "&6&lPet Collar",
                "&7Drag n' Drop this collar onto",
                "&7any inventory pet to ensure",
                "&7it stays by your side after death");
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setString("crankedCustomItem", "petCollar");
        return nbtItem.getItem();
    }

    public static ItemStack buildCollar() {
        return buildCollar(1);
    }

    public static ItemStack buildLeash() {
        return buildCollar(1);
    }

    public static boolean isPetCollar(ItemStack itemStack) {
        if(ItemUtils.isAirOrNull(itemStack)) return false;
        if(itemStack.getType() != Material.LEASH) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasNBTData() || !nbtItem.hasKey("crankedCustomItem")) return false;
        return nbtItem.getString("crankedCustomItem").equals("petCollar");
    }

    public static boolean hasPetCollar(ItemStack itemStack) {
        if(itemStack == null) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasNBTData()) return false;
        if(!nbtItem.hasKey("collarEquipped")) return false;
        return nbtItem.getBoolean("collarEquipped");
    }

    public static ItemStack addCollarToPet(ItemStack itemStack) {
        if(itemStack == null) return null;
        ItemBuilder itemBuilder = new ItemBuilder(itemStack);
        itemBuilder.addLore("&6&l*COLLAR*");
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setBoolean("collarEquipped", true);
        return nbtItem.getItem();
    }

    public static ItemStack removePetCollarFromItem(ItemStack itemStack) {
        if(itemStack == null) return null;
        ItemBuilder itemBuilder = new ItemBuilder(itemStack);
        List<String> lore = itemBuilder.getLore();
        lore.removeIf(line -> line.equals(CC.translate("&6&l*COLLAR*")));
        itemBuilder.setLore(lore);
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setBoolean("holyWhiteScrollEquipped", false);
        return nbtItem.getItem();
    }
}
