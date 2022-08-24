package net.crankedpvp.crankedenchants.tasks;

import lombok.AllArgsConstructor;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedutils.CrankedUtils;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

@AllArgsConstructor
public class AngelicTask extends BukkitRunnable {

    private final Player player;
    private final double amount;
    private double timesItHeals;

    @Override
    public void run() {
        if (this.player == null || this.player.isDead()) {
            this.cancel();
            return;
        }

        if (this.timesItHeals <= 0) {
            this.cancel();
            return;
        }

        if (!CrankedEnchantsAPI.hasEnchantment(player, "angelic")) {
            this.cancel();
            return;
        }

        CrankedUtils.getInstance().getDamageHandler().healEntity(this.player, amount, "Angelic");
        this.timesItHeals--;
    }
}
