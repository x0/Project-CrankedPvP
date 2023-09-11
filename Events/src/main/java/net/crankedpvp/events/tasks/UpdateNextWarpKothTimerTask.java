package net.crankedpvp.events.tasks;

import com.golfing8.kore.FactionsKore;
import com.golfing8.kore.feature.KothFeature;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.events.EventsPlugin;
import net.crankedpvp.events.inventories.WarpKothInventory;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class UpdateNextWarpKothTimerTask extends BukkitRunnable {

    private final WarpKothInventory warpKothInventory;
    private final EventsPlugin plugin;

    public UpdateNextWarpKothTimerTask(EventsPlugin plugin) {
        this.plugin = plugin;
        this.warpKothInventory = plugin.getWarpKothInventory();
    }

    @Override
    public void run() {
        if(this.plugin.getTimeUntilNextWarpKoth() < 1000L) return;
        if(this.plugin.getTimeUntilNextWarpKoth() <= 0L) {
            if(this.plugin.getWarpKothManager().isActive()) return;
            KothFeature kothFeature = FactionsKore.get().getFeature(KothFeature.class);
            kothFeature.startKoth(kothFeature.getKoth("End"));
            this.plugin.getWarpKothManager().setActive(true);

            for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
                onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.ENDERDRAGON_GROWL, 2.0f, 2.0f);
                onlinePlayer.sendMessage(CC.translate(""));
                onlinePlayer.sendMessage(CC.translate("&5&lWarp Koth Event"));
                onlinePlayer.sendMessage(CC.translate("&fA koth event has just started at"));
                onlinePlayer.sendMessage(CC.translate("&5/warp koth&f. In this world, you"));
                onlinePlayer.sendMessage(CC.translate("&fonly get &51 life&f, but you do not"));
                onlinePlayer.sendMessage(CC.translate("&flose any items when you die!"));
                onlinePlayer.sendMessage(CC.translate(""));
            }
        }
        warpKothInventory.updateInformationItem();
    }

}
