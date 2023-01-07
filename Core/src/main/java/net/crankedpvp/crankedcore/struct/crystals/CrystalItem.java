package net.crankedpvp.crankedcore.struct.crystals;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.RomanNumeral;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class CrystalItem {

    public static ItemStack createCrystal(EnchantEnum enchantEnum, int level) {
        ItemStack itemStack = new ItemBuilder(Material.PRISMARINE_CRYSTALS,
                "&a&l" + enchantEnum.getName() + " Crystal &8(&7Level " + RomanNumeral.convertToRoman(level) + "&8)",
                "&7Drag and drop onto an item to apply",
                "",
                "&aMax Level: &7" + RomanNumeral.convertToRoman(enchantEnum.getMaxLevel())).colorize()
                .build();
        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("extinctCustomItem", "enchantShard");
        nbtItem.setString("shardEnchant", enchantEnum.getEnchantment().getName());
        nbtItem.setInteger("shardLevel", level);
        return nbtItem.getItem();
    }
}
