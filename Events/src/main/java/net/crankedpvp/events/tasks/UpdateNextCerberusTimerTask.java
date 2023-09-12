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

    private final CerberusInventory cerberusInventory;
    private final EventsPlugin plugin;

    public UpdateNextCerberusTimerTask(EventsPlugin plugin) {
        this.plugin = plugin;
        this.cerberusInventory = plugin.getCerberusInventory();
    }

    @Override
    public void run() {
        if(this.plugin.getTimeUntilNextCerberus() < -1000L) return;
        if(this.plugin.getTimeUntilNextCerberus() <= 0L) {
            this.plugin.getCerberusManager().startEvent();
        }
        cerberusInventory.updateInformationItem();
    }

}
