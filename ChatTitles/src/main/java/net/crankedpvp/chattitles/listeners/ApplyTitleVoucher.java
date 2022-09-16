package net.crankedpvp.chattitles.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.chattitles.ChatTitlesAPI;
import net.crankedpvp.chattitles.ChatTitlesPlugin;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class ApplyTitleVoucher implements Listener {

    private final ChatTitlesPlugin plugin;
    public ApplyTitleVoucher(ChatTitlesPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void applyTitleVoucher(PlayerInteractEvent event) {
        if(event.getAction() == null) return;
        if(event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        if(event.getItem() == null || event.getItem().getType() == Material.AIR) return;

        Player player = event.getPlayer();
        ItemStack itemStack = event.getItem();
        NBTItem nbtItem = new NBTItem(itemStack);

        if(!nbtItem.hasNBTData()) return;
        if(!nbtItem.hasKey("crankedCustomItem")) return;
        if(!nbtItem.hasKey("titleID")) return;

        String titleId = nbtItem.getString("titleID");
        if(!plugin.getTitleRegister().getTitles().containsKey(titleId)) {
            player.sendMessage(CC.translate("&cThis title is no longer valid"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        if(plugin.getTitlePlayerManager().getTitlePlayer(player.getUniqueId()).getTitlesIDs().contains(titleId)) {
            player.sendMessage(CC.translate("&cYou have already redeemed this title"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        event.setCancelled(true);
        int amount = itemStack.getAmount();
        if (amount <= 1) {
            event.getPlayer().setItemInHand(null);
        } else {
            itemStack.setAmount(amount - 1);
            event.getPlayer().setItemInHand(itemStack);
        }
        ChatTitlesAPI.addTitleToPlayersClaimedTitles(event.getPlayer(), titleId);
        player.sendMessage(CC.translate("&aSuccessfully claimed the " + plugin.getTitleRegister().getTitle(titleId).getFancyName() + " title"));
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);

    }
}
