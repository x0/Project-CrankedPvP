package net.crankedpvp.gambling.crash.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.Pair;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.crash.manager.CrashManager;
import org.apache.commons.lang.StringUtils;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

import java.text.DecimalFormat;
import java.util.Objects;

public class CrashListener implements Listener {

    private static final DecimalFormat decimalFormat = new DecimalFormat("#.##");

    private final GamblingPlugin plugin;
    private final CrashManager crashManager;
    public CrashListener(GamblingPlugin plugin) {
        this.plugin = plugin;
        this.crashManager = plugin.getCrashManager();
    }

    @EventHandler
    public void inventoryClickCheck(InventoryClickEvent event) {

        if(!Objects.equals(event.getInventory().getTitle(), "Cranked Crash")) return;
        if(event.getSlot() != 49) return;

        Player player = (Player) event.getWhoClicked();
        if(!crashManager.hasBetted(player)) return;
        double amount = Double.parseDouble(StringUtils.chop(ChatColor.stripColor(event.getCurrentItem().getItemMeta().getDisplayName()).split("Cashout: ")[1]));
        if(amount <= crashManager.getFinalCrashX()) {
            double moneyBetted = crashManager.getBets().get(player);
            double cashedOutAmount = moneyBetted * amount;
            crashManager.getBets().remove(player);
            EconomyUtils.depositBalance(player, cashedOutAmount);
            player.sendMessage(CC.translate("&6Crash &8| &eYou have cashed out for &a$" + decimalFormat.format(cashedOutAmount)));
            crashManager.getCashedAt().put(player, new Pair<>(amount, moneyBetted));
        }
    }
}
