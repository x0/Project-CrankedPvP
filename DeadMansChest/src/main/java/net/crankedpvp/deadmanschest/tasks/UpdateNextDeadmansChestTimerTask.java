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
        /*

        if(this.plugin.getDeadmansChestManager().getNextDeadMansChest() == System.currentTimeMillis()) {
            this.plugin.getDeadmansChestManager().start();
        }

         */
        /*
        if((this.plugin.getCalendar().getTimeInMillis() / 1000) == System.currentTimeMillis() / 1000) {
            this.plugin.getDeadmansChestManager().start();
        }

         */


        System.out.println(this.plugin.getTimeUntilNextChest());
        if(this.plugin.getTimeUntilNextChest() == 0L) {
            this.plugin.getDeadmansChestManager().start();
        }
        deadmansChestInventory.updateInformationItem();
    }


}
