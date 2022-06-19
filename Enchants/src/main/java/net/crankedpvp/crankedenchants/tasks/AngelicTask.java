package net.crankedpvp.crankedenchants.tasks;

import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedutils.CrankedUtils;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class AngelicTask extends BukkitRunnable {

    private final Player player;

    public AngelicTask(Player player) {
        this.player = player;
    }

    @Override
    public void run() {
        if (this.player == null || this.player.isDead()) {
            this.cancel();
            return;
        }

        if (!CrankedEnchantsAPI.hasEnchantment(player, "angelic")) {
            this.cancel();
            return;
        }

        CrankedUtils.getInstance().getDamageHandler().healEntity(this.player, 2, "Angelic");
    }
}
