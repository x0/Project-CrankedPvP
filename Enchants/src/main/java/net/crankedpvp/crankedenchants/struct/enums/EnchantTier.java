package net.crankedpvp.crankedenchants.struct.enums;

import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.MiscUtils;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import de.tr7zw.nbtapi.NBTItem;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.text.NumberFormat;
import java.util.Locale;


@AllArgsConstructor
@Getter
public enum EnchantTier {

    /*
    //cosmic enchants
    SIMPLE(CC.Gray, (short) 0, 10, 1),
    UNIQUE(CC.Green, (short) 5, 9, 2),
    ELITE(CC.Aqua, (short) 3, 8, 5),
    ULTIMATE(CC.Yellow, (short) 4, 7, 10),
    LEGENDARY(CC.Gold, (short) 1, 6, 20),


     */
    //cadia enchants
    COMMON(CC.White, (short) 0, 20, 1),
    RARE(CC.Aqua, (short) 3, 19, 2),
    MYTHIC(CC.Yellow, (short) 4, 18, 5),
    LEGENDARY(CC.Gold, (short) 1, 17, 10),


    SOUL(CC.Red, (short) 14, 4, 30),
    HEROIC(CC.LightPurple, (short) 2, 5, 25),
    CURSED(CC.DarkRed, (short) 14, 3, 35),
    UNDERWORLD(CC.DarkAqua, (short) 9, 2, 0),
    ;

    private final String color;
    private final short guiItemGlassColor;
    private final int weight;
    private final int soulValue;

    public ItemStack getGuiItem(int cost) {
        return new ItemBuilder(Material.STAINED_GLASS_PANE, 1, this.guiItemGlassColor)
                .setName(this.color + CC.Bold + MiscUtils.toNiceString(this.name()) + " Enchantment &7(Right Click)")
                .setLore(
                        "&7Examine to receive a random",
                        this.color + this.name().toLowerCase(Locale.ROOT) + "&7 enchantment book",
                        "",
                        "&7Use " + this.color + "/help enchants " + this.name().toLowerCase(Locale.ROOT) + "&7 to view a list",
                        "&7of possible enchantments you could unlock!",
                        "",
                        "&b&lCOST&f " + NumberFormat.getIntegerInstance().format(cost) + " EXP"
                )
                .colorize()
                .build();
    }

    public static ItemStack createMysteryBook(EnchantTier tier, int amount) {
        ItemStack itemStack = new ItemBuilder(Material.GLASS_BOTTLE, amount, (short) 0,
                tier.getColor() + "&l" + tier.getFormatedName() + "&7 Rune Pouch",
                "",
                "&fA pouch which holds a random",
                "&fassortment of " + tier.getColor() + StringUtils.toNiceString(tier.name()),
                "&fenchantment runes.",
                "",
                "&7&oRight click me to gain",
                "&7&oyour enchantment runes."
                )
                .colorize()
                .build();

        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString(NbtTags.DATA_STRING, NbtTags.BOOK_DATA_STRING);
        nbtItem.setString(NbtTags.BOOK_TIER_DATA_STRING, tier.getFormatedName().toUpperCase());
        return nbtItem.getItem();
    }

    public String getFormatedName() {
        return MiscUtils.toNiceString(this.name());
    }
}
