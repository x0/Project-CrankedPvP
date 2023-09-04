package net.crankedpvp.deadmanschest.tasks;

import net.crankedpvp.deadmanschest.DeadmansChestPlugin;
import net.crankedpvp.deadmanschest.inventory.DeadmansChestInventory;
import org.bukkit.scheduler.BukkitRunnable;

public class UpdateNextDeadmansChestTimerTask extends BukkitRunnable {

    private final DeadmansChestInventory deadmansChestInventory;
    private final DeadmansChestPlugin plugin;

    public UpdateNextDeadmansChestTimerTask(DeadmansChestPlugin plugin) {
        this.plugin = plugin;
        this.deadmansChestInventory = plugin.getDeadmansChestInventory();
    }

    @Override
    public void run() {
        System.out.println(this.plugin.getTimeUntilNextChest());
        if(this.plugin.getTimeUntilNextChest() == 0L) {
            this.plugin.getDeadmansChestManager().start();
        }
        deadmansChestInventory.updateInformationItem();
    }


}
