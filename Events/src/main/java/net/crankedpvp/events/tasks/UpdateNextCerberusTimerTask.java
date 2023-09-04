package net.crankedpvp.events.tasks;

import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.events.EventsPlugin;
import net.crankedpvp.events.inventories.CerberusInventory;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.scheduler.BukkitRunnable;

public class UpdateNextCerberusTimerTask extends BukkitRunnable {

    private final static Location spawnLocation = new Location(Bukkit.getWorld("world"), 100, 200, 100);

    private final CerberusInventory cerberusInventory;
    private final EventsPlugin plugin;

    public UpdateNextCerberusTimerTask(EventsPlugin plugin) {
        this.plugin = plugin;
        this.cerberusInventory = plugin.getCerberusInventory();
    }

    @Override
    public void run() {
        System.out.println(this.plugin.getTimeUntilNextCerberus());
        if(this.plugin.getTimeUntilNextCerberus() == 0L) {
            BossPlugin.getInstance().getBossRegister().getBossFromID("cerberus").spawnBoss(spawnLocation);
        }
        cerberusInventory.updateInformationItem();
    }

}
