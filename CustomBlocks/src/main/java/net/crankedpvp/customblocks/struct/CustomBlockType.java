package net.crankedpvp.customblocks.struct;


import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.customblocks.struct.impl.*;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.List;

@Getter
@AllArgsConstructor
public enum CustomBlockType {

    SLOTBOT_OPENER("Slotbot Opener", ChatColor.GREEN, 1000000, 1000000, Arrays.asList(
            CC.translate("&7Roll all your slotbot tickets"),
            CC.translate("&7at once using the slotbot opener."),
            "",
            CC.translate("&7Place chests around the block"),
            CC.translate("&7to collect all the loot from the bot.")
    ), SlotOpener.class, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGUxYzJhNWM0ZDRjMzVmYzM3NTQyOTVmMzljMzMzZWY2NzhiZDJlZGFkOWM4OGYyZDE2ODBmMTQ5NjgyIn19fQ=="),

    KEY_OPENER("Key Opener", ChatColor.AQUA, 1000000, 1000000, Arrays.asList(
            CC.translate("&7Open all your cratekeys"),
            CC.translate("&7at once using the key opener."),
            "",
            CC.translate("&7Place chests around the block"),
            CC.translate("&7to collect all the loot from the keys.")
    ), KeyOpener.class, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjk4YmM2M2YwNWY2Mzc4YmYyOWVmMTBlM2Q4MmFjYjNjZWI3M2E3MjBiZjgwZjMwYmM1NzZkMGFkOGM0MGNmYiJ9fX0="),

    AUTO_GRINDER("Auto Mob Grinder", ChatColor.RED, 1000000, 1000000, Arrays.asList(
            CC.translate("&7Automatically grinds Blazes"),
            CC.translate("&7in a 1 block radius from the block."),
            "",
            CC.translate("&7Dug up from the deep depths of"),
            CC.translate("&7the gold mines, this custom block is"),
            CC.translate("&7essential for grinding Blazes.")
    ), AutoGrinder.class, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjIwNjU3ZTI0YjU2ZTFiMmY4ZmMyMTlkYTFkZTc4OGMwYzI0ZjM2Mzg4YjFhNDA5ZDBjZDJkOGRiYTQ0YWEzYiJ9fX0=");

    private final String displayName;
    private final ChatColor color;
    private final double minePrice;
    private final double placePrice;
    private final List<String> lore;
    private final Class<? extends CustomBlock> customBlockClass;
    private final String skin;


    public ItemStack build(int level) {
        String title = level != 0 ? getColor() + "&l" + getDisplayName() + " &7(&fLVL " + level + "&7)": getColor() + "&l" + getDisplayName();
        ItemStack block = new ItemBuilder(SkullUtils.getSkull(getSkin()))
                .setName(title)
                .addLoreLine(getColor() + "Price to Place: &f$" + NumberUtils.formatMoney(getPlacePrice()))
                .addLoreLine(getColor() + "Price to Mine: &f$" + NumberUtils.formatMoney(getMinePrice()))
                .addLoreLine("")
                .addLore(getLore())
                .addLoreLine("")
                .addLoreLine("&7Place custom block to use!")
                .colorize()
                .build();
        NBTItem nbtItem = new NBTItem(block);
        NBTCompound cosmicData = nbtItem.getOrCreateCompound("cosmicData");
        NBTCompound cosmicData2 = cosmicData.getOrCreateCompound("customBlockData");
        nbtItem.setString("cosmicType", "custom_block");
        if (level != 0) {
            cosmicData2.setInteger("level", level);
        }
        cosmicData2.setString("type", name());
        //cosmicData.setNBTBase("customBlockData", cosmicData2.get());
        //nbtItem.setNBTBase("cosmicData", cosmicData.get());
        return nbtItem.getItem();
    }


}
