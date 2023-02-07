package net.crankedpvp.crankedarmor.tasks;

import net.crankedpvp.crankedutils.CrankedUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import xyz.xenondevs.particle.ParticleBuilder;
import xyz.xenondevs.particle.ParticleEffect;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class InfernoBleedTask extends BukkitRunnable {
    public static List<UUID> bleedPlayers = new ArrayList<>();
    @Override
    public void run() {
        for (UUID uuid : bleedPlayers) {
            Player player = Bukkit.getPlayer(uuid);
            if (player == null || !player.isOnline()) {
                bleedPlayers.remove(uuid);
                continue;
            }
            CrankedUtils.getInstance().getDamageHandler().damage(player, 2, "&6&lInfernoBleed");
        }
    }
}
