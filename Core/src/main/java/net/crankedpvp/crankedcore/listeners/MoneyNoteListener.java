package net.crankedpvp.crankedcore.listeners;

import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedcore.utils.MoneyNotesAPI;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class MoneyNoteListener implements Listener {

    @EventHandler(priority = EventPriority.LOW)
    public void onMoneyNoteUse(PlayerInteractEvent e) {
        if (e.hasItem() && MoneyNotesAPI.isMoneyNote(e.getItem())) {
            Player p = e.getPlayer();
            e.setCancelled(true);
            ItemStack itemStack = e.getItem();
            //double moneyValue = MoneyNotesAPI.getMoneyAmount(e.getItem()) * e.getItem().getAmount();
            p.setItemInHand(null);
            double worth = MoneyNotesAPI.getMoneyAmount(e.getItem());

            for(int i = 0; i < itemStack.getAmount(); i++) {
                EconomyUtils.depositBalance(p, worth);
            }
            p.playSound(p.getLocation(), Sound.ORB_PICKUP, 1.0f, 1.2f);
            p.sendMessage(CC.translate(Language.NOTE_DEPOSIT.getMessage()
                    .replace("%money%", NumberUtils.formatMoney(worth))
                    .replace("%amount%", String.valueOf(itemStack.getAmount()))));
        }
    }


}
