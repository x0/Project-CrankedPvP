package net.crankedpvp.crankedcore.struct.crystals;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.RomanNumeral;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class CrystalItem {

    public static ItemStack createCrystal(EnchantEnum enchantEnum, int level) {
        ItemStack itemStack = new ItemBuilder(Material.PRISMARINE_CRYSTALS,
                "&a" + enchantEnum.getName() + " Crystal &8(&7Level &n" + RomanNumeral.convertToRoman(level) + "&8)",
                "",
                "&7&oDrag and drop onto an item to apply",
                "",
                "&7Max Level: &a" + RomanNumeral.convertToRoman(enchantEnum.getMaxLevel()),
                "",
                "&a&lENCHANTMENT CRYSTAL")
                .colorize()
                .build();
        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("extinctCustomItem", "enchantShard");
        nbtItem.setString("shardEnchant", enchantEnum.getEnchantment().getName());
        nbtItem.setInteger("shardLevel", level);
        return nbtItem.getItem();
    }
}
