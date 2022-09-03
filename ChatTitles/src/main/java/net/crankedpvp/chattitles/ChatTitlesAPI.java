package net.crankedpvp.chattitles;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.chattitles.data.Title;
import net.crankedpvp.chattitles.data.TitlePlayer;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class ChatTitlesAPI {

    private static final ChatTitlesPlugin plugin = ChatTitlesPlugin.getInstance();

    public static TitlePlayer getTitlePlayer(Player player) {
        return plugin.getTitlePlayerManager().getTitlePlayer(player.getUniqueId());
    }

    public static boolean playerHasTitleEquipped(Player player) {
        return getTitlePlayer(player).getCurrentTitle() != null;
    }

    public static boolean playerHasTitleEquipped(Player player, String title) {
        return getTitlePlayer(player).getCurrentTitle().getId().equals(title);
    }

    public static void setPlayerTitleEquipped(Player player, Title title) {
        getTitlePlayer(player).setCurrentTitle(title);
    }

    public static String getEquippedTitle(Player player) {
        if(!playerHasTitleEquipped(player)) return "&fNone";
        return getTitlePlayer(player).getCurrentTitle().getFancyName();
    }

    public static boolean playerHasTitleUnlocked(Player player, Title title) {
        return getTitlePlayer(player).getTitlesIDs().contains(title.getId());
    }

    public static void addTitleToPlayersClaimedTitles(Player player, Title title) {
        getTitlePlayer(player).addTitle(title.getId());
    }

    public static void addTitleToPlayersClaimedTitles(Player player, String title) {
        getTitlePlayer(player).addTitle(title);
    }

    public static ItemStack buildVoucher(String titleID) {
        ItemBuilder itemBuilder = new ItemBuilder(Material.PAPER, "&b&lTITLE: " + plugin.getTitleRegister().getTitle(titleID).getFancyName());
        itemBuilder.setLore("&7title test", "&7click to redeem");
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setString("titleID", titleID);
        nbtItem.setString("crankedCustomItem", "title");
        return nbtItem.getItem();
    }
}
