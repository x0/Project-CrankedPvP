package net.crankedpvp.events.tasks;

import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.events.EventsPlugin;
import net.crankedpvp.events.inventories.CerberusInventory;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class UpdateNextCerberusTimerTask extends BukkitRunnable {

    private final static Location spawnLocation = new Location(Bukkit.getWorld("world_nether"), -8, 36, -124);

    private final CerberusInventory cerberusInventory;
    private final EventsPlugin plugin;

    public UpdateNextCerberusTimerTask(EventsPlugin plugin) {
        this.plugin = plugin;
        this.cerberusInventory = plugin.getCerberusInventory();
    }

    @Override
    public void run() {
        if(this.plugin.getTimeUntilNextCerberus() < 1000L) return;
        if(this.plugin.getTimeUntilNextCerberus() <= 0L) {
            if(this.plugin.getCerberusManager().isActive()) return;
            BossPlugin.getInstance().getBossRegister().getBossFromID("cerberus").spawnBoss(spawnLocation);
            this.plugin.getCerberusManager().setActive(true);
            for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
                onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.ENDERDRAGON_GROWL, 2.0f, 2.0f);
                onlinePlayer.sendMessage(CC.translate(""));
                onlinePlayer.sendMessage(CC.translate("&6&lCerberus Boss"));
                onlinePlayer.sendMessage(CC.translate("&fThe &6Cerberus &fhas just spawned"));
                onlinePlayer.sendMessage(CC.translate("&fin the &6Nether &fat &6x: -8, y: 36, z: -124"));
                onlinePlayer.sendMessage(CC.translate(""));
            }
        }
        cerberusInventory.updateInformationItem();
    }

}
