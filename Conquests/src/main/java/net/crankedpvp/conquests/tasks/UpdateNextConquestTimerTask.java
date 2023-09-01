package net.crankedpvp.conquests.tasks;

import net.crankedpvp.conquests.ConquestsPlugin;
import net.crankedpvp.conquests.inventory.ConquestInventory;
import org.bukkit.scheduler.BukkitRunnable;

public class UpdateNextConquestTimerTask extends BukkitRunnable {

    private final ConquestInventory conquestInventory;
    private final ConquestsPlugin plugin;

    public UpdateNextConquestTimerTask(ConquestsPlugin plugin) {
        this.plugin = plugin;
        this.conquestInventory = plugin.getConquestInventory();
    }

    @Override
    public void run() {
        if(this.plugin.getCalendar().getTimeInMillis() == System.currentTimeMillis()) {
            this.plugin.getConquestManager().start();
        }
        conquestInventory.updateInformationItem();
    }

}
