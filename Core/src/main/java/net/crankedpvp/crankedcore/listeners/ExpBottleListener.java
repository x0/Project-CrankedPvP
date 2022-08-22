package net.crankedpvp.crankedcore.listeners;

import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedcore.utils.ExpBottleAPI;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.XPUtils;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

public class ExpBottleListener
        implements Listener {

    @EventHandler(priority = EventPriority.LOW)
    public void onExpBottleUse(PlayerInteractEvent e) {
        if (e.hasItem() && ExpBottleAPI.isXpBottle(e.getItem())) {
            Player p = e.getPlayer();
            int xpValue = ExpBottleAPI.getXpAmount(e.getItem()) * e.getItem().getAmount();
            e.setCancelled(true);
            p.setItemInHand(null);
            XPUtils.addExperience(p, xpValue);
            p.playSound(p.getLocation(), Sound.GLASS, 1.0f, 0.8f);
            p.sendMessage(CC.translate(Language.EXP_BOTTLE_DEPOSIT.getMessage().replace("%amount%", NumberUtils.formatMoney(xpValue))));
        }
    }


}
