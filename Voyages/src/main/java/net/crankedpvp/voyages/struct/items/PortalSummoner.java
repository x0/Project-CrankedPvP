package net.crankedpvp.voyages.struct.items;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import static net.crankedpvp.voyages.utils.NbtTags.DATA_STRING;
import static net.crankedpvp.voyages.utils.NbtTags.VOYAGE_PORTAL_SUMMONER_STRING;

public class PortalSummoner {

    public static Material VOYAGE_PORTAL_SUMMONER_MATERIAL = Material.ENDER_PORTAL_FRAME;

    public static ItemStack getItem() {
        ItemStack item = new ItemBuilder(new ItemStack(VOYAGE_PORTAL_SUMMONER_MATERIAL))
                .setName("&5Portal Summoner")
                .setLore(
                        "",
                        ""
                )
                .colorize()
                .build();

        NBTItem nbtItem = new NBTItem(item);
        nbtItem.setString(DATA_STRING, VOYAGE_PORTAL_SUMMONER_STRING);

        return nbtItem.getItem();
    }
}
