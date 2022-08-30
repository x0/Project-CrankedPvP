package net.crankedpvp.crankedcore.listeners;

import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedcore.utils.ExpBottleAPI;
import net.crankedpvp.crankedcore.utils.MoneyNotesAPI;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.XPUtils;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;

public class MoneyNoteListener implements Listener {

    @EventHandler(priority = EventPriority.LOW)
    public void onMoneyNoteUse(PlayerInteractEvent e) {
        if (e.hasItem() && MoneyNotesAPI.isMoneyNote(e.getItem())) {
            Player p = e.getPlayer();
            int moneyValue = MoneyNotesAPI.getMoneyAmount(e.getItem()) * e.getItem().getAmount();
            e.setCancelled(true);
            p.setItemInHand(null);
            EconomyUtils.depositBalance(p, moneyValue);
            p.playSound(p.getLocation(), Sound.ORB_PICKUP, 1.0f, 1.2f);
            p.sendMessage(CC.translate(Language.NOTE_DEPOSIT.getMessage().replace("%amount%", NumberUtils.formatMoney(moneyValue))));
        }
    }


}
